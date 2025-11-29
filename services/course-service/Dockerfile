FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /build
COPY services/course-service/pom.xml ./
COPY services/course-service/src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre AS runtime
WORKDIR /app
COPY --from=build /build/target/course-service-*.jar ./app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
