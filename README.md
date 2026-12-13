# ZanExplore API

A Spring Boot REST API, with a plain HTML/CSS/JavaScript front end, for **ZanExplore**: a tourism booking platform for Zanzibar. Visitors can browse tours and services, register, book, pay and leave reviews.

**Status:** in development.

Front-end preview: https://zan-explore-api.vercel.app (static pages only; the API is not deployed yet, so login and booking need the back end running locally).

## Tech stack

| Layer | Technology |
| --- | --- |
| Language | Java 21 |
| Framework | Spring Boot 3.5 (Web, Data JPA, Validation) |
| Database | PostgreSQL (Docker Compose, with pgAdmin) |
| API docs | springdoc-openapi / Swagger UI |
| Build | Maven (wrapper included) |
| Front end | HTML, CSS, vanilla JavaScript (`frontend/`) |

## Features

- Users: registration, login, profile management
- Services: tours and activities listed by providers
- Bookings: create, view, update and cancel bookings
- Payments: payment records linked to bookings
- Reviews: ratings and comments on services
- Global exception handling with clear error responses (not found, invalid credentials, duplicate email)
- CORS configuration for the separate front end

## API endpoints

Base URL: `http://localhost:8080/api`

| Resource | Base path | Operations |
| --- | --- | --- |
| Auth | `/api/auth` | `POST /login` |
| Users | `/api/users` | list, get, create, update, delete |
| Services | `/api/services` | list, get, create, update, delete |
| Bookings | `/api/bookings` | list, get, create, update, delete |
| Payments | `/api/payments` | list, get, create, update, delete |
| Reviews | `/api/reviews` | list, get, create, update, delete |

Full interactive documentation is available at `http://localhost:8080/swagger-ui.html` while the app is running.

## Project structure

```
src/main/java/tz/ac/zanexplore/wt/zanexplore_api/
├── config/        CORS configuration
├── controller/    REST controllers (Auth, User, Service, Booking, Payment, Review)
├── dto/           Request/response objects
├── entity/        JPA entities
├── exception/     Custom exceptions + global handler
├── repository/    Spring Data JPA repositories
└── service/       Business logic
frontend/          HTML pages, CSS and JavaScript client
docker-compose.yml PostgreSQL + pgAdmin for local development
```

## Run locally

Requirements: Java 21, Docker.

```bash
# 1. Create your local settings and choose your own passwords
cp .env.example .env

# 2. Start PostgreSQL (port 5433) and pgAdmin (port 5050)
docker compose up -d

# 3. Start the API (reads the same .env file)
./mvnw spring-boot:run
```

The API runs on http://localhost:8080. Open `frontend/index.html` in a browser (or serve the folder with any static server) to use the front end.

## Roadmap

- [x] Hash passwords with BCrypt (older plain-text accounts are upgraded on their next login)
- [x] Move database credentials to environment variables
- [ ] Add Spring Security with JWT authentication
- [ ] Mobile money payment integration (M-Pesa / Selcom)
- [ ] Unit and integration tests
- [ ] Deploy the API and connect the hosted front end

## Author

**Ibrahim Abdalla Sharif**, [ZanHybrid](https://zanhybrid.co.tz) · [ibrahybrid.me](https://ibrahybrid.me)

## License

[MIT](LICENSE)
