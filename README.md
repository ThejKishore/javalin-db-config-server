# Config Server

A centralized configuration management server built with Kotlin, Javalin, HTMX, and H2 database.

## Features

- Store and manage application configurations by application/profile/label
- REST API to serve configurations as YAML
- Modern web-based admin UI with HTMX for dynamic updates
- Add, edit, and delete configuration properties
- Filter and view configurations by application, profile, and label

## Tech Stack

- **Kotlin** - Programming language
- **Javalin 6.7.0** - Web framework
- **JDBI 3** - Database access
- **H2** - Embedded database
- **HikariCP** - Connection pooling
- **Koin** - Dependency injection
- **HTMX** - Dynamic UI updates
- **Pico CSS** - Minimal styling

## Getting Started

### Prerequisites

- JDK 17 or higher
- Gradle

### Running the Application

```bash
./gradlew run
```

The server will start on `http://localhost:7070`

- Admin UI: http://localhost:7070/admin
- API: http://localhost:7070/config/{app}/{profile}/{label}

### API Endpoints

```bash
# Get configuration as YAML
GET /config/{app}/{profile}/{label}
GET /config/{app}/{profile}

# Examples:
curl http://localhost:7070/config/my-service/production/master
curl http://localhost:7070/config/my-service/development
```

### Admin UI

Navigate to http://localhost:7070/admin to:

1. **View Properties**: Filter by application, profile, and label
2. **Add New Property**: Use the form to add configuration
3. **Edit Property**: Update values inline
4. **Delete Property**: Remove configurations with confirmation

## Database

The application uses an H2 embedded database stored in `./data/configdb.mv.db`

### Schema

Table: `properties`
- application_name (VARCHAR)
- profile (VARCHAR)
- label (VARCHAR)
- property_key (VARCHAR)
- property_value (TEXT)

Primary Key: (application_name, profile, label, property_key)

## Building

```bash
# Build the project
./gradlew build

# Run tests
./gradlew test

# Create distribution
./gradlew assembleDist
```

## License

MIT License