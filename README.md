# Laker Java API

Spring Boot conversion of the Python FastAPI MVC pagination sample.

## Project Flow

Requests flow through the same layers as the original project:

1. Controller receives `/api/v1/.../search` requests.
2. Service applies business mapping and response creation.
3. Repository queries entities with filters, sorting, and pagination.
4. DTO classes define request and response payloads.

## Implemented Endpoints

- `POST /api/v1/users/search`
- `POST /api/v1/members/search`
- `POST /api/v1/claims/search`
- `GET /api/v1/health`

## Run

```bash
mvn spring-boot:run
```

The default profile uses an in-memory H2 database. Set the datasource properties in
`src/main/resources/application.yml` for PostgreSQL.

## Example Request

```json
{
  "searchRequest": {
    "memberId": "1"
  },
  "sort": {
    "sortBy": "id",
    "sortDir": "ASC"
  },
  "pagination": {
    "page": 1,
    "pageSize": 20
  }
}
```
