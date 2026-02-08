#  F1 Management System - RESTful API

A comprehensive Formula 1 team management system built with Spring Boot, implementing Design Patterns, SOLID principles, and RESTful architecture.

##  Project Overview

This system manages F1 drivers, engineers, teams, and race information through a RESTful API. It demonstrates professional backend architecture with design patterns integration and adherence to component principles.

### Key Features
- Full CRUD operations for Drivers, Engineers, Teams, and Races
- Design Patterns: Singleton, Factory, Builder
- Component Principles: REP, CCP, CRP
- SOLID principles throughout
- Global exception handling
- Swagger API documentation
- H2 in-memory database with console access

---

##  Design Patterns Implementation

### 1. Singleton Pattern

**Purpose**: Ensure single shared instances across the application

**Implementations**:

#### ApplicationConfig (`patterns/ApplicationConfig.java`)
```java
@Component
public class ApplicationConfig {
    private static ApplicationConfig instance;
    
    public static synchronized ApplicationConfig getInstance() {
        if (instance == null) {
            instance = new ApplicationConfig();
        }
        return instance;
    }
}
```
**Usage**: Application-wide configuration management

#### DatabaseConfigManager (`patterns/DatabaseConfigManager.java`)
- Manages database connection settings
- Single point of configuration access
- Thread-safe implementation

#### LoggingService (`patterns/LoggingService.java`)
- Centralized logging mechanism
- Used across all services for consistent logging
- Example: `logger.info("Creating new driver: " + name)`

### 2. Factory Pattern

**Purpose**: Create subclasses of abstract Person entity

**Implementation**: `patterns/PersonFactory.java`

```java
public class PersonFactory {
    public enum PersonType { DRIVER, ENGINEER }
    
    public static Person createPerson(PersonType type) {
        switch (type) {
            case DRIVER: return new Driver();
            case ENGINEER: return new Engineer();
        }
    }
}
```

**Benefits**:
- Easy extension for new person types (e.g., TeamManager, Mechanic)
- Centralized object creation logic
- Returns base type (Person) for polymorphism

### 3. Builder Pattern

**Purpose**: Construct complex objects with many optional parameters

**Implementation**: `patterns/RaceBuilder.java`

```java
Race race = new RaceBuilder()
    .withName("Monaco Grand Prix")
    .withCircuit("Circuit de Monaco")
    .withCountry("Monaco")
    .withDate(LocalDate.of(2024, 5, 26))
    .withLaps(78)
    .withCircuitLength(3.337)
    .withNotes("Street circuit with 19 corners")
    .build();
```

**Benefits**:
- Fluent API for readable code
- Optional parameters support
- Validation before object creation
- Used in `RaceService.createRaceWithBuilder()`

---

##  Component Principles

### REP - Reuse/Release Equivalence Principle

**Package Structure**:
```
patterns/       - Reusable design pattern implementations
utils/          - Utility classes for common operations
repository/     - Data access layer (reusable with different services)
```

### CCP - Common Closure Principle

**Grouped by Change Reason**:
```
controller/     - All REST endpoint changes
service/        - All business logic changes
model/          - All entity definition changes
exception/      - All error handling changes
```

### CRP - Common Reuse Principle

- Modules depend only on what they use
- No forced dependencies on unused classes
- Service layer doesn't depend on controller layer
- Repository layer is independent of service implementations

---

##  SOLID Principles

### Single Responsibility Principle (SRP)
- **DriverController**: Only handles HTTP requests/responses
- **DriverService**: Only contains business logic
- **DriverRepository**: Only performs database operations

### Open/Closed Principle (OCP)
- **Person** abstract class: Open for extension (Driver, Engineer), closed for modification
- **PersonFactory**: Can add new person types without modifying existing code

### Liskov Substitution Principle (LSP)
- Driver and Engineer can substitute Person
- All methods expecting Person work with subclasses

### Interface Segregation Principle (ISP)
- JpaRepository provides only needed methods
- No forced implementation of unused interfaces

### Dependency Inversion Principle (DIP)
- Services depend on Repository interfaces, not implementations
- Controllers depend on Service abstractions
- Constructor injection used throughout

---

##  REST API Documentation

### Base URL
```
http://localhost:8080/api
```

### Endpoints

