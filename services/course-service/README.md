# Course Service

This JAX-WS SOAP microservice manages university courses and schedules through a `CourseService` web service.

## Build
```bash
mvn -pl services/course-service clean package
```

## Run
```bash
java -jar services/course-service/target/course-service-1.0.0-shaded.jar
```

The service listens on `http://localhost:8082/course-service`, and the WSDL is available at `http://localhost:8082/course-service?wsdl`.