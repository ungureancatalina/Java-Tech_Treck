FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY auth-service/pom.xml ./
COPY common-lib ../common-lib
RUN mvn dependency:go-offline -f ../common-lib/pom.xml && mvn install -f ../common-lib/pom.xml
RUN mvn dependency:go-offline
COPY auth-service/src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/auth-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
