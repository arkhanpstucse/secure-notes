# Secure Note-Taking Application

A Spring Boot REST API with HTTP Basic Authentication and Role-Based Access Control (RBAC).

---

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Security (HTTP Basic Auth)
- Spring Data JPA
- H2 In-Memory Database
- Lombok

---

## Running the Application

```bash
./mvnw spring-boot:run
```

The server starts on **http://localhost:8080**

---

## API Reference

### Public Endpoints (No Auth Required)

| Method | Endpoint                    | Description              |
|--------|-----------------------------|--------------------------|
| POST   | /api/auth/register/user     | Register a USER account  |
| POST   | /api/auth/register/admin    | Register an ADMIN account|

**Request body:**
```json
{ "username": "alice", "password": "secret123" }
```

---

### User Endpoints (ROLE_USER — Basic Auth required)

| Method | Endpoint           | Description                          |
|--------|--------------------|--------------------------------------|
| POST   | /api/notes         | Create a note (owner = current user) |
| GET    | /api/notes         | Get all your notes                   |
| GET    | /api/notes/{id}    | Get one of your notes by ID          |
| PUT    | /api/notes/{id}    | Update one of your notes             |
| DELETE | /api/notes/{id}    | Delete one of your notes             |

**Create / Update request body:**
```json
{ "title": "My Note", "content": "Note body here" }
```

---

### Admin Endpoints (ROLE_ADMIN — Basic Auth required)

| Method | Endpoint                  | Description                    |
|--------|---------------------------|--------------------------------|
| GET    | /api/admin/notes          | Get ALL notes in the system    |
| DELETE | /api/admin/notes/{id}     | Delete ANY note by ID          |

---

## Testing with curl

### 1. Register users
```bash
# Register a regular user
curl -X POST http://localhost:8080/api/auth/register/user \
  -H "Content-Type: application/json" \
  -d '{"username":"alice","password":"pass123"}'

# Register an admin
curl -X POST http://localhost:8080/api/auth/register/admin \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

### 2. Create a note (as alice)
```bash
curl -X POST http://localhost:8080/api/notes \
  -u alice:pass123 \
  -H "Content-Type: application/json" \
  -d '{"title":"Shopping List","content":"Milk, Eggs, Bread"}'
```

### 3. Get all your notes
```bash
curl http://localhost:8080/api/notes -u alice:pass123
```

### 4. Admin — view all notes
```bash
curl http://localhost:8080/api/admin/notes -u admin:admin123
```

### 5. Admin — delete any note
```bash
curl -X DELETE http://localhost:8080/api/admin/notes/1 -u admin:admin123
```

---

## Security Design

- **HTTP Basic Auth** sends `Authorization: Basic <base64(user:pass)>` on every request.
- **BCrypt** is used to hash all passwords before storing.
- **Stateless sessions** — no cookies, no server-side session state.
- **Ownership enforcement** — users can only read/modify/delete notes they own.
- **Role-based URL access** — `/api/admin/**` is locked to `ROLE_ADMIN`.

---

## H2 Console (Dev)

Visit **http://localhost:8080/h2-console**  
JDBC URL: `jdbc:h2:mem:notesdb`  
Username: `sa` | Password: *(empty)*
