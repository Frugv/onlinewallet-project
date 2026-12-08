# owner-service

Микросервис владельцев. Порт **8084**, схема PostgreSQL — `owner`, локальная БД — `document` на 5434.

| Модуль | Назначение |
|---|---|
| `owner-service-api` | контракты REST (`OwnerRestApi`, `DocumentRestApi`) и Feign-клиент `OwnerFeignClient`. Тяжёлых зависимостей не несёт сознательно. |
| `owner-application` | приложение: контроллеры, сервисы, репозитории, Liquibase-изменения. |

Сборка (нужен установленный `base-service`, см. корневой [README.md](../README.md)):

```bash
mvn -f ../base-service/pom.xml clean install
mvn clean verify
```

Запуск в общем контуре:

```bash
docker compose up --build -d owner-app
```

Swagger UI — <http://localhost:8084/swagger-ui/index.html>,
health — <http://localhost:8084/actuator/health/readiness>.

Особенности:

* Схема БД целиком на Liquibase (`db.changelog/owner-changelog-master.xml`), `ddl-auto` не используется.
* Spring Security в приложении не используется, поэтому `OwnerServiceApplication` исключает
  `SecurityAutoConfiguration` и `ManagementWebSecurityAutoConfiguration` — второй нужен потому,
  что spring-security лежит в classpath через `base-service-dependencies`, и без исключения
  actuator не может собрать свою цепочку фильтров и контекст не стартует.
* Адрес wallet-service для Feign задаётся переменной `INTEGRATION_WALLET_URL`.
