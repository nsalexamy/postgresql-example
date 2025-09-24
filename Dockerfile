# Build stage
FROM openjdk:21

WORKDIR /app

COPY build/libs/postgresql-example-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]