#### Drivers API

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/api/drivers` | Get all drivers | - |
| GET | `/api/drivers/{id}` | Get driver by ID | - |
| POST | `/api/drivers` | Create new driver | Driver JSON |
| PUT | `/api/drivers/{id}` | Update driver | Driver JSON |
| DELETE | `/api/drivers/{id}` | Delete driver | - |
| GET | `/api/drivers/team/{team}` | Get drivers by team | - |
| GET | `/api/drivers/nationality/{nat}` | Get drivers by nationality | - |

**Sample Request - Create Driver**:
```json
POST /api/drivers
{
  "firstName": "Max",
  "lastName": "Verstappen",
  "nationality": "Dutch",
  "age": 27,
  "driverNumber": 1,
  "team": "Red Bull Racing",
  "worldChampionships": 3,
  "raceWins": 54,
  "podiums": 98
}
```

**Sample Response**:
```json
{
  "id": 1,
  "firstName": "Max",
  "lastName": "Verstappen",
  "nationality": "Dutch",
  "age": 27,
  "driverNumber": 1,
  "team": "Red Bull Racing",
  "worldChampionships": 3,
  "raceWins": 54,
  "podiums": 98
}
```

#### Engineers API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/engineers` | Get all engineers |
| GET | `/api/engineers/{id}` | Get engineer by ID |
| POST | `/api/engineers` | Create new engineer |
| PUT | `/api/engineers/{id}` | Update engineer |
| DELETE | `/api/engineers/{id}` | Delete engineer |
| GET | `/api/engineers/team/{team}` | Get engineers by team |
| GET | `/api/engineers/specialization/{spec}` | Get by specialization |

**Sample Request - Create Engineer**:
```json
POST /api/engineers
{
  "firstName": "Adrian",
  "lastName": "Newey",
  "nationality": "British",
  "age": 65,
  "specialization": "Aerodynamics",
  "team": "Red Bull Racing",
  "yearsExperience": 40
}
```

#### Races API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/races` | Get all races |
| GET | `/api/races/{id}` | Get race by ID |
| POST | `/api/races` | Create new race |
| PUT | `/api/races/{id}` | Update race |
| DELETE | `/api/races/{id}` | Delete race |
| GET | `/api/races/country/{country}` | Get races by country |
| GET | `/api/races/winner/{winner}` | Get races by winner |

**Sample Request - Create Race**:
```json
POST /api/races
{
  "name": "Monaco Grand Prix",
  "circuit": "Circuit de Monaco",
  "country": "Monaco",
  "date": "2024-05-26",
  "laps": 78,
  "circuitLength": 3.337,
  "winner": "Max Verstappen",
  "fastestLap": "Charles Leclerc",
  "notes": "Historic street circuit"
}
```

#### Teams API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/teams` | Get all teams |
| GET | `/api/teams/{id}` | Get team by ID |
| POST | `/api/teams` | Create new team |
| PUT | `/api/teams/{id}` | Update team |
| DELETE | `/api/teams/{id}` | Delete team |
| GET | `/api/teams/base/{base}` | Get teams by base location |
| GET | `/api/teams/powerunit/{unit}` | Get teams by power unit |

**Sample Request - Create Team**:
```json
POST /api/teams
{
  "name": "Red Bull Racing",
  "base": "Milton Keynes, UK",
  "teamChief": "Christian Horner",
  "technicalChief": "Pierre Waché",
  "chassis": "RB20",
  "powerUnit": "Honda RBPT",
  "constructorChampionships": 6,
  "raceWins": 120,
  "polePositions": 95
}
```

### HTTP Status Codes

| Code | Description |
|------|-------------|
| 200 | OK - Successful GET/PUT |
| 201 | Created - Successful POST |
| 204 | No Content - Successful DELETE |
| 400 | Bad Request - Validation error |
| 404 | Not Found - Resource doesn't exist |
| 500 | Internal Server Error |

### Error Response Format
```json
{
  "status": 404,
  "message": "Driver not found with id: 999",
  "timestamp": "2024-02-08T10:30:00"
}
```

---

##  Database Schema

```sql
-- Drivers Table
CREATE TABLE drivers (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    nationality VARCHAR(255) NOT NULL,
    age INTEGER NOT NULL,
    driver_number INTEGER UNIQUE NOT NULL,
    team VARCHAR(255) NOT NULL,
    world_championships INTEGER,
    race_wins INTEGER,
    podiums INTEGER
);

-- Engineers Table
CREATE TABLE engineers (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    nationality VARCHAR(255) NOT NULL,
    age INTEGER NOT NULL,
    specialization VARCHAR(255) NOT NULL,
    team VARCHAR(255) NOT NULL,
    years_experience INTEGER
);

-- Teams Table
CREATE TABLE teams (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) UNIQUE NOT NULL,
    base VARCHAR(255) NOT NULL,
    team_chief VARCHAR(255) NOT NULL,
    technical_chief VARCHAR(255),
    chassis VARCHAR(255),
    power_unit VARCHAR(255),
    constructor_championships INTEGER,
    race_wins INTEGER,
    pole_positions INTEGER
);

-- Races Table
CREATE TABLE races (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    circuit VARCHAR(255) NOT NULL,
    country VARCHAR(255) NOT NULL,
    date DATE NOT NULL,
    laps INTEGER,
    circuit_length DOUBLE,
    winner VARCHAR(255),
    fastest_lap VARCHAR(255),
    notes VARCHAR(1000)
);
```

