# Estágio 1: Build da aplicação usando Gradle
FROM gradle:8.5-jdk17 AS build
COPY --chown=gradle:gradle . /home/gradle/src
WORKDIR /home/gradle/src
RUN gradle build -x test # Compila o projeto pulando os testes para agilizar

# Estágio 2: Execução da aplicação
FROM openjdk:17-jdk-slim
EXPOSE 8081
COPY --from=build /home/gradle/src/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]