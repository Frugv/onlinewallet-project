# OnlineWallet

Учебный проект: два микросервиса (владелец и кошелёк) на Spring Boot + PostgreSQL + Liquibase,
с общими сборочными модулями.

---

## Требования

| Инструмент | Версия | Комментарий |
|---|---|---|
| JDK | **21** | `maven.compiler.release=21`. На JDK 17 сборка падает на компиляции. |
| Maven | 3.9+ | нужен `flatten-maven-plugin` и CI-friendly `${revision}` |
| Docker | 24+ / Compose v2 | только для `docker compose` |

Проверьте, что `JAVA_HOME` действительно указывает на 21:

```bash
mvn -version   # строка "Java version: 21.x"
```

---

## Структура

```
.
├── pom.xml                     # корневой aggregator (только сборка порядком, без общего parent)
├── docker-compose.yml          # 2 × PostgreSQL + 2 приложения
├── base-service/               # общий слой, публикуется в локальный репозиторий
│   ├── base-platform-bom/          # import-BOM: версии сторонних библиотек
│   ├── base-build-parent/          # parent: плагины, энфорсер, версии плагинов
│   ├── base/                       # parent для API-модулей
│   ├── base-api/                   # общие контракты (scope provided, в рантайм не попадают)
│   └── base-service-dependencies/  # общий набор зависимостей для приложений
├── owner-service/
│   ├── owner-service-api/          # контракты REST + Feign-клиент владельца
│   └── owner-application/          # приложение, порт 8084, схема БД `owner`
└── wallet-service/
    ├── wallet-service-api/         # контракты REST + Feign-клиент кошелька
    └── wallet-application/         # приложение, порт 8083, схема БД `wallet`
```

Здесь **три независимых Maven-реактора** (`base-service`, `owner-service`, `wallet-service`).
Корневой `pom.xml` — aggregator без `<parent>`-связей: он не делает сервисы наследниками,
а только даёт Maven'у правильный порядок сборки и позволяет собрать всё одной командой.
Сервисы при этом остаются собираемыми поодиночке, без выкладки в артефакт-репозиторий.

Версия во всех модулях задаётся одним свойством `${revision}` (`0.0.1-SNAPSHOT`),
`flatten-maven-plugin` убирает его из публикуемых POM'ов.

---

## Сборка

### Всё целиком (то, что должен проходить CI)

```bash
mvn clean verify
```

Команда работает с пустым `~/.m2` — порядок реактора и `relativePath` у parent'ов настроены так,
чтобы `base-service` собирался раньше потребителей.

### Отдельный сервис

`base-service` — это библиотека, её нужно сначала установить в локальный репозиторий.
Плюс к этому `owner-application` зависит от `wallet-service-api`, а `wallet-application` —
от `owner-service-api`: API-модули сервисов ссылаются друг на друга, поэтому на уровне
отдельных реакторов порядок нелинеен. Полная последовательность:

```bash
mvn -f base-service/pom.xml clean install
mvn -f owner-service/pom.xml -pl owner-service-api install
mvn -f wallet-service/pom.xml -pl wallet-service-api install
mvn -f wallet-service/pom.xml clean verify
mvn -f owner-service/pom.xml clean verify
```

Два замечания.

1. Импортируемый BOM (`base-platform-bom`) Maven умеет брать из реактора только внутри одной
   сборки, поэтому `cd owner-service && mvn verify` без установленного `base-service` не соберётся.
   Это ожидаемое поведение, а не поломка.
2. Взаимная зависимость API-модулей сервисов — проектный запах, а не задумка: сервисы не должны
   знать друг о друге на этапе сборки. Правильное лечение — либо вынести Feign-контракты
   в независимые публикуемые артефакты с версионированием, либо отказаться от jar-зависимости
   в пользу контракта по OpenAPI. Задача в бэклоге — OW-060.

### Что проверяет сборка

* `maven-enforcer-plugin` — минимальные версии JDK и Maven, `dependencyConvergence`.
* Surefire с `failIfNoTests=true` в приложениях — сборка **падает**, если тесты не нашли.
  Тестовый класс обязан называться `*Test`, иначе Surefire его не увидит и сборка станет красной.
* Тесты на JUnit 5 (`spring-boot-starter-test`). TestNG в проекте нет — не добавляйте,
  Surefire начнёт выбирать движок неоднозначно.
* `spring-boot-maven-plugin` перепаковывает jar приложений в исполняемые.

---

## Запуск

### Docker Compose (полный контур)

```bash
docker compose up --build -d
docker compose ps
```

| Сервис | Порт приложения | Порт БД | Swagger |
|---|---|---|---|
| wallet-app | 8083 | 5433 → wallet-db | http://localhost:8083/swagger-ui/index.html |
| owner-app | 8084 | 5434 → owner-db | http://localhost:8084/swagger-ui/index.html |

