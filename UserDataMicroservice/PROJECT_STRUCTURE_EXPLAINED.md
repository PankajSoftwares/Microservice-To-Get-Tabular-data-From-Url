# Project Structure Explained

## Folder Structure

```
UserDataMicroservice/
├── pom.xml                           # Maven configuration file with dependencies
├── README.md                         # Project documentation
├── PROJECT_STRUCTURE_EXPLAINED.md    # This file
└── src/
    └── main/
        ├── java/
        │   └── com/example/userdatamicroservice/
        │       ├── UserDataMicroserviceApplication.java  # Main Spring Boot application class
        │       ├── controller/
        │       │   └── UserController.java                # REST endpoints
        │       ├── service/
        │       │   └── UserService.java                   # Business logic
        │       └── model/
        │           ├── User.java                          # User data model
        │           └── Address.java                       # Address data model
        └── resources/
            ├── application.properties    # Application configuration
            ├── static/                   # Static resources (CSS, JS, images)
            └── templates/
                └── users.html            # Thymeleaf HTML template
```

## How Components Interact Internally

### Controller → Service → Model → View Flow

1. **Controller (UserController.java)**: Receives HTTP requests and delegates to the service layer.
2. **Service (UserService.java)**: Contains business logic, makes external API calls using RestTemplate.
3. **Model (User.java, Address.java)**: Data structures that map the JSON response from the external API.
4. **View (users.html)**: Thymeleaf template that renders the data into HTML.

### Detailed Interaction Flow

1. A user accesses `/users` endpoint.
2. `UserController.getUsersView()` is called.
3. Controller calls `UserService.getAllUsers()`.
4. Service uses `RestTemplate` to fetch data from `https://jsonplaceholder.typicode.com/users`.
5. JSON response is automatically mapped to `User[]` array (thanks to Jackson).
6. Service returns `List<User>` to the controller.
7. Controller adds the list to the Model and returns the view name "users".
8. Thymeleaf processes `users.html`, iterating over `${users}` to display the table.

## Purpose of Each Java Class

- **UserDataMicroserviceApplication.java**: Entry point of the Spring Boot application. Enables auto-configuration and component scanning.

- **UserController.java**: Handles HTTP requests. Exposes two endpoints:
  - `/api/users`: Returns JSON data.
  - `/users`: Returns HTML view.

- **UserService.java**: Encapsulates business logic. Responsible for fetching data from external API using RestTemplate.

- **User.java**: Represents a user entity with fields matching the external API response.

- **Address.java**: Represents an address, nested within the User model.

## External API Interaction

The microservice calls the external API as follows:

1. **URL**: `https://jsonplaceholder.typicode.com/users`
2. **Method**: GET
3. **Client**: RestTemplate (Spring's synchronous HTTP client)
4. **Response Mapping**: JSON response is deserialized into `User[]` using Jackson (included in spring-boot-starter-web)
5. **Data Conversion**: The raw JSON is converted into strongly-typed Java objects (User and Address)

## Thymeleaf Usage

Thymeleaf is a server-side Java template engine that allows binding model data to HTML templates.

### Key Features Used:

- **Namespace**: `xmlns:th="http://www.thymeleaf.org"` in the HTML tag.
- **Iteration**: `th:each="user : ${users}"` to loop over the user list.
- **Data Binding**: `th:text="${user.name}"` to display user properties.
- **Expression Language**: `${...}` for accessing model attributes.

### Example Binding:
```html
<tr th:each="user : ${users}">
    <td th:text="${user.id}"></td>
    <td th:text="${user.name}"></td>
    <!-- ... -->
    <td th:text="${user.address.city}"></td>
</tr>
```

This iterates over each user in the `users` list and displays their properties in table cells.

## Architecture Diagram (Pseudocode Flow)

```
[Client Browser]
    ↓
[UserController.getUsersView()]
    ↓
[UserService.getAllUsers()]
    ↓
[RestTemplate.getForObject("https://jsonplaceholder.typicode.com/users", User[].class)]
    ↓
[External API returns JSON]
    ↓
[Jackson deserializes JSON to User[]]
    ↓
[Service returns List<User>]
    ↓
[Controller adds to Model]
    ↓
[Thymeleaf processes users.html]
    ↓
[Rendered HTML sent to Client]
