# Bajaj Finserv Health - Java Qualifier Submission

## Candidate Details
- **Name:** Sathvik N
- **Registration Number:** U25UV22T040059
- **Email:** sathvik.n@campusuvce.in
- **Question:** Question 1 (Odd Registration Number)

## Project Overview
This Spring Boot application automates the webhook submission process for the Bajaj Finserv Health Java qualifier assessment.

## What This Application Does

1. **On Startup**: Sends a POST request to generate a webhook
2. **Receives**: Webhook URL and JWT access token
3. **Solves**: SQL Problem (Question 1 - Finding highest salary not paid on 1st day of month)
4. **Submits**: The SQL solution to the webhook URL using JWT authentication

## SQL Solution (Question 1)

**Problem:** Find the highest salary that was credited to an employee, but only for transactions that were NOT made on the 1st day of any month. Extract: SALARY, NAME (first + last), AGE, and DEPARTMENT_NAME.

**Final SQL Query:**
```sql
SELECT p.AMOUNT as SALARY, 
       CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) as NAME, 
       TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) as AGE, 
       d.DEPARTMENT_NAME 
FROM PAYMENTS p 
JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID 
JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID 
WHERE DAY(p.PAYMENT_TIME) != 1 
ORDER BY p.AMOUNT DESC 
LIMIT 1
```

**Explanation:**
- Joins PAYMENTS, EMPLOYEE, and DEPARTMENT tables
- Filters out transactions made on the 1st day using `WHERE DAY(p.PAYMENT_TIME) != 1`
- Sorts by salary in descending order and takes the highest
- Calculates age using `TIMESTAMPDIFF(YEAR, e.DOB, CURDATE())`
- Combines first and last name using `CONCAT()`

## Technical Implementation

### Technology Stack
- **Spring Boot 3.2.0**
- **Java 17**
- **RestTemplate** for HTTP requests
- **Maven** for dependency management

### Key Features
- No web server (runs as standalone application)
- CommandLineRunner for startup execution
- Proper JWT token handling in Authorization header
- Comprehensive logging and error handling
- Automatic application exit after execution

## How to Build and Run

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Build JAR
```bash
cd /app
mvn clean package
```

### Run Application
```bash
java -jar target/webhook-qualifier.jar
```

### Expected Output
The application will:
1. Generate webhook and display response
2. Print the SQL solution
3. Submit to webhook and show result
4. Exit automatically

## Project Structure
```
/app/
├── pom.xml                                          # Maven configuration
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── bajajfinservhealth/
│       │           └── WebhookQualifierApplication.java  # Main application
│       └── resources/
│           └── application.properties               # Application config
└── target/
    └── webhook-qualifier.jar                        # Built JAR file
```

## API Endpoints Used

### 1. Generate Webhook
- **URL:** `https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA`
- **Method:** POST
- **Body:**
```json
{
  "name": "Sathvik N",
  "regNo": "U25UV22T040059",
  "email": "sathvik.n@campusuvce.in"
}
```

### 2. Submit Solution
- **URL:** Received from webhook generation response
- **Method:** POST
- **Headers:** 
  - Authorization: `<accessToken>`
  - Content-Type: `application/json`
- **Body:**
```json
{
  "finalQuery": "<SQL_QUERY_HERE>"
}
```

## Submission Checklist
- ✅ Spring Boot application with RestTemplate
- ✅ No controller endpoints (CommandLineRunner used)
- ✅ JWT token in Authorization header
- ✅ Automatic execution on startup
- ✅ SQL solution for Question 1 (Odd registration number)
- ✅ Complete source code
- ✅ Built JAR file
- ✅ README documentation

## GitHub Repository
To be submitted at: https://forms.office.com/r/0QQ7C7x1eC

---
**Developed by:** Sathvik N  
**Date:** 2025  
**Purpose:** Bajaj Finserv Health Java Qualifier Assessment
