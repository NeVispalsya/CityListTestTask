# CityList - Web Application (Test Task)

A monolithic Spring Boot web application designed to manage a collection of cities, including their names and photographic URLs. The application features a fully responsive UI built with Thymeleaf, service-layer architecture, and automated MySQL database initialization.

---
## 📷 Interface Preview

![Main Page](images/main_page.png)

---

## 🚀 Features

*   **View All Cities**: Displays all cities in a clean, modern grid gallery with image previews.
*   **Search**: Find a specific city by its exact name.
*   **Create**: Add new cities with their names and custom photo URLs.
*   **Update**: Modify existing city details (names and image URLs).
*   **Delete**: Remove cities from the database with an explicit confirmation prompt.
*   **Auto-Seed**: Automatically populates the database with 6 default major cities (Odesa, Tokyo, Paris, Kyiv, Astana, New York) on application startup if the schema is empty.

---

## 🛠️ Tech Stack & Dependencies

*   **Java**: 21
*   **Framework**: Spring Boot 4.0.6
*   **Template Engine**: Thymeleaf (integrated with Web MVC)
*   **Data Access**: Spring Data JPA (Hibernate)
*   **Database**: MySQL 8+
*   **Boilerplate Reduction**: Lombok

---

## 📋 Prerequisites

Before running the application, ensure you have the following installed:
1. **Java Development Kit (JDK) 21**
2. **Apache Maven** (or use the included wrapper `./mvnw`)
3. **MySQL Server** running locally on port `3306`

---

## ⚙️ Database Configuration

The application is pre-configured to connect to your local MySQL instance.

1. Open your MySQL client (Terminal, Workbench, TablePlus, etc.).
2. Execute the following command to create the required database schema:
   ```sql
   CREATE DATABASE IF NOT EXISTS citylist CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

*Note: According to `application.properties`, the application uses `ddl-auto=create-drop`, meaning Hibernate will automatically generate tables on startup and drop them when the application safely shuts down.*

---

## 🏃 How to Run

### Option 1: Via IDE (IntelliJ IDEA / Eclipse / VS Code)
1. Import the project as a **Maven project**.
2. Wait for dependencies to download.
3. Locate `CityListApplication.java` in `src/main/java/com/testTask/CityList/`.
4. Run the `main` method.

### Option 2: Via Terminal (Maven)
Navigate to the root directory of the project and execute:
```bash
# Windows
mvnw.cmd spring-boot:run

# Linux / macOS
chmod +x mvnw
./mvnw spring-boot:run
```

---

## 🌐 Application URL

Once the application starts successfully, open your web browser and navigate to:

👉 **[http://localhost:8080/city/all](http://localhost:8080/city/all)**

---

## 📂 Project Architecture

The application strictly follows standard Spring Boot clean-layered architecture practices:
*   `model/City.java` - JPA Entity representing the MySQL database table mapping.
*   `repository/CityRepository.java` - Data Access Object utilizing Spring Data JPA for safe SQL queries.
*   `service/CityService.java` - Business logic layer encapsulating database updates, transaction checks, and deletions.
*   `controller/CityController.java` - Web controller routing HTTP requests and injecting data into Thymeleaf contexts.
*   `templates/` - UI view templates (`all.html`, `findCity.html`).


