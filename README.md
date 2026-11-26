# BlogHub

A full-stack blogging application built with Java, Spring Boot, Spring Data JPA, Hibernate, and MySQL. The project includes a browser-based frontend served from Spring Boot static resources.

## Tech Stack

- Java 17
- Spring Boot 4.0.1
- Spring Data JPA / Hibernate
- MySQL
- HTML, CSS, JavaScript
- Maven

## Project Structure

```text
src/
├── main/
│   ├── java/in/scalive/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── exception/
│   │   ├── interceptors/
│   │   ├── repository/
│   │   └── service/
│   └── resources/
│       ├── application.properties
│       └── static/
└── test/
```

## Prerequisites

- JDK 17 or later
- MySQL Server
- A database named `blog_db`

Create the database in MySQL:

```sql
CREATE DATABASE blog_db;
```

## Database Configuration

The application reads database settings from environment variables. Set these before running the application:

- `DB_URL` — defaults to `jdbc:mysql://localhost:3306/blog_db`
- `DB_USERNAME` — defaults to `root`
- `DB_PASSWORD` — set this to your local MySQL password
- `COOKIE_SECURE` — defaults to `false` for local HTTP; set to `true` when deployed over HTTPS

Do not commit real passwords, API keys, or other secrets to GitHub.

## Run the Application

On Windows (PowerShell or Command Prompt):

```bash
set DB_USERNAME=root
set DB_PASSWORD=your_mysql_password
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_mysql_password
./mvnw spring-boot:run
```

The application is configured to run at `http://localhost:8082`.

## Notes

- Maven Wrapper files are included so Maven can be downloaded automatically when needed.
- Build output such as `target/` and IDE-specific files are excluded from version control by `.gitignore`.
