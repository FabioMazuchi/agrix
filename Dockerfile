FROM maven:3-openjdk-17 as build-image
WORKDIR /to-build-app
COPY . .
RUN mvn dependency:go-offline
RUN mvn clean package

# 2º ESTÁGIO
FROM eclipse-temurin:17-jre-alpine
COPY --from=build-image /to-build-app/target/agrix-1.0-SNAPSHOT.jar /app/app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
