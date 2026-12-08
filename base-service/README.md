# base-service

Общий слой сборки. Публикуется в локальный Maven-репозиторий и используется обоими приложениями.

| Модуль | Назначение |
|---|---|
| `base-platform-bom` | import-BOM со версиями сторонних библиотек. Наследоваться от него нельзя, только `scope=import`. |
| `base-build-parent` | parent для всех модулей проекта: версии плагинов, компилятор, энфорсер, `spring-boot-maven-plugin`. |
| `base` | parent для API-модулей сервисов. |
| `base-api` | общие контракты. Зависимости — `provided`, в рантайм приложений не попадают. |
| `base-service-dependencies` | общий набор зависимостей приложений (JPA, Liquibase, PostgreSQL, springdoc, validation, actuator). |

Сборка и установка:

```bash
mvn clean install
```

Подробнее — [README.md](../README.md) в корне проекта.
