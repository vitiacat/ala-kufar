Реализация учебного задания по созданию RESTful сервиса на стеке Spring. Фокус на базовой интеграции Spring Security и Nuxt 3.

### Core Stack
- **Backend:** Java 25, Spring Boot 3, Spring Data JPA.
- **Security:** Spring Security (JWT).
- **Frontend:** Nuxt 3 + Nuxt UI (Tailwind).
- **Database:** PostgreSQL.

### Project Structure
- `/`: Spring Boot приложение (REST API).
- `/frontend`: Nuxt.js клиент.

### Setup & Run

**Backend:**
```bash
./mvnw spring-boot:run
```

**Frontend:**
```bash
cd frontend && bun install && bun run dev
```

![Screenshot](assets/1.png)