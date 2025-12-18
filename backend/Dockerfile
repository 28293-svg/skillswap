# Use Eclipse Temurin instead of openjdk:17-jdk-slim
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Use the EXACT filename from your Maven build
COPY target/skillswap-backend-1.0.0.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]