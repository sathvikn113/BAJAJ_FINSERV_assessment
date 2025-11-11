# Bajaj Finserv Health - Java Qualifier Submission

## 📋 Candidate Information
- **Name:** Sathvik N
- **Registration Number:** U25UV22T040059  
- **Email:** sathvik.n@campusuvce.in
- **Question Assigned:** Question 1 (Odd Registration Number)

---

## 🎯 Project Overview

This Spring Boot application demonstrates:
1. **Automated Webhook Generation** via POST API
2. **SQL Problem Solving** (Question 1 - Finding highest salary not paid on 1st of month)
3. **JWT-based Authentication** for webhook submission
4. **RESTful API Integration** using RestTemplate

---

## 🔍 SQL Problem Solution

### Problem Statement (Question 1)
Find the highest salary that was credited to an employee, but **only for transactions that were NOT made on the 1st day of any month**. Extract:
- SALARY (highest amount)
- NAME (combined first + last name)
- AGE (calculated from DOB)
- DEPARTMENT_NAME

### Final SQL Query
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

### Solution Explanation
1. **Joins three tables:** PAYMENTS, EMPLOYEE, DEPARTMENT
2. **Filters transactions:** Excludes 1st day of month using `WHERE DAY(p.PAYMENT_TIME) != 1`
3. **Finds highest salary:** Orders by AMOUNT descending and takes top result
4. **Calculates age:** Uses `TIMESTAMPDIFF(YEAR, e.DOB, CURDATE())`
5. **Combines name:** Uses `CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME)`

---

## 🛠️ Technical Stack

- **Framework:** Spring Boot 3.2.0
- **Java Version:** 17
- **Build Tool:** Maven 3.8.7
- **HTTP Client:** RestTemplate
- **Authentication:** JWT Token

---

## 📁 Project Structure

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
├── target/
│   └── webhook-qualifier.jar                        # Executable JAR (21MB)
├── README_SUBMISSION.md                             # This file
└── SUBMISSION_README.md                             # Detailed documentation
```

---

## 🚀 How to Build and Run

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Build from Source
```bash
cd /app
mvn clean package
```

### Run the Application
```bash
java -jar target/webhook-qualifier.jar
```

### Expected Output
```
========================================
Bajaj Finserv Health Webhook Qualifier
========================================

Step 1: Generating Webhook...
Status Code: 200 OK
Webhook URL: https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA
Access Token: eyJ...

Step 2: Submitting SQL Solution...
Final SQL Query: SELECT p.AMOUNT as SALARY...

========================================
Submission Result
========================================
Status Code: 200 OK
Response: {"success":true,"message":"Webhook processed successfully"}

Process Completed Successfully!
```

---

## 🔑 Key Features Implemented

### 1. **Automatic Execution on Startup**
- Uses `CommandLineRunner` interface
- No manual trigger required
- Application exits after completion

### 2. **Webhook Generation**
- POST request to: `https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA`
- Payload: `{ "name", "regNo", "email" }`
- Receives: webhook URL and JWT access token

### 3. **JWT Authentication**
- Token received from webhook generation
- Added to `Authorization` header
- Used for secure submission

### 4. **SQL Solution Submission**
- POST to webhook URL
- Payload: `{ "finalQuery": "<SQL_QUERY>" }`
- Comprehensive logging of request/response

### 5. **No Web Server**
- Configured with `spring.main.web-application-type=none`
- Lightweight, fast execution
- Exits automatically after completion

---

## 📊 API Flow

```
┌─────────────────┐
│  Application    │
│   Startup       │
└────────┬────────┘
         │
         ▼
┌─────────────────────────────────────────┐
│ POST /hiring/generateWebhook/JAVA       │
│ Body: {name, regNo, email}              │
└────────┬────────────────────────────────┘
         │
         ▼
┌─────────────────────────────────────────┐
│ Response: {webhook, accessToken}        │
└────────┬────────────────────────────────┘
         │
         ▼
┌─────────────────────────────────────────┐
│ POST /hiring/testWebhook/JAVA           │
│ Header: Authorization: <accessToken>    │
│ Body: {finalQuery: "SQL_QUERY"}         │
└────────┬────────────────────────────────┘
         │
         ▼
┌─────────────────────────────────────────┐
│ Response: {success, message}            │
│ Application Exits                       │
└─────────────────────────────────────────┘
```

---

## ✅ Testing Results

### Test Execution Log
```
Webhook Generation: ✅ SUCCESS (200 OK)
Webhook URL Received: ✅ VALID
Access Token Received: ✅ VALID JWT
SQL Solution Submitted: ✅ SUCCESS (200 OK)
Response: {"success":true,"message":"Webhook processed successfully"}
```

---

## 📦 Deliverables

1. **Source Code:** Complete Spring Boot application
2. **JAR File:** `target/webhook-qualifier.jar` (21MB)
3. **Documentation:** README with setup instructions
4. **Build Configuration:** pom.xml with all dependencies

---

## 🔗 Submission Links

**GitHub Repository:**  
[To be added when pushing to GitHub]

**JAR Download Link (RAW):**  
[GitHub raw URL to webhook-qualifier.jar]

**Submission Form:**  
https://forms.office.com/r/0QQ7C7x1eC

---

## 💡 Implementation Highlights

- **Clean Code:** Well-structured with clear separation of concerns
- **Comprehensive Logging:** Detailed output for debugging and verification
- **Error Handling:** Try-catch blocks with proper error messages
- **Production Ready:** Follows Spring Boot best practices
- **No Manual Intervention:** Fully automated flow

---

## 🎓 Database Schema Used

### DEPARTMENT Table
| Column | Type | Description |
|--------|------|-------------|
| DEPARTMENT_ID | INTEGER | Primary Key |
| DEPARTMENT_NAME | VARCHAR | Department name |

### EMPLOYEE Table
| Column | Type | Description |
|--------|------|-------------|
| EMP_ID | INTEGER | Primary Key |
| FIRST_NAME | VARCHAR | Employee first name |
| LAST_NAME | VARCHAR | Employee last name |
| DOB | DATE | Date of birth |
| GENDER | VARCHAR | Gender |
| DEPARTMENT | INTEGER | FK to DEPARTMENT_ID |

### PAYMENTS Table
| Column | Type | Description |
|--------|------|-------------|
| PAYMENT_ID | INTEGER | Primary Key |
| EMP_ID | INTEGER | FK to EMPLOYEE.EMP_ID |
| AMOUNT | DECIMAL | Salary amount |
| PAYMENT_TIME | DATETIME | Transaction timestamp |

---

## 📝 Notes

- The application **does not require a database** - it only submits the SQL query as a string
- JWT token has 15-minute expiration (handled within single execution)
- Application uses standard Maven dependencies (no external libraries needed)
- Works on any system with Java 17+ and Maven

---

**Developed by:** Sathvik N  
**Institution:** UVCE  
**Date:** November 2025  
**Purpose:** Bajaj Finserv Health Java Qualifier Assessment  

---

## 🤝 Support

For any queries regarding this submission:  
📧 Email: sathvik.n@campusuvce.in  
🎓 Registration: U25UV22T040059