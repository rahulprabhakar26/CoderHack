# CoderHack Leaderboard API

A RESTful API built using Spring Boot and MongoDB to manage the leaderboard of a coding contest platform.

This application allows users to register for a coding contest, update scores, manage leaderboard rankings, and automatically assign badges based on performance.

---

# Features

✅ User Registration  
✅ Leaderboard Management  
✅ Score Updates  
✅ Automatic Badge Allocation  
✅ MongoDB Persistence  
✅ CRUD Operations  
✅ Validation & Exception Handling  
✅ Layered Architecture  
✅ JUnit Test Cases  
✅ RESTful API Design  
✅ Postman Collection Support  

---

# 🛠️ Tech Stack

| Technology | Version |
|------------|----------|
| Java | 17+ |
| Spring Boot | 3.x |
| MongoDB | Latest |
| Gradle | Latest |
| JUnit 5 | Latest |
| Lombok | Latest |
| Postman | API Testing |

---

# 📂 Project Structure

```bash
coderhack-leaderboard-api/
│
├── src/
│   ├── main/
│   │   ├── java/com/coderhack/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   ├── model/
│   │   │   ├── dto/
│   │   │   ├── exception/
│   │   │   └── config/
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/coderhack/
│
├── README.md
├── build.gradle
├── settings.gradle
└── postman_collection.json
```

---

# ⚙️ Functional Requirements

## 👤 User Fields

Each user contains:

| Field | Description |
|------|-------------|
| userId | Unique identifier |
| username | Name of the user |
| score | Contest score (0 - 100) |
| badges | Virtual awards |

---

# 🏅 Badge Rules

Badges are assigned automatically based on the user's score.

| Score Range | Badge |
|-------------|-------|
| 1 - 29 | Code Ninja |
| 30 - 59 | Code Champ |
| 60 - 100 | Code Master |

---

# 📌 Badge Validation Rules

✅ Maximum of 3 unique badges allowed

### Valid Examples

```json
["Code Ninja"]
```

```json
["Code Ninja", "Code Champ", "Code Master"]
```

### Invalid Example

```json
["Code Ninja", "Code Champ", "Code Master", "Code Ninja"]
```

---

# 📡 API Endpoints

## 1️⃣ Register User

### POST `/users`

Registers a new user.

### Request Body

```json
{
  "userId": "U101",
  "username": "Rahul"
}
```

### Response

```json
{
  "userId": "U101",
  "username": "Rahul",
  "score": 0,
  "badges": []
}
```

### Status Codes

| Code | Meaning |
|------|----------|
| 201 | Created |
| 400 | Invalid Input |
| 409 | User Already Exists |

---

## 2️⃣ Get All Users

### GET `/users`

Retrieves all users sorted by score in descending order.

### Response

```json
[
  {
    "userId": "U101",
    "username": "Rahul",
    "score": 80,
    "badges": ["Code Master"]
  }
]
```

### Sorting Complexity

```text
O(n log n)
```

---

## 3️⃣ Get User By ID

### GET `/users/{userId}`

Fetch details of a specific user.

### Example

```http
GET /users/U101
```

### Status Codes

| Code | Meaning |
|------|----------|
| 200 | Success |
| 404 | User Not Found |

---

4️⃣ Update User Score

### PUT `/users/{userId}`

Updates only the user's score.

### Request Body

```json
{
  "score": 75
}
```

### Response

```json
{
  "userId": "U101",
  "username": "Rahul",
  "score": 75,
  "badges": ["Code Master"]
}
```

### Validation Rules

- Score must be between 0 and 100
- Only score can be updated

---

 5️⃣ Delete User

### DELETE `/users/{userId}`

Deletes a registered user.

### Example

```http
DELETE /users/U101
```

### Status Codes

| Code | Meaning |
|------|----------|
| 200 | Deleted Successfully |
| 404 | User Not Found |

---

🧠 Business Logic

## Score Update Logic

Whenever the score is updated:

1. Existing badges are cleared
2. New badge is assigned automatically
3. Badge assignment depends on updated score

---

✅ Validations

The application validates:

- Empty username
- Duplicate user ID
- Invalid score range
- Invalid badge combinations
- Missing request body
- Non-existing users

---

❌ Exception Handling

Global exception handling is implemented using:

```java
@ControllerAdvice
```

### Common Errors

| Error | HTTP Status |
|------|--------------|
| User Not Found | 404 |
| Invalid Request | 400 |
| Duplicate User | 409 |
| Internal Error | 500 |

---

🗄️ MongoDB Configuration

## application.properties

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/coderhack
spring.data.mongodb.database=coderhack
server.port=8080
```

---

▶️ Running the Application

## Step 1: Clone Repository

```bash
git clone https://github.com/your-username/coderhack-leaderboard-api.git
```

---

## Step 2: Navigate to Project

```bash
cd coderhack-leaderboard-api
```

---

## Step 3: Start MongoDB

Ensure MongoDB is running locally.

```bash
mongod
```

---

## Step 4: Run Application

### Using Gradle Wrapper

```bash
./gradlew bootRun
```

### For Windows

```bash
gradlew.bat bootRun
```

### Or Run From IDE

- Open project in IntelliJ IDEA / VS Code
- Run `CoderhackApplication.java`

---

🧪 Running Test Cases

```bash
./gradlew test
```

### For Windows

```bash
gradlew.bat test
```

---

🧪 Sample JUnit Test Cases

✔ Register User Test  
✔ Get User Test  
✔ Update Score Test  
✔ Delete User Test  
✔ Validation Test  
✔ Exception Handling Test  

---

📬 Postman Collection

Import the Postman collection provided in the repository:

```bash
postman_collection.json
```

## Collection Includes

- User Registration
- Get Users
- Get User By ID
- Update Score
- Delete User

---

📊 Example Leaderboard Response

```json
[
  {
    "userId": "U102",
    "username": "Aman",
    "score": 92,
    "badges": ["Code Master"]
  },
  {
    "userId": "U101",
    "username": "Rahul",
    "score": 45,
    "badges": ["Code Champ"]
  }
]
```

---

🔥 API Design Principles Followed

- RESTful Architecture
- Layered Structure
- Separation of Concerns
- Clean Code Practices
- SOLID Principles
- Reusable Components

---

📦 Gradle Dependencies

```gradle
dependencies {

    implementation 'org.springframework.boot:spring-boot-starter-web'

    implementation 'org.springframework.boot:spring-boot-starter-data-mongodb'

    implementation 'org.springframework.boot:spring-boot-starter-validation'

    compileOnly 'org.projectlombok:lombok'

    annotationProcessor 'org.projectlombok:lombok'

    testImplementation 'org.springframework.boot:spring-boot-starter-test'
}
```

---

⚙️ Build Project

```bash
./gradlew build
```

### For Windows

```bash
gradlew.bat build
```

---

📈 Future Enhancements

- JWT Authentication
- Swagger/OpenAPI Documentation
- Redis Caching
- Docker Support
- Kubernetes Deployment
- CI/CD Pipeline
- Multiple Contests Support
- Pagination & Filtering

---

👨‍💻 Author
## Rahul Prabhakar
Java Backend Developer | Spring Boot Developer | AI Enthusiast

# 📄 License
This project is developed for educational and assessment purposes.


⭐ If you like this project
Give this repository a ⭐ on GitHub.

