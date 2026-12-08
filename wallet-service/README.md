# wallet-service

Микросервис кошельков. Порт **8083**, схема PostgreSQL — `wallet`, локальная БД — `wallet` на 5433.

| Модуль | Назначение |
|---|---|
| `wallet-service-api` | контракты REST (`AuthRestApi`, `WalletRestApi`, `PaymentRestApi`) и Feign-клиент `WalletFeignClient`. |
| `wallet-application` | приложение: контроллеры, сервисы, репозитории, Liquibase-изменения, шифрование PIN. |

Сборка (нужен установленный `base-service`, см. корневой [README.md](../README.md)):

```bash
mvn -f ../base-service/pom.xml clean install
mvn clean verify
```

Запуск в общем контуре:

```bash
docker compose up --build -d wallet-app
```

Swagger UI — <http://localhost:8083/swagger-ui/index.html>,
health — <http://localhost:8083/actuator/health/readiness>.

Особенности:

* Схема БД целиком на Liquibase (`db.changelog/wallet-changelog-master.xml`), `ddl-auto` не используется.
* Перед созданием кошелька сервис ходит в owner-service и проверяет существование владельца;
  адрес задаётся переменной `INTEGRATION_OWNER_URL`.
* PIN шифруется BouncyCastle (`bcprov` объявлен явно, а не «приползает» транзитивно).
  Ключ берётся из `app.security.pin-key`, перекрывается переменной `APP_SECURITY_PIN_KEY`.
  Поворот ключа делает уже сохранённые PIN невосстанавливаемыми — см. задачу OW-041.
* Начисление процентов повешено на `@Scheduled` с cron из `interest.accrual.shedule.cron`.
