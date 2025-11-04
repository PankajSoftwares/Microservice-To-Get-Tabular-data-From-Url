# UserDataMicroservice

## Project Overview and Purpose

This is a Spring Boot microservice named **UserDataMicroservice** that fetches user data from an external API (https://jsonplaceholder.typicode.com/users) and displays it in both JSON format and a Bootstrap-styled HTML table using Thymeleaf.

## Setup and Run Instructions

1. **Clone the repository** (if applicable) or ensure the project is in your local directory.

2. **Navigate to the project directory:**
   ```
   cd UserDataMicroservice
   ```

3. **Run the application using Maven:**
   ```
   mvn spring-boot:run
   ```

4. **Access the endpoints:**
   - JSON API: `http://localhost:8080/api/users`
   - HTML View: `http://localhost:8080/users`

## Tools and Dependencies Used

- **Java Version:** 21
- **Build Tool:** Maven
- **Framework:** Spring Boot
- **Dependencies:**
  - spring-boot-starter-web
  - spring-boot-devtools
  - spring-boot-starter-thymeleaf
  - lombok
- **HTTP Client:** RestTemplate (for API calls)
- **Frontend:** Thymeleaf for server-side rendering, Bootstrap for styling

## Example Output

### JSON API Response (Sample)
```json
[
  {
    "id": 1,
    "name": "Leanne Graham",
    "username": "Bret",
    "email": "Sincere@april.biz",
    "phone": "1-770-736-8031 x56442",
    "website": "hildegard.org",
    "address": {
      "street": "Kulas Light",
      "suite": "Apt. 556",
      "city": "Gwenborough",
      "zipcode": "92998-3874"
    }
  },
  // ... more users
]
```

### HTML Table View
The `/users` endpoint displays a responsive Bootstrap table with columns: ID, Name, Username, Email, Phone, Website, City.

#### Screenshots
- ![JSON API Response](docs/screenshots/json-api-response.png)
- ![HTML Table View](docs/screenshots/html-table-view.png)
