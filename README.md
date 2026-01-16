# Index Management System

A comprehensive system for managing various indices and metrics built with Spring Boot.

## Features

- RESTful API for index metric management
- CRUD operations for index metrics
- Advanced query capabilities with pagination
- Support for multiple index types and categories
- Status-based filtering
- Keyword search functionality
- Swagger UI for API documentation
- Global exception handling
- Input validation
- H2 in-memory database for development
- MySQL support for production

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.1
- **Spring Data JPA**: For database operations
- **MySQL**: Production database
- **H2**: Development and testing database
- **Lombok**: Reduce boilerplate code
- **SpringDoc OpenAPI**: API documentation (Swagger UI)
- **Maven**: Dependency management and build tool

## Project Structure

```
index-management-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── index/
│   │   │           └── management/
│   │   │               ├── IndexManagementApplication.java
│   │   │               ├── common/           # Common utilities
│   │   │               ├── controller/       # REST controllers
│   │   │               ├── dto/              # Data Transfer Objects
│   │   │               ├── entity/           # JPA entities
│   │   │               ├── exception/        # Exception handling
│   │   │               ├── repository/       # Data repositories
│   │   │               └── service/          # Business logic
│   │   └── resources/
│   │       └── application.yml               # Application configuration
│   └── test/                                 # Test files
├── pom.xml                                   # Maven configuration
└── README.md
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher (for production)

### Installation

1. Clone the repository:
```bash
git clone https://github.com/yourusername/index-management-system.git
cd index-management-system
```

2. Configure the database (for production):
   - Create a MySQL database named `index_management`
   - Update database credentials in `src/main/resources/application.yml`

3. Build the project:
```bash
mvn clean install
```

4. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080/api`

### Development Mode

By default, the application runs in development mode with an H2 in-memory database.
No additional database setup is required.

Access H2 Console: `http://localhost:8080/api/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave empty)

### API Documentation

Once the application is running, you can access the Swagger UI at:
```
http://localhost:8080/api/swagger-ui.html
```

The OpenAPI documentation is available at:
```
http://localhost:8080/api/v3/api-docs
```

## API Endpoints

### Index Metrics

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/index-metrics` | Create a new index metric |
| PUT | `/api/index-metrics/{id}` | Update an index metric |
| DELETE | `/api/index-metrics/{id}` | Delete an index metric |
| GET | `/api/index-metrics/{id}` | Get index metric by ID |
| GET | `/api/index-metrics/code/{code}` | Get index metric by code |
| GET | `/api/index-metrics` | Get all index metrics |
| POST | `/api/index-metrics/query` | Query index metrics with pagination |
| GET | `/api/index-metrics/type/{type}` | Get index metrics by type |
| GET | `/api/index-metrics/status/{status}` | Get index metrics by status |

## Configuration

### Profiles

- `dev`: Development profile (H2 database)
- `prod`: Production profile (MySQL database)

To run with a specific profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

## Data Model

### IndexMetric Entity

| Field | Type | Description |
|-------|------|-------------|
| id | Long | Primary key |
| name | String | Index metric name |
| code | String | Unique index code |
| type | String | Index metric type |
| unit | String | Measurement unit |
| description | String | Detailed description |
| status | Integer | Status (1: Active, 0: Inactive) |
| category | String | Category classification |
| threshold | Double | Threshold value |
| createTime | LocalDateTime | Creation timestamp |
| updateTime | LocalDateTime | Last update timestamp |
| createdBy | String | Creator |
| updatedBy | String | Last updater |

## Example Usage

### Create an Index Metric

```bash
curl -X POST http://localhost:8080/api/index-metrics \
  -H "Content-Type: application/json" \
  -d '{
    "name": "CPU Usage",
    "code": "CPU_USAGE",
    "type": "PERFORMANCE",
    "unit": "%",
    "description": "CPU usage percentage",
    "status": 1,
    "category": "System Metrics",
    "threshold": 80.0,
    "createdBy": "admin"
  }'
```

### Query Index Metrics

```bash
curl -X POST http://localhost:8080/api/index-metrics/query \
  -H "Content-Type: application/json" \
  -d '{
    "type": "PERFORMANCE",
    "status": 1,
    "pageNum": 1,
    "pageSize": 10
  }'
```

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is licensed under the MIT License.

## Contact

For questions or support, please open an issue in the GitHub repository.
