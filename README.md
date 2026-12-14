# PPP: emergency volunteer matching API

Spring Boot (Java 21) REST API that assigns the closest available volunteer with the right skills to an emergency.

- `POST /api/matching/{urgenceId}/match` picks, among available volunteers whose skills match the emergency type, the one with the shortest Haversine distance, and records the assignment.
- Data layer: Spring Data JPA with MySQL (`Utilisateur`, `Urgence`, `Matching` entities).

## Run

```bash
./mvnw spring-boot:run
```

Create `src/main/resources/application.properties` with your MySQL `spring.datasource.*` settings first.
