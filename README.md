Productivity Modular Scaffold

Structure:
- src/main/java/com/yourapp/modules/... contains modules (auth, task)
- src/main/resources contains application.yml and flyway migration

How to run:
- Ensure Java 17 and Maven are installed.
- Start Postgres locally, set SPRING_DATASOURCE_* env vars.
- Build: mvn clean package
- Run: java -jar target/productivity-modular-0.0.1-SNAPSHOT.jar

Notes:
- This scaffold is minimal to get you started with a modular monolith layout.
- Next: I can add full DTOs, MapStruct mappers, JPA adapters for Task, JWT auth, and unit tests.
