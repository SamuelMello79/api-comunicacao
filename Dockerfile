FROM maven:3.8.4-openjdk-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

COPY --from=build /app/target/comunicacao_api-0.0.1-SNAPSHOT.jar /app/api-comunicacao.jar
EXPOSE 8084
CMD ["java", "-jar", "api-comunicacao.jar"]