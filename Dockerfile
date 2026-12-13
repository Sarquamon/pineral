FROM docker.io/library/eclipse-temurin:21-jre-alpine
LABEL authors="salo"

WORKDIR /app

COPY build/libs/*.jar app.jar

EXPOSE 9000

ENTRYPOINT ["java", "-jar", "app.jar"]
