FROM eclipse-temurin:25-jre-jammy

WORKDIR /app
COPY target/*.jar DocumentService-0.0.1-SNAPSHOT.jar

EXPOSE 8084

ENTRYPOINT ["java", "-jar", "DocumentService-0.0.1-SNAPSHOT.jar"]