# Enterprise ERP REST API

[![CI](https://github.com/SameeulKhondokerJisan/enterprise-erp-system/actions/workflows/ci.yml/badge.svg)](https://github.com/SameeulKhondokerJisan/enterprise-erp-system/actions/workflows/ci.yml)

A Spring Boot REST API for five ERP records: employees, departments, attendance, payroll and projects. Each module has create and list endpoints with input validation; payroll totals are computed by the server.

## Features

- Create and list endpoints for employees, departments, attendance, payroll and projects
- Payroll total computed as basic salary plus bonus (a total sent by the client is ignored)
- Validation with field errors: required names with length limits, e-mail format, salaries of 0 or more with at most two decimal places, ISO dates. An `id` sent in a create request is ignored, so it cannot overwrite an existing record. Errors use the RFC 9457 problem format.
- Money stored as `BigDecimal`, dates as `LocalDate`
- OpenAPI description and Swagger UI
- API tests with MockMvc against an in-memory H2 database, run by GitHub Actions on every push and pull request

## Tech stack

Java 17, Spring Boot 4.2 (Web MVC, Data JPA, Validation), MySQL, Lombok, springdoc-openapi, Maven; H2 and JUnit 5 for tests.

## API

| Method | Path | Example body |
|---|---|---|
| POST, GET | `/erp/employees` | `{"name": "Nadia Rahman", "email": "nadia@example.com", "position": "Analyst", "salary": 50000}` |
| POST, GET | `/erp/departments` | `{"name": "Finance", "location": "Dhaka"}` |
| POST, GET | `/erp/attendance` | `{"employeeName": "Nadia Rahman", "date": "2026-12-01", "status": "PRESENT"}` |
| POST, GET | `/erp/payroll` | `{"employeeName": "Nadia Rahman", "basicSalary": 50000, "bonus": 5000}` |
| POST, GET | `/erp/projects` | `{"projectName": "Payroll audit", "manager": "Nadia Rahman", "deadline": "2027-03-31"}` |

`POST` returns 201 with the stored record; `GET` lists all records of that module.

## Run it

1. Start MySQL and create the database:

   ```sql
   CREATE DATABASE erp_system;
   ```

2. Set the database credentials, which `application.properties` reads from the environment:

   ```bash
   export DB_USERNAME=root
   export DB_PASSWORD=your_mysql_password
   ```

3. Start the API (the Maven wrapper downloads Maven if needed):

   ```bash
   cd enterprise-erp-system
   ./mvnw spring-boot:run
   ```

The API runs at `http://localhost:8081`. Swagger UI is at `http://localhost:8081/swagger-ui.html`.

## Tests

```bash
cd enterprise-erp-system
./mvnw verify
```

The tests use an in-memory H2 database, so they need no MySQL server.

## Project structure

```text
enterprise-erp-system/src/main/java/com/erp/
  controller/   EmployeeController and ErpController (REST endpoints)
  service/      ERPService (payroll total, saving and listing)
  repository/   Spring Data JPA repositories
  entity/       Employee, Department, Attendance, Payroll, Project
  config/       GlobalExceptionHandler (problem responses)
```

## Limitations

- No authentication, update or delete endpoints.
- Records refer to employees by name rather than by id.
- Hibernate creates the schema (`ddl-auto=update`); there are no database migrations.

## License

MIT. See [LICENSE](LICENSE).
