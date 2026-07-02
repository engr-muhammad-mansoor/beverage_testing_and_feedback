# Beverage Tasting Application 🍺

A full-stack Spring Boot web application for managing and rating beverage tastings. This application allows users to create tasting sessions, add beverages, and rate them using a star-based rating system.

## 🌟 Features

- **Tasting Management**: Create and manage multiple tasting sessions (e.g., Austrian Beers, German Beers)
- **Beverage Rating**: Rate beverages in each tasting using a 5-star rating system
- **Beverage Management**: Add new beverages to existing tastings or delete beverages
- **Statistics**: View rating statistics and comparisons between different beverage types
- **User Authentication**: Secure login system using Spring Security
- **Responsive UI**: Modern, Bootstrap-based user interface with Thymeleaf templates

## 🛠️ Technology Stack

- **Backend Framework**: Spring Boot 3.1.0
- **Java Version**: 17
- **Database**: MySQL (configurable for H2 or SQL Server)
- **ORM**: Spring Data JPA / Hibernate
- **Security**: Spring Security
- **Template Engine**: Thymeleaf
- **Build Tool**: Maven
- **Additional Libraries**:
  - Lombok (for reducing boilerplate code)
  - Bootstrap 5.2.3 (UI framework)
  - Font Awesome 6.0+ (icons)

## 📋 Prerequisites

Before running this application, make sure you have the following installed:

- **JDK 17** or higher
- **Maven 3.6+**
- **MySQL 8.0+** (or H2/SQL Server if you prefer)
- An IDE like IntelliJ IDEA, Eclipse, or VS Code (optional)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/engr-muhammad-mansoor/beverage_testing_and_feedback.git
cd beverage_testing_and_feedback
```

### 2. Database Setup

#### Option A: MySQL (Recommended)

1. Create a MySQL database:
   ```sql
   CREATE DATABASE beveragerating;
   ```

2. Copy the example configuration file:
   ```bash
   cp application.properties.example src/main/resources/application.properties
   ```

3. Update `src/main/resources/application.properties` with your database credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/beveragerating
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

#### Option B: H2 Database (For Development/Testing)

1. Uncomment the H2 configuration in `application.properties`:
   ```properties
   spring.jpa.hibernate.ddl-auto=update
   spring.datasource.driverClassName=org.h2.Driver
   spring.datasource.username=sa
   spring.datasource.password=your_password
   spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
   spring.datasource.url=jdbc:h2:file:./data/beveragerating
   ```

2. Comment out the MySQL configuration.

#### Option C: SQL Server

Uncomment and configure the SQL Server settings in `application.properties` if needed.

### 3. Build the Application

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or run the main class `BeverageRatingApplication.java` from your IDE.

The application will be available at: **http://localhost:8080**

### 5. Login

- **Username**: `user`
- **Password**: `password`

> **⚠️ Security Note**: The default credentials are for development only. For production, update the `WebSecurityConfig.java` file to use proper user management (e.g., database-backed authentication).

## 📁 Project Structure

```
beveragetasting/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── at/itsec/fhstp/beveragetasting/
│   │   │       ├── BeverageRatingApplication.java    # Main application class
│   │   │       ├── DatabaseSetup.java                # Database initialization
│   │   │       ├── controller/                       # REST/Web controllers
│   │   │       │   ├── BeverageController.java
│   │   │       │   ├── RatingsController.java
│   │   │       │   └── RootController.java
│   │   │       ├── model/                            # JPA entities
│   │   │       │   ├── Beverage.java
│   │   │       │   ├── BeverageRating.java
│   │   │       │   └── Tasting.java
│   │   │       ├── repository/                       # Data access layer
│   │   │       │   ├── BeverageRepository.java
│   │   │       │   ├── BeverageRatingRepository.java
│   │   │       │   └── TastingsRepository.java
│   │   │       ├── DTOs/                             # Data Transfer Objects
│   │   │       │   └── BeverageDTO.java
│   │   │       ├── viewModel/                        # View models
│   │   │       │   └── BeverageRatingView.java
│   │   │       └── security/                         # Security configuration
│   │   │           ├── WebSecurityConfig.java
│   │   │           └── MvcConfig.java
│   │   └── resources/
│   │       ├── application.properties                # Application configuration (not in repo)
│   │       ├── application.properties.example        # Example configuration
│   │       ├── static/                               # Static resources
│   │       │   ├── images/
│   │       │   └── style.css
│   │       └── templates/                            # Thymeleaf templates
│   │           ├── index.html
│   │           ├── login.html
│   │           ├── beverages.html
│   │           ├── beverageRating.html
│   │           └── ...
│   └── test/                                         # Test files (if any)
├── pom.xml                                           # Maven configuration
├── .gitignore
├── application.properties.example                    # Example configuration file
└── README.md                                         # This file
```

## 🔑 Key Components

### Models

- **Beverage**: Represents a beverage (beer, wine, etc.)
- **Tasting**: Represents a tasting session containing multiple beverages
- **BeverageRating**: Links a beverage to a tasting with a star rating (1-5 stars)

### Controllers

- **RootController**: Handles the home page and displays all tastings
- **BeverageController**: Manages beverage CRUD operations
- **RatingsController**: Handles beverage rating submissions

### Database Initialization

The `DatabaseSetup` class automatically initializes the database with sample data on application startup:
- Austrian Beer Tasting with 7 beers
- German Beer Tasting with 7 beers

## 🔐 Security Configuration

The application uses Spring Security with form-based authentication. To customize:

1. Update `WebSecurityConfig.java` for user management
2. Consider using a database-backed user store for production
3. Enable password encryption for stored credentials

## 📝 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Home page with all tastings |
| GET | `/login` | Login page |
| GET | `/beverages/` | View all beverages |
| GET | `/rating/new/{id}` | Rate beverages for a tasting |
| POST | `/beverages/new` | Add a new beverage |
| POST | `/beverages/delete` | Delete a beverage |
| POST | `/rating/save` | Save beverage ratings |
| POST | `/logout` | Logout |

## 🗄️ Database Schema

The application uses JPA/Hibernate with the following entities:

- **BEVERAGE**: Stores beverage information
- **TASTING**: Stores tasting session information
- **BEVERAGE_RATING**: Stores ratings linking beverages to tastings
- **JT_TASTING_BEVERAGE**: Join table for many-to-many relationship between Tasting and Beverage

## 🧪 Development

### Running Tests

```bash
mvn test
```

### Building for Production

```bash
mvn clean package
```

The JAR file will be created in the `target/` directory.

### Running the JAR

```bash
java -jar target/beveragetasting-0.0.1-SNAPSHOT.jar
```

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is open source and available under the MIT License.

## 👤 Author

Created as part of a portfolio project demonstrating Spring Boot development skills.

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- Bootstrap team for the UI framework
- All contributors and open-source libraries used in this project

---

**Note**: Remember to update `application.properties` with your own database credentials before running the application. Never commit sensitive information to version control.

