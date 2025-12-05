# PostgreSQL Client

A comprehensive Java client for PostgreSQL database connectivity and testing.

## Project Features

- **PostgreSQL Support**: Full PostgreSQL database connectivity
- **CRUD Operations**: Complete Create, Read, Update, Delete functionality
- **Modern Java**: Built with Java21 and Maven
- **Comprehensive Testing**: Extensive test coverage with integration and unit tests
- **Logging**: SLF4J with Logback for proper logging
- **Configuration**: External configuration via application.properties

## Connection Example

### PostgreSQL Connection Example
```java
// Load configuration from application.properties
PostgresConfig config = new PostgresConfig();

// Create PostgreSQL connector using configuration
PostgresConnector postgresConnector = new PostgresConnector(
    config.getPostgresHost(),
    config.getPostgresPort(),
    config.getPostgresDatabase(),
    config.getPostgresUsername(),
    config.getPostgresPassword()
);

// Connect to database
postgresConnector.connect();

// Execute operations
try (ResultSet resultSet = postgresConnector.read("SELECT * FROM users")) {
    while (resultSet.next()) {
        System.out.println("User ID: " + resultSet.getInt("user_id"));
        System.out.println("Name: " + resultSet.getString("username"));
    }
}

// Close connection
postgresConnector.disconnect();
```

## Configuration

The application uses `application.properties` for configuration:

### PostgreSQL Configuration
```properties
postgres.host=localhost
postgres.port=5432
postgres.database=postgres
postgres.username=postgres
postgres.password=your_password
postgres.sql=SELECT * FROM users
```

## Requirements
- Java 21
- PostgreSQL running (for integration tests)
- Maven for dependency management

## Project Structure

```
src/main/java/org/daodao/jdbc/
├── JdbcClientMain.java          # Main application entry point
├── config/
│   └── PostgresConfig.java      # PostgreSQL configuration
├── connectors/
│   └── PostgresConnector.java   # PostgreSQL connection handler
├── exceptions/
│   ├── PostgresException.java   # PostgreSQL exceptions
│   └── PropertyException.java   # Property loading exceptions
└── util/
    └── Constants.java            # Application constants

src/test/java/org/daodao/jdbc/
├── connectors/
│   └── PostgresConnectorTest.java   # PostgreSQL integration tests
└── postgres/
    ├── PostgresBasicCRUDTest.java    # Basic CRUD operations
    ├── PostgresIndexingTest.java     # Index creation and management
    ├── PostgresTransactionTest.java   # ACID transaction testing
    ├── PostgresNewFeaturesTest.java   # Latest PostgreSQL features
    ├── PostgresConnectorMockitoTest.java # Unit tests with Mockito
    ├── PostgresSimpleTest.java        # Basic infrastructure test
    └── TestSuite.java                # PostgreSQL test suite
```

## Running the Application

### Using Maven
```bash
mvn compile exec:java -Dexec.mainClass="org.daodao.jdbc.JdbcClientMain"
```

## Running Tests

### All Tests
```bash
mvn test
```

### PostgreSQL Tests
```bash
# Run all PostgreSQL tests
mvn test -Dtest=org.daodao.jdbc.postgres.TestSuite

# Run specific PostgreSQL test classes
mvn test -Dtest=PostgresBasicCRUDTest
mvn test -Dtest=PostgresIndexingTest
mvn test -Dtest=PostgresTransactionTest
mvn test -Dtest=PostgresNewFeaturesTest
mvn test -Dtest=PostgresConnectorMockitoTest
mvn test -Dtest=PostgresSimpleTest
```

### PostgreSQL Test Coverage

**Total Tests**: 38 tests
- **Pass Rate**: 100% (38/38 tests pass)
- **Coverage**: All major PostgreSQL features tested
- **Compatibility**: Tests handle connection failures gracefully
- **Data Management**: Tests include proper cleanup to avoid data accumulation

**Categories**:
1. **PostgresSimpleTest**: Configuration and setup validation
2. **PostgresBasicCRUDTest**: Core PostgreSQL functionality and CRUD operations
3. **PostgresIndexingTest**: Index creation and management
4. **PostgresTransactionTest**: ACID transaction testing
5. **PostgresNewFeaturesTest**: Latest PostgreSQL features
6. **PostgresConnectorMockitoTest**: Unit testing with mocked dependencies

## Features

### PostgreSQL Features
- Table creation with various data types
- Data insertion with conflict handling
- Complex SELECT queries with conditions
- UPDATE operations with filters
- DELETE operations with constraints
- Index management (B-Tree, unique, composite, partial)
- Transaction control (commit, rollback, savepoints)
- JSONB data type operations
- Generated columns (PostgreSQL 12+)
- UPSERT operations (INSERT ... ON CONFLICT)
- Array operations and functions
- Full-text search capabilities
- Window functions
- Table partitioning (PostgreSQL 10+)

### Application Features
- Simple CRUD operations for PostgreSQL
- Custom exception handling for PostgreSQL
- Logging with SLF4J and Logback
- Comprehensive test coverage
- Java21 compatibility
- Connection pooling and SSL support

## Troubleshooting

### Common Issues

1. **PostgreSQL connection failed**
   - Ensure PostgreSQL is running
   - Verify credentials in application.properties
   - Check database name and host configuration

2. **Test failures**
   - Verify PostgreSQL is running
   - Check connection parameters
   - Ensure proper configuration in application.properties

3. **Maven build issues**
   - Ensure Java21 is properly installed
   - Check Maven version compatibility (3.6+)

### Verification Commands

```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Test compilation
mvn compile

# Run specific test
mvn test -Dtest=PostgresTestSuite
```

## License

This project is for educational and demonstration purposes.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass with Java21 toolchain
6. Submit a pull request