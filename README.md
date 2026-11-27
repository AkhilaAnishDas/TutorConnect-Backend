# TutorConnect Backend

Spring Boot 3.5 / Java 21 / PostgreSQL REST API starter implementation.

## Requirements
- JDK 21
- PostgreSQL 14+
- Maven 3.9+ (or add the Maven wrapper from your IDE)

## 1. Create database
```bash
createdb -O tutorconnect tutorconnect_db
```
If the PostgreSQL role does not exist:
```sql
CREATE USER tutorconnect WITH PASSWORD 'change-this-password';
CREATE DATABASE tutorconnect_db OWNER tutorconnect;
```

## 2. Configure database password
Edit `src/main/resources/application.properties`, or set environment variables:
```bash
export DB_URL=jdbc:postgresql://localhost:5432/tutorconnect_db
export DB_USERNAME=tutorconnect
export DB_PASSWORD='your-postgres-password'
```
Set a strong Base64 JWT secret in `JWT_SECRET` for anything beyond local development.

## 3. Run
```bash
mvn spring-boot:run
```
or in IntelliJ/VS Code run `TutorconnectApplication`.

Server: http://localhost:8080  
Swagger: http://localhost:8080/swagger-ui/index.html

## API examples

### Register a student
`POST /api/auth/register`
```json
{"name":"Akhila","email":"student@example.com","password":"StrongPass123","role":"STUDENT"}
```

### Register a tutor
`POST /api/auth/register`
```json
{"name":"Tutor One","email":"tutor@example.com","password":"StrongPass123","role":"TUTOR"}
```
Copy the returned `token` and use `Authorization: Bearer TOKEN` for protected APIs.

### Create tutor profile
`POST /api/tutors/profile`
```json
{"bio":"Experienced mathematics tutor","qualification":"M.Sc Mathematics","experienceYears":4,"hourlyRate":500,"mode":"ONLINE"}
```

### Create subject
`POST /api/subjects`
Requires an ADMIN token. For initial local setup, insert subjects directly:
```sql
INSERT INTO subjects(name,description) VALUES ('Mathematics','School and college mathematics'),('Physics','Physics tutoring'),('Computer Science','Programming and CS fundamentals');
```

### Book a tutor
`POST /api/bookings`
```json
{"tutorId":2,"subjectId":1,"startAt":"2027-01-10T10:00:00","endAt":"2027-01-10T11:00:00","notes":"Algebra revision"}
```

### View own bookings
`GET /api/bookings/my`

### Tutor confirms booking
`PATCH /api/bookings/1/status`
```json
{"status":"CONFIRMED"}
```

### Mark completed
`PATCH /api/bookings/1/status`
```json
{"status":"COMPLETED"}
```

### Student review
`POST /api/reviews`
```json
{"bookingId":1,"rating":5,"comment":"Very helpful session"}
```

## Main endpoints
- `POST /api/auth/register`, `POST /api/auth/login`, `GET /api/auth/me`
- `GET /api/tutors`, `GET /api/tutors/{id}`, `POST /api/tutors/profile`, `PUT /api/tutors/profile`
- `GET /api/subjects`
- `POST /api/bookings`, `GET /api/bookings/my`, `PATCH /api/bookings/{id}/status`, `PATCH /api/bookings/{id}/cancel`
- `POST /api/reviews`, `GET /api/reviews/tutor/{id}`

## Important notes
- This is a functional academic project backend foundation, not a production deployment.
- Database tables are created/updated by Hibernate (`ddl-auto=update`).
- JWT secret in the sample properties is for local development only. Replace it before deployment.
- Availability calendar management, tutor-subject mapping, email notifications, admin bootstrap and frontend integration are sensible next extensions.