---

##  System Architecture

```
┌─────────────────────────────────────────────────┐
│              REST API Layer                      │
│  ┌───────────────────────────────────────────┐  │
│  │  Controllers (REST Endpoints)              │  │
│  │  - DriverController                        │  │
│  │  - EngineerController                      │  │
│  │  - TeamController                          │  │
│  │  - RaceController                          │  │
│  └───────────────────────────────────────────┘  │
└─────────────────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────┐
│            Service Layer                         │
│  ┌───────────────────────────────────────────┐  │
│  │  Business Logic                            │  │
│  │  - DriverService                           │  │
│  │  - EngineerService                         │  │
│  │  - TeamService                             │  │
│  │  - RaceService                             │  │
│  │                                            │  │
│  │  Uses: LoggingService (Singleton)          │  │
│  └───────────────────────────────────────────┘  │
└─────────────────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────┐
│          Repository Layer                        │
│  ┌───────────────────────────────────────────┐  │
│  │  Data Access (Spring Data JPA)             │  │
│  │  - DriverRepository                        │  │
│  │  - EngineerRepository                      │  │
│  │  - TeamRepository                          │  │
│  │  - RaceRepository                          │  │
│  └───────────────────────────────────────────┘  │
└─────────────────────────────────────────────────┘
                     ↓
┌─────────────────────────────────────────────────┐
│              Database Layer                      │
│           H2 In-Memory Database                  │
└─────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────┐
│          Design Patterns Module                  │
│  - PersonFactory (Factory Pattern)               │
│  - RaceBuilder (Builder Pattern)                 │
│  - ApplicationConfig (Singleton)                 │
│  - DatabaseConfigManager (Singleton)             │
│  - LoggingService (Singleton)                    │
└─────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────┐
│        Exception Handling Module                 │
│  - GlobalExceptionHandler                        │
│  - ResourceNotFoundException                     │
│  - Custom error responses                        │
└─────────────────────────────────────────────────┘
```

---

## UML diagram
![diag](docs/uml.png)

---

##  How to Run

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- IDE (IntelliJ IDEA recommended)

### Option 1: IntelliJ IDEA
1. Open project in IntelliJ
2. Wait for Maven dependencies to download
3. Run `F1ManagementApplication.java`
4. Access: http://localhost:8080

### Option 2: Command Line
```bash
# Navigate to project directory
cd f1-management-api

# Run with Maven
mvn spring-boot:run
```

### Option 3: JAR File
```bash
# Build JAR
mvn clean package

# Run JAR
java -jar target/management-api-1.0.0.jar
```

