<!-- Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026 -->
# Khazar Library

Independent Spring Boot Library Manager lab. This project implements the validation, exception handling and Thymeleaf exercises from the two guides. It uses Java 21, Spring Boot 4.2.0, Gradle 9.9.2, H2 and JPA.

## Run

Install JDK 21 and allow internet access for the first Gradle build.

Windows PowerShell

```powershell
.\gradlew.bat bootRun
```

Linux or macOS

```bash
chmod +x gradlew
./gradlew bootRun
```

Open http://localhost:8080/books for the list, or http://localhost:8080/books/new to add a book. The H2 console is at http://localhost:8080/h2-console with JDBC URL `jdbc:h2:mem:library`, user `sa` and an empty password. The database is in memory and resets when the application stops.

## REST API

| Method | Path | Result |
| --- | --- | --- |
| POST | /api/books | Create a book, 200 |
| GET | /api/books | List books |
| GET | /api/books/{id} | Get a book |

Example request body

```json
{"title":"1984","author":"George Orwell","isbn":"9780451524935","pages":328}
```

Send it as `application/json` to POST /api/books. Validation returns 400 with field errors, a missing book returns 404, and duplicate ISBN returns 409. The HTML form displays field errors and a one-time success message after saving.

## Tests

```powershell
.\gradlew.bat test
.\gradlew.bat bootJar
```

The tests cover DTO validation, creation and lookup, duplicate ISBN, missing books, page rendering and form submission.

## Security exercise

The lab asks for a temporary Spring Security observation and then removal. A separate temporary copy was run with the security starter. The default sign-in page and 401 response were observed, and an authenticated request returned 200. The submitted project intentionally has no security starter or JWT login endpoint. The JWT in the guide is a decoding example. See `ANSWERS.md` for the answers and observations.

## Evidence

Screenshots in `screenshots/` show the populated list, details, form, validation errors and the temporary security experiment. The security log excerpt is redacted to protect the generated password.

## Structure

- `entity/`, `repository/`, `service/` contain persistence and business logic.
- `dto/` and `mapper/` separate API data from the entity.
- `controller/` contains REST and HTML controllers.
- `exception/` contains the common JSON error handler.
- `templates/` contains pages and shared header/footer fragments.
- `static/` contains CSS and the library logo.