Остановить и удалить вместе с томами данных:

```bash
docker compose down -v
```

### Локально «с машины»

Нужны два PostgreSQL на портах 5433 (БД `wallet`) и 5434 (БД `document`), пользователь `postgres/pass`.
Схемы и таблицы создавать руками не нужно — поднятся Liquibase при старте.

```bash
java -jar wallet-service/wallet-service-application/target/wallet-application-0.0.1-SNAPSHOT.jar
java -jar owner-service/owner-application/target/owner-application-0.0.1-SNAPSHOT.jar
```

### Конфигурация через переменные окружения

В `application.yml` лежат значения для локального запуска, всё перекрывается окружением
(relaxed binding Spring Boot):

| Переменная | Перекрывает |
|---|---|
| `SPRING_DATASOURCE_URL` | `spring.datasource.url` |
| `SPRING_DATASOURCE_USERNAME` / `SPRING_DATASOURCE_PASSWORD` | учётные данные БД |
| `INTEGRATION_OWNER_URL` | адрес owner-service для Feign-клиента из wallet |
| `INTEGRATION_WALLET_URL` | адрес wallet-service для Feign-клиента из owner |
| `APP_SECURITY_PIN_KEY` | ключ шифрования PIN |
| `JAVA_OPTS` | JVM-опции в контейнере |

---

## Как устроена работа со схемой БД

Единственный владелец схемы — Liquibase, `spring.jpa.hibernate.ddl-auto` не выставлен намеренно.

Нюанс, из-за которого легко получить падающий старт:

* `spring.liquibase.default-schema` **не задан**. Служебные таблицы `DATABASECHANGELOG`
  и `DATABASECHANGELOGLOCK` лежат в `public`. Если вернуть `default-schema: owner`,
  Liquibase попытается создать `owner.DATABASECHANGELOG` до того, как отработает
  changeset `CREATE SCHEMA owner`, и упадёт с `schema "owner" does not exist`.
* Все SQL-изменения полностью квалифицированы (`CREATE TABLE owner.owner`, `wallet.wallet`),
  поэтому `default-schema` Liquibase не нужен.
* Схема для Hibernate задаётся отдельно — `spring.jpa.properties.hibernate.default_schema`.
  Сущности JPA схему не указывают, и без этого свойства Hibernate обращается к `public`.
  Через `currentSchema` в JDBC URL это делать нельзя: тогда `default_schema` поедет и в Liquibase,
  и вернёмся к предыдущему пункту.

---

## Проверенные сценарии

```bash
# здоровье
curl -s http://localhost:8083/actuator/health/readiness
curl -s http://localhost:8084/actuator/health/readiness

# создать владельца
curl -s -X POST http://localhost:8084/owners -H 'Content-Type: application/json' \
  -d '{"authId":"<uuid>","firstName":"Ivan","lastName":"Petrov",
       "birthDate":"1990-05-01","email":"ivan@example.com",
       "phoneNumber":"89998887765","address":"Moscow"}'

# создать кошелёк (wallet вызывает owner-service по Feign и проверяет существование владельца)
curl -s -X POST http://localhost:8083/wallets -H 'Content-Type: application/json' \
  -d '{"userId":"<id владельца из ответа выше>","pin":"1234","walletType":"DEBIT","creditLine":0}'

curl -s http://localhost:8083/wallets
```

`userId` в запросе кошелька — это `id` владельца из ответа `POST /owners`, **не** `authId`.

---

## Известные долги

Открытые задачи разложены по бэклогу проекта, наиболее заметное:

* `app.security.pin-key` по-прежнему лежит в `application.yml` (OW-041). Поворот ключа делает
  уже сохранённые зашифрованные PIN невосстанавливаемыми, поэтому ключ не ротируется молча —
  это отдельная задача с миграцией данных.
* Валидация нарушает REST-семантику: ошибки валидации возвращаются как `409`, а не `400` (OW-020).
* Остаточная конкуренция при списании/зачислении баланса не покрыта тестами (OW-010).
* `base-service-dependencies` — псевдостартер: тащит в оба приложения и Spring Security,
  и JPA, и PostgreSQL-драйвер. Owner Spring Security не использует и вынужден исключать
  автоконфигурации в `OwnerServiceApplication`.
* Взаимная зависимость `owner-application` ↔ `wallet-service-api` и `wallet-application` ↔
  `owner-service-api`: на уровне отдельных реакторов получается цикл, из-за чего сервисы
  нельзя собирать совсем уж независимо (см. раздел «Отдельный сервис»). Лечение — OW-060.
* Полноценных тестов нет: в обоих приложениях только smoke-тесты без поднятия контекста.
  Нужен слой интеграционных тестов (Testcontainers + PostgreSQL), иначе `@SpringBootTest`
  не поднять.
