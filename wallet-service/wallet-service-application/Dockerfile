# syntax=docker/dockerfile:1

# Сборка идёт от корня репозитория: build.context в docker-compose.yml = "."
# Приложение зависит от модулей base-service, поэтому собираем его вместе с зависимостями (-am).

FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace

# Сначала только POM'ы — слой кэшируется и не пересобирается при правке кода.
COPY pom.xml ./
COPY base-service/pom.xml base-service/
COPY base-service/base/pom.xml base-service/base/
COPY base-service/base-api/pom.xml base-service/base-api/
COPY base-service/base-build-parent/pom.xml base-service/base-build-parent/
COPY base-service/base-platform-bom/pom.xml base-service/base-platform-bom/
COPY base-service/base-service-dependencies/pom.xml base-service/base-service-dependencies/
COPY wallet-service/pom.xml wallet-service/
COPY wallet-service/wallet-service-api/pom.xml wallet-service/wallet-service-api/
COPY wallet-service/wallet-service-application/pom.xml wallet-service/wallet-service-application/
COPY owner-service/pom.xml owner-service/
COPY owner-service/owner-service-api/pom.xml owner-service/owner-service-api/
COPY owner-service/owner-application/pom.xml owner-service/owner-application/

RUN mvn -B -q -pl wallet-service/wallet-service-application -am dependency:go-offline

COPY . .
RUN mvn -B -q -pl wallet-service/wallet-service-application -am clean package -DskipTests \
    && cp wallet-service/wallet-service-application/target/wallet-application-*.jar /workspace/app.jar

FROM eclipse-temurin:21-jre-jammy AS runtime

# curl нужен для HEALTHCHECK; пакет лёгкий, отладка контейнера того стоит.
RUN apt-get update \
    && apt-get install -y --no-install-recommends curl \
    && rm -rf /var/lib/apt/lists/* \
    && groupadd --system app \
    && useradd --system --gid app --home /app --shell /usr/sbin/nologin app

WORKDIR /app
COPY --from=build /workspace/app.jar /app/app.jar

EXPOSE 8083

ENV JAVA_OPTS=""
ENV JAVA_TOOL_OPTIONS=""

USER app

HEALTHCHECK --interval=15s --timeout=5s --start-period=60s --retries=10 \
    CMD curl -fsS http://localhost:8083/actuator/health/readiness || exit 1

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]
