FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY common-lib ./common-lib
RUN mvn install -f common-lib/pom.xml
COPY backend/pom.xml ./backend/
RUN mvn dependency:go-offline -f backend/pom.xml
COPY backend/src ./backend/src
RUN mvn clean package -DskipTests -f backend/pom.xml

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/backend/target/demo-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
