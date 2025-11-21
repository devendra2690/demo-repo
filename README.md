# Demo Microservices (Local) with Micrometer Tracing

Two Spring Boot services:

- service-b: `GET /whoami` returns hostname/IP.
- service-a: `GET /call-b` calls service-b and logs before/after.

Tracing:
- Uses `spring-boot-starter-actuator` + `micrometer-tracing-bridge-otel`.
- Logs include `traceId` and `spanId` from MDC via logback-spring.xml.

## Build

```bash
mvn clean package -DskipTests
```

## Run locally

Terminal 1:

```bash
cd service-b
java -jar target/service-b-1.0.0.jar
```

Terminal 2:

```bash
cd service-a
java -jar target/service-a-1.0.0.jar
```

Then call:

```bash
curl http://localhost:8081/call-b
```

Check console logs of both services; you should see:

```text
[traceId-spanId] ...
```

with the same `traceId` across both services for the same request.
