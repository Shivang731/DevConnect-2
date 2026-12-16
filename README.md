# DevConnect API — Lab 01

## Setup

This project uses Java 17, Spring Boot, PostgreSQL, and Maven. Create a local PostgreSQL database named `devconnecta`, then configure `spring.datasource.username` and `DB_PASSWORD` in `application.properties` or as environment variables. The password is intentionally not committed.

Run with:

```bash
./mvnw spring-boot:run
```

## Endpoints

Developer endpoints are under `/api/v1/developers`; project endpoints are under `/api/v1/projects`.

- `GET /` — list records
- `GET /{id}` — retrieve one record
- `POST /` — create using a request DTO
- `PUT /{id}` — replace editable fields
- `PATCH /{id}` — update supplied non-null fields; omitted and explicit `null` fields remain unchanged
- `GET /search?skill=Java` — search by skill
- Projects additionally support `GET /developers/{developerId}`

Project create/update requests use `ownerId` and a list of skill names. Responses expose related records as IDs or skill-name summaries, never as nested JPA entities.

## Verification checklist

The API should be checked with create, retrieve, list, PUT, PATCH, matching and nonmatching skill searches, project lookup by developer, unknown IDs, and duplicate developer email/phone cases. Confirm the data remains after restarting the application and that response JSON contains no recursive entity relationships.