### Access Points
- **API Base**: http://localhost:8080/api
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **H2 Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:f1db`
  - Username: `sa`
  - Password: 0000

---

##  Testing with Postman

### Import Collection
A Postman collection file is included: `F1-Management-API.postman_collection.json`

### Quick Test Sequence

1. **Create a Team**
```
POST http://localhost:8080/api/teams
Body: Team JSON
```

2. **Create a Driver**
```
POST http://localhost:8080/api/drivers
Body: Driver JSON with team matching step 1
```

3. **Get All Drivers**
```
GET http://localhost:8080/api/drivers
```

4. **Get Drivers by Team**
```
GET http://localhost:8080/api/drivers/team/Red Bull Racing
```

5. **Update Driver**
```
PUT http://localhost:8080/api/drivers/1
Body: Updated driver JSON
```

6. **Delete Driver**
```
DELETE http://localhost:8080/api/drivers/1
```

---

##  Screenshots

### Create

![c](docs/screenshots/screenshot1.png)

### Get the team

![r](docs/screenshots/screenshot2.png)

### Update the team

![u](docs/screenshots/screenshot3.png)

### Delete the team

![d](docs/screenshots/screenshot4.png)

### Exception example
![x](docs/screenshots/exceptiontest.png)

---

##  Project Structure

```
f1-management-api/
├── src/main/java/com/f1/management/
│   ├── F1ManagementApplication.java
│   ├── controller/
│   │   ├── DriverController.java
│   │   ├── EngineerController.java
│   │   ├── TeamController.java
│   │   └── RaceController.java
│   ├── service/
│   │   ├── DriverService.java
│   │   ├── EngineerService.java
│   │   ├── TeamService.java
│   │   └── RaceService.java
│   ├── repository/
│   │   ├── DriverRepository.java
│   │   ├── EngineerRepository.java
│   │   ├── TeamRepository.java
│   │   └── RaceRepository.java
│   ├── model/
│   │   ├── Person.java (abstract)
│   │   ├── Driver.java
│   │   ├── Engineer.java
│   │   ├── Team.java
│   │   └── Race.java
│   ├── patterns/
│   │   ├── PersonFactory.java
│   │   ├── RaceBuilder.java
│   │   ├── ApplicationConfig.java
│   │   ├── DatabaseConfigManager.java
│   │   └── LoggingService.java
│   ├── exception/
│   │   ├── ResourceNotFoundException.java
│   │   └── GlobalExceptionHandler.java
│   └── dto/
├── src/main/resources/
│   └── application.properties
├── docs/
│   └── screenshots/
├── pom.xml
└── README.md
```

---

## 🎓 Advanced OOP Features

### Inheritance
- **Abstract Class**: `Person` (base for Driver and Engineer)
- **Inheritance Hierarchy**: Person → Driver, Engineer
- **@MappedSuperclass**: JPA inheritance strategy

### Polymorphism
- PersonFactory returns `Person` type
- Can work with Driver/Engineer through Person reference
- Abstract method `getRole()` implemented by subclasses

### Encapsulation
- Private fields with getters/setters (via Lombok @Data)
- Service layer encapsulates business logic
- Repository pattern encapsulates data access

### Abstraction
- Abstract Person class defines contract
- Repository interfaces abstract data access
- Service layer abstracts business operations

---

##  Key Implementation Highlights

### 1. Factory Pattern Usage
```java
// In service or controller
Person driver = PersonFactory.createDriver(
    "Lewis", "Hamilton", "British", 39, 44, "Mercedes"
);
```

### 2. Builder Pattern Usage
```java
// In RaceService
Race race = new RaceBuilder()
    .withName("Monaco GP")
    .withCircuit("Circuit de Monaco")
    .withCountry("Monaco")
    .withDate(LocalDate.of(2024, 5, 26))
    .build();
```

### 3. Singleton Pattern Usage
```java
// Throughout services
LoggingService logger = LoggingService.getInstance();
logger.info("Operation completed successfully");

// In configuration
ApplicationConfig config = ApplicationConfig.getInstance();
String appName = config.getApplicationName();
```

### 4. Exception Handling
```java
// Automatic handling by GlobalExceptionHandler
@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ErrorResponse> handleResourceNotFound(
    ResourceNotFoundException ex) {
    // Returns structured JSON error response
}
```

---

##  Reflection

### What Was Learned

1. **Design Patterns Integration**
   - Practical application of Singleton, Factory, and Builder patterns
   - Understanding when and why to use each pattern
   - Benefits of pattern-based architecture

2. **Component Principles**
   - Organizing code by reusability (REP)
   - Grouping classes that change together (CCP)
   - Avoiding unnecessary dependencies (CRP)

3. **SOLID in Practice**
   - How SOLID principles improve maintainability
   - Separation of concerns across layers
   - Dependency injection benefits

4. **REST API Best Practices**
   - Proper HTTP method usage
   - RESTful URL design
   - Status code conventions
   - Error response standardization

### Challenges Faced

1. **Pattern Integration**
   - Deciding where to apply each pattern
   - Balancing pattern usage with simplicity
   - Solution: Used patterns only where they add clear value

2. **Database Design**
   - Modeling inheritance with JPA
   - Choosing between @MappedSuperclass and other strategies
   - Solution: Used @MappedSuperclass for Person hierarchy

3. **Exception Handling**
   - Creating consistent error responses
   - Global vs local exception handling
   - Solution: Implemented @RestControllerAdvice for global handling

### Future Enhancements

1. Add authentication and authorization (Spring Security)
2. Implement pagination and sorting for large datasets
3. Add race results with driver standings calculations
4. Create team-driver relationships with constraints
5. Add comprehensive unit and integration tests
6. Deploy to cloud platform (AWS/Azure/Heroku)
7. Add Docker containerization
8. Implement caching for frequently accessed data

---

##  Testing Results

All endpoints tested and verified:
- ✅ CREATE operations return 201 Created
- ✅ READ operations return 200 OK
- ✅ UPDATE operations return 200 OK
- ✅ DELETE operations return 204 No Content
- ✅ Not Found returns 404 with error message
- ✅ Validation errors return 400 with field details
- ✅ All design patterns functioning correctly
- ✅ Logging working across all operations
- ✅ Database persistence confirmed
