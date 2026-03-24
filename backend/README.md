# Student Query Management Backend (Java)

This backend now uses Java + Spring Boot instead of Node.js.

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data MongoDB
- BCrypt password hashing
- JWT authentication

## Environment Variables

Set these in your shell before running:

- `MONGO_URI` (example: `mongodb://localhost:27017/student_query_management`)
- `JWT_SECRET` (must be a long secret string)
- `PORT` (optional, defaults to `5000`)

## Run Locally

From the `backend` folder:

```bash
mvn spring-boot:run
```

The API will run at `http://localhost:5000`.

## API Endpoints

- `GET /api/queries`
- `POST /api/queries`
- `DELETE /api/queries/{id}`
- `POST /api/auth/register`
- `POST /api/auth/login`
