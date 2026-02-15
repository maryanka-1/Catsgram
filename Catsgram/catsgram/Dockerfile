# FROM maven:3.9-eclipse-temurin-17 AS build
# WORKDIR /catsgram
# COPY src ./src
# RUN mvn clean package -DskipTests
FROM eclipse-temurin:21-jdk
ENV JAVA_TOOL_OPTIONS=-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:8081
# FROM amazoncorretto:11-alpine-jdk
COPY target/*.jar catsgram.jar
ENTRYPOINT ["java", "-jar", "/catsgram.jar"]


