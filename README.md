# 🏥 Bajaj Finserv Health - Java Qualifier Submission

[![Java](https://img.shields.io/badge/Java-17-orange)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.8.7-blue)](https://maven.apache.org/)
[![Status](https://img.shields.io/badge/Status-Completed-success)]()

**Candidate:** Sathvik N  
**Registration:** U25UV22T040059  
**Email:** sathvik.n@campusuvce.in  
**Question:** Question 1 (Odd Registration Number)

---

## 📋 Table of Contents

- [Overview](#overview)
- [Quick Start](#quick-start)
- [SQL Solution](#sql-solution)
- [Technical Details](#technical-details)
- [Project Structure](#project-structure)
- [Testing](#testing)
- [Submission](#submission)

---

## 🎯 Overview

This Spring Boot application automates the complete webhook flow for the Bajaj Finserv Health Java qualifier assessment:

1. **Generates webhook** via POST API with candidate details
2. **Receives JWT token** and webhook URL
3. **Solves SQL problem** (Question 1 - highest salary not on 1st of month)
4. **Submits solution** to webhook with JWT authentication
5. **Receives confirmation** and exits

### Key Features
- ✅ Fully automated execution on startup
- ✅ No manual triggers required
- ✅ JWT-based authentication
- ✅ Comprehensive logging
- ✅ Clean, production-ready code

---

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Build & Run

```bash
# Clone or download this repository
cd /app

# Build the project
mvn clean package

# Run the application
java -jar target/webhook-qualifier.jar
```

### Expected Output

```
========================================
Bajaj Finserv Health Webhook Qualifier
========================================

Step 1: Generating Webhook...
Status Code: 200 OK
✅ Webhook URL received
✅ Access Token received

Step 2: Submitting SQL Solution...
✅ Solution submitted successfully

Submission Result:
Status: 200 OK
Response: {"success":true,"message":"Webhook processed successfully"}

Process Completed Successfully!
```

---

## 💡 SQL Solution

### Problem Statement (Question 1)

Find the **highest salary** credited to an employee, **excluding transactions made on the 1st day of any month**. Extract:
- SALARY (highest amount)
- NAME (first name + last name)
- AGE (calculated from date of birth)
- DEPARTMENT_NAME

### Solution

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

### Explanation

1. **Joins**: Combines PAYMENTS, EMPLOYEE, and DEPARTMENT tables
2. **Filter**: `WHERE DAY(p.PAYMENT_TIME) != 1` excludes 1st day transactions
3. **Sort**: `ORDER BY p.AMOUNT DESC` finds highest salary
4. **Limit**: `LIMIT 1` returns only the top result
5. **Age Calculation**: `TIMESTAMPDIFF(YEAR, e.DOB, CURDATE())`
6. **Name Concatenation**: `CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME)`

---

## 🛠️ Technical Details

### Tech Stack

- **Framework:** Spring Boot 3.2.0
- **Java Version:** 17
- **Build Tool:** Maven
- **HTTP Client:** RestTemplate
- **Authentication:** JWT Token
- **Packaging:** Executable JAR

### Architecture

```
┌─────────────────────┐
│   Application       │
│   Startup           │  
└──────────┬──────────┘
           │
           ▼
┌──────────────────────────────────┐
│ POST: Generate Webhook           │
│ → Send candidate details         │
└──────────┬───────────────────────┘
           │
           ▼
┌──────────────────────────────────┐
│ Receive: Webhook URL + JWT Token │
└──────────┬───────────────────────┘
           │
           ▼
┌──────────────────────────────────┐
│ POST: Submit SQL Solution        │
│ → Use JWT in Authorization       │
└──────────┬───────────────────────┘
           │
           ▼
┌──────────────────────────────────┐
│ Success Response                 │
│ → Application Exits              │
└──────────────────────────────────┘
```

### Configuration

**application.properties**
```properties
spring.application.name=webhook-qualifier
spring.main.web-application-type=none
logging.level.root=INFO
```

---

## 📁 Project Structure

```
/app/
├── pom.xml                          # Maven configuration
├── src/
│   └── main/
│       ├── java/com/bajajfinservhealth/
│       │   └── WebhookQualifierApplication.java
│       └── resources/
│           └── application.properties
├── target/
│   └── webhook-qualifier.jar        # Executable JAR (21MB)
├── README.md                        # This file
├── README_SUBMISSION.md             # Detailed documentation
├── HOW_TO_SUBMIT.md                 # Submission guide
├── TEST_RESULTS.md                  # Test execution results
└── .gitignore
```

---

## 🧪 Testing

### Run Tests

```bash
# Build from scratch
mvn clean package

# Execute JAR
java -jar target/webhook-qualifier.jar
```

### Verify Results

✅ **Webhook Generation:** Status 200 OK  
✅ **Webhook URL:** Received and logged  
✅ **JWT Token:** Received and used  
✅ **SQL Submission:** Status 200 OK  
✅ **Success Message:** "Webhook processed successfully"

### Test Results

See [TEST_RESULTS.md](TEST_RESULTS.md) for detailed test execution logs.

---

## 📤 Submission

### What to Submit

1. **Public GitHub Repository** with:
   - Complete source code
   - pom.xml
   - README
   - JAR file

2. **JAR Download Link** (raw GitHub URL or release)

### Submission Form

**URL:** https://forms.office.com/r/0QQ7C7x1eC

**Required Information:**
- GitHub repository URL (`.git` link)
- JAR file download link (direct/raw URL)
- Name: Sathvik N
- Registration: U25UV22T040059
- Email: sathvik.n@campusuvce.in

### Submission Checklist

- [ ] Repository is PUBLIC
- [ ] All source files committed
- [ ] JAR file is accessible
- [ ] JAR executes successfully
- [ ] README is comprehensive
- [ ] Personal details are correct
- [ ] Form submitted

See [HOW_TO_SUBMIT.md](HOW_TO_SUBMIT.md) for detailed submission guide.

---

## 📚 Documentation

- **[README_SUBMISSION.md](README_SUBMISSION.md)** - Comprehensive project documentation
- **[HOW_TO_SUBMIT.md](HOW_TO_SUBMIT.md)** - Step-by-step submission guide
- **[TEST_RESULTS.md](TEST_RESULTS.md)** - Test execution logs and validation
- **[SUBMISSION_README.md](SUBMISSION_README.md)** - Alternative detailed docs

---

## 🔑 API Endpoints

### 1. Generate Webhook
```
POST https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA

Request:
{
  "name": "Sathvik N",
  "regNo": "U25UV22T040059",
  "email": "sathvik.n@campusuvce.in"
}

Response:
{
  "webhook": "https://...",
  "accessToken": "eyJ..."
}
```

### 2. Submit Solution
```
POST <webhook_url>
Authorization: <accessToken>

Request:
{
  "finalQuery": "SELECT ..."
}

Response:
{
  "success": true,
  "message": "Webhook processed successfully"
}
```

---

## 💻 Development

### Dependencies

```xml
<dependencies>
    <!-- Spring Boot Starter -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter</artifactId>
    </dependency>
    
    <!-- Spring Boot Web (RestTemplate) -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    
    <!-- JSON Processing -->
    <dependency>
        <groupId>com.fasterxml.jackson.core</groupId>
        <artifactId>jackson-databind</artifactId>
    </dependency>
</dependencies>
```

### Build Configuration

```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-maven-plugin</artifactId>
        </plugin>
    </plugins>
    <finalName>webhook-qualifier</finalName>
</build>
```

---

## 📊 Database Schema Reference

### Tables Used

**DEPARTMENT**
- DEPARTMENT_ID (PK)
- DEPARTMENT_NAME

**EMPLOYEE**
- EMP_ID (PK)
- FIRST_NAME
- LAST_NAME
- DOB
- GENDER
- DEPARTMENT (FK)

**PAYMENTS**
- PAYMENT_ID (PK)
- EMP_ID (FK)
- AMOUNT
- PAYMENT_TIME

---

## ✨ Highlights

- **Zero Manual Intervention:** Fully automated execution
- **Clean Code:** Well-structured and documented
- **Comprehensive Logging:** Detailed output for debugging
- **Production Ready:** Follows Spring Boot best practices
- **Lightweight:** No web server overhead
- **Fast Execution:** Completes in ~2 seconds

---

## 🤝 Support

For questions or issues:

📧 **Email:** sathvik.n@campusuvce.in  
🎓 **Registration:** U25UV22T040059  
🏢 **Institution:** UVCE

---

## 📜 License

This project is created for educational purposes as part of the Bajaj Finserv Health Java Qualifier assessment.

---

**Last Updated:** November 2025  
**Status:** ✅ Completed and Tested  
**Ready for Submission:** Yes

---

<div align="center">
  <strong>Built with ❤️ by Sathvik N</strong>
</div>