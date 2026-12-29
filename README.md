# Supplier Ticket Tracker — Spring Boot lab

A local, synthetic lab project built to close specific skill gaps for a
Software Engineer Intern role: Java, Spring Boot, Spring MVC, Spring Security,
Spring Data JPA / Hibernate, JSP, JSF (Jakarta Faces), Maven, MySQL, REST APIs
and Postman-style API testing. It is **not** production software and was not
built for any employer; supplier names and tickets are made up.

## What it does

Tracks supplier-support tickets (title, supplier, priority, status, assignee)
with an SLA due time computed from priority
(CRITICAL 4h, HIGH 8h, MEDIUM 24h, LOW 72h) and an overdue flag.

- **Spring Security** — form login (JSP page) for the web UI, HTTP Basic for
  the REST API, BCrypt password hashing, users/roles stored in the database
  (`app_user` table, loaded through JPA), CSRF protection on browser forms.
- **Spring Data JPA / Hibernate** — `SupplierTicket` and `AppUser` entities,
  `JpaRepository` interfaces with derived queries, transactional service layer.
- **JSP views** — `login.jsp` and `tickets.jsp` (JSTL + Spring form tags,
  validation errors shown inline).
- **JSF view** — `dashboard.xhtml` (Jakarta Faces via JoinFaces) showing
  ticket counts by status from a Spring backing bean.
- **REST API** — `GET/POST /api/tickets`, `PATCH /api/tickets/{id}/status`,
  with Bean Validation. See `postman_collection.json`.
- **Databases** — embedded H2 by default so it runs anywhere; a `mysql`
  profile (`application-mysql.properties`) switches to MySQL with the
  MySQL Connector/J driver and Hibernate MySQL dialect. Credentials come
  from `DB_USERNAME` / `DB_PASSWORD` environment variables.

## Run

Requires JDK 21 and Maven 3.9+.

```bash
mvn test                 # 10 tests: security, API, JPA, JSP view resolution, JSF rendering
mvn spring-boot:run      # http://localhost:8080/login
```

Demo users seeded for local runs only: `admin` / `admin123` (ROLE_ADMIN),
`praveen` / `user123` (ROLE_USER). Change or remove the seeder before any
real deployment.

MySQL profile:

```bash
# create database supplier_tracker in MySQL first
DB_USERNAME=root DB_PASSWORD=yourpassword mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Layout

```
src/main/java/com/praveen/suppliertracker/
  config/    SecurityConfig (filter chain, BCrypt, JPA user-details), DataSeeder
  model/     AppUser, SupplierTicket (JPA entities)
  repository/ Spring Data JPA repositories
  service/   TicketService (SLA rules, transactions)
  web/       TicketController (JSP), TicketApiController (REST), DashboardBean (JSF)
src/main/webapp/WEB-INF/jsp/   login.jsp, tickets.jsp
src/main/webapp/dashboard.xhtml
src/test/java/...              integration + unit tests (MockMvc, spring-security-test)
postman_collection.json
```

## Honest scope

Local lab only: no production deployment, no real supplier data, H2 in-memory
by default, demo passwords in the seeder, Basic auth instead of tokens for the
API. MySQL support is wired and configured but the test suite runs on H2.
