# 🏗️ Project Architecture

## Professional Multi-Layer Architecture

This project follows **industry-standard Spring Boot architecture** with proper separation of concerns.

---

## 📁 Package Structure

```
com.bajajfinservhealth/
├── WebhookQualifierApplication.java    # Main entry point
├── config/                              # Configuration layer
│   └── AppConfig.java                   # Bean configurations
├── constants/                           # Constants layer
│   ├── ApiConstants.java                # API URLs and candidate info
│   └── SqlQueries.java                  # SQL query constants
├── model/                               # Data model layer (DTOs)
│   ├── WebhookRequest.java             # Webhook generation request
│   ├── WebhookResponse.java            # Webhook generation response
│   └── SolutionRequest.java            # Solution submission request
├── service/                             # Business logic layer
│   └── WebhookService.java             # Core webhook workflow
└── util/                                # Utility layer
    └── LoggerUtil.java                  # Logging utilities
```

---

## 🎯 Design Principles Applied

### 1. **Separation of Concerns (SoC)**
Each layer has a specific responsibility:
- **Main**: Application bootstrap
- **Config**: Dependency injection and bean management
- **Constants**: Centralized configuration values
- **Model**: Data transfer objects
- **Service**: Business logic
- **Util**: Helper functions

### 2. **Single Responsibility Principle (SRP)**
Each class has one reason to change:
- `WebhookService` → Handles webhook workflow only
- `LoggerUtil` → Handles logging only
- `ApiConstants` → Stores API-related constants only
- Models → Data structure only

### 3. **Dependency Injection**
- Uses Spring's `@Autowired` (constructor injection)
- Loose coupling between components
- Easy to test and mock

### 4. **DRY (Don't Repeat Yourself)**
- Centralized constants (no magic strings)
- Reusable utility methods
- Single source of truth

### 5. **Clean Code**
- Meaningful names
- Small, focused methods
- Proper encapsulation
- JavaDoc comments

---

## 🔄 Application Flow

```
┌──────────────────────────────────────────────────────────────┐
│                    Main Application                          │
│          WebhookQualifierApplication.java                    │
└────────────────────┬─────────────────────────────────────────┘
                     │
                     ▼
┌──────────────────────────────────────────────────────────────┐
│                  CommandLineRunner                           │
│              (Triggers on startup)                           │
└────────────────────┬─────────────────────────────────────────┘
                     │
                     ▼
┌──────────────────────────────────────────────────────────────┐
│                    WebhookService                            │
│              (Business Logic Layer)                          │
│  ┌──────────────────────────────────────────────────────┐   │
│  │ 1. executeWorkflow()                                 │   │
│  │    ├─> generateWebhook()                             │   │
│  │    │    ├─> Build WebhookRequest (Model)             │   │
│  │    │    ├─> Call API via RestTemplate (Config)       │   │
│  │    │    ├─> Parse WebhookResponse (Model)            │   │
│  │    │    └─> Log details (Util)                       │   │
│  │    │                                                  │   │
│  │    └─> submitSolution()                              │   │
│  │         ├─> Get SQL from SqlQueries (Constants)      │   │
│  │         ├─> Build SolutionRequest (Model)            │   │
│  │         ├─> Call webhook API with JWT                │   │
│  │         └─> Log results (Util)                       │   │
│  └──────────────────────────────────────────────────────┘   │
└──────────────────────────────────────────────────────────────┘
                     │
                     ▼
            ┌────────────────┐
            │  Application   │
            │     Exits      │
            └────────────────┘
```

---

## 📦 Layer Descriptions

### **1. Main Layer**
**File:** `WebhookQualifierApplication.java`

**Responsibilities:**
- Bootstrap Spring Boot application
- Define CommandLineRunner bean
- Configure application exit behavior

**Why separate?**
- Keeps main class clean and focused
- Easy to add more beans or configurations

---

### **2. Configuration Layer**
**Package:** `config/`

**Files:**
- `AppConfig.java` - Bean definitions

**Responsibilities:**
- Configure Spring beans (RestTemplate, etc.)
- Centralize configuration
- Enable dependency injection

**Why separate?**
- Makes configuration explicit and discoverable
- Easy to add more beans (WebClient, ObjectMapper, etc.)
- Testability - can mock beans

**Example:**
```java
@Configuration
public class AppConfig {
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
```

---

### **3. Constants Layer**
**Package:** `constants/`

**Files:**
- `ApiConstants.java` - API URLs, headers, candidate info
- `SqlQueries.java` - SQL query strings

**Responsibilities:**
- Store all constants in one place
- No magic strings in business logic
- Easy to update values

**Why separate?**
- **DRY principle** - single source of truth
- **Maintainability** - change once, effect everywhere
- **Type safety** - compile-time checking
- **Documentation** - constants are self-documenting

**Example:**
```java
public class ApiConstants {
    public static final String WEBHOOK_GENERATE_URL = "https://...";
    public static final String CANDIDATE_NAME = "Sathvik N";
}
```

---

### **4. Model Layer (DTOs)**
**Package:** `model/`

**Files:**
- `WebhookRequest.java` - Request DTO
- `WebhookResponse.java` - Response DTO
- `SolutionRequest.java` - Solution DTO

**Responsibilities:**
- Define data structures
- Serialize/deserialize JSON
- Encapsulate data

**Why separate?**
- **Type safety** - catch errors at compile time
- **Jackson integration** - automatic JSON mapping
- **Clear contracts** - explicit API structure
- **Reusability** - can use in tests

**Example:**
```java
public class WebhookRequest {
    private String name;
    private String regNo;
    private String email;
    // getters, setters, toString
}
```

**Benefits:**
- Easy to add validation annotations (`@NotNull`, `@Size`)
- Clear documentation of API structure
- Can add custom serializers if needed

---

### **5. Service Layer**
**Package:** `service/`

**Files:**
- `WebhookService.java` - Core business logic

**Responsibilities:**
- Orchestrate workflow
- Call APIs via RestTemplate
- Handle business logic
- Error handling

**Why separate?**
- **Single Responsibility** - only business logic
- **Testability** - easy to unit test
- **Reusability** - can be called from different places
- **Maintainability** - clear location for logic

**Design:**
```java
@Service
public class WebhookService {
    private final RestTemplate restTemplate;
    
    // Constructor injection
    public WebhookService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    public void executeWorkflow() {
        // Orchestrate steps
    }
    
    private WebhookResponse generateWebhook() {
        // Step 1 logic
    }
    
    private void submitSolution(WebhookResponse response) {
        // Step 2 logic
    }
}
```

**Benefits:**
- Easy to add more methods (retry logic, validation, etc.)
- Can inject other services if needed
- Clear separation from HTTP/logging concerns

---

### **6. Utility Layer**
**Package:** `util/`

**Files:**
- `LoggerUtil.java` - Console logging utilities

**Responsibilities:**
- Helper functions
- Cross-cutting concerns
- Reusable utilities

**Why separate?**
- **DRY** - reuse logging logic
- **Consistency** - uniform output format
- **Easy updates** - change logging format once
- **Testability** - can verify logging calls

**Example:**
```java
public class LoggerUtil {
    public static void printHeader() {
        System.out.println("========================================");
        System.out.println("Bajaj Finserv Health Webhook Qualifier");
        System.out.println("========================================");
    }
}
```

**Benefits:**
- Can easily switch to SLF4J/Log4j later
- Can add log levels (INFO, DEBUG, ERROR)
- Can add file logging without changing business logic

---

## 🎨 Design Patterns Used

### 1. **Dependency Injection Pattern**
```java
@Service
public class WebhookService {
    private final RestTemplate restTemplate; // Injected
    
    public WebhookService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
}
```
**Benefits:** Loose coupling, easy testing, flexible configuration

### 2. **DTO (Data Transfer Object) Pattern**
```java
public class WebhookRequest { /* Data only */ }
```
**Benefits:** Type safety, clear contracts, validation support

### 3. **Facade Pattern**
```java
public void executeWorkflow() {
    WebhookResponse response = generateWebhook();
    submitSolution(response);
}
```
**Benefits:** Simple interface, hide complexity

### 4. **Utility Class Pattern**
```java
public class LoggerUtil {
    private LoggerUtil() {} // Prevent instantiation
    public static void log() { /* ... */ }
}
```
**Benefits:** Stateless helpers, no instantiation needed

---

## 🔍 Why This Structure?

### **Compared to Single-File Approach:**

#### ❌ Single File (Bad)
```
Everything in WebhookQualifierApplication.java:
- Main method
- Constants
- HTTP logic
- SQL queries
- Logging
- Models inline
```

**Problems:**
- Hard to test
- Difficult to maintain
- No reusability
- Poor readability
- Changes affect entire file
- No separation of concerns

#### ✅ Multi-Layer (Good - Current Implementation)
```
WebhookQualifierApplication.java   ← Entry point
config/AppConfig.java               ← Configuration
constants/ApiConstants.java         ← Constants
model/WebhookRequest.java           ← Data models
service/WebhookService.java         ← Business logic
util/LoggerUtil.java                ← Utilities
```

**Benefits:**
- ✅ Easy to test each layer
- ✅ Easy to maintain (know where to look)
- ✅ Reusable components
- ✅ Clear responsibility
- ✅ Changes are localized
- ✅ Professional structure

---

## 🧪 Testability

Each layer can be tested independently:

### **Service Layer Test (Example)**
```java
@Test
public void testGenerateWebhook() {
    // Arrange
    RestTemplate mockRest = mock(RestTemplate.class);
    WebhookService service = new WebhookService(mockRest);
    
    // Act
    WebhookResponse response = service.generateWebhook();
    
    // Assert
    assertNotNull(response);
}
```

### **Model Layer Test (Example)**
```java
@Test
public void testWebhookRequestSerialization() {
    WebhookRequest request = new WebhookRequest("Name", "Reg", "Email");
    String json = objectMapper.writeValueAsString(request);
    // Assert JSON structure
}
```

---

## 📊 Comparison: Before vs After

| Aspect | Single File | Multi-Layer (Current) |
|--------|-------------|----------------------|
| **Lines per file** | 200+ | 20-50 average |
| **Maintainability** | ❌ Hard | ✅ Easy |
| **Testability** | ❌ Difficult | ✅ Simple |
| **Readability** | ❌ Poor | ✅ Excellent |
| **Scalability** | ❌ Limited | ✅ Extensible |
| **Team collaboration** | ❌ Conflicts | ✅ Parallel work |
| **Code reuse** | ❌ No | ✅ Yes |
| **Professional standard** | ❌ No | ✅ Yes |

---

## 🚀 Future Extensibility

This architecture makes it easy to add:

### **New Features:**
```
service/
├── WebhookService.java
├── ValidationService.java      ← NEW
└── RetryService.java           ← NEW
```

### **Database Support:**
```
repository/
└── SolutionRepository.java     ← NEW

model/
└── SolutionEntity.java         ← NEW
```

### **More Configurations:**
```
config/
├── AppConfig.java
├── SecurityConfig.java         ← NEW
└── DatabaseConfig.java         ← NEW
```

### **Exception Handling:**
```
exception/
├── WebhookException.java       ← NEW
└── GlobalExceptionHandler.java ← NEW
```

---

## 📚 Best Practices Followed

1. ✅ **Package by feature** (or layer)
2. ✅ **Constructor injection** over field injection
3. ✅ **Final fields** for immutability
4. ✅ **Private constructors** for utility classes
5. ✅ **Proper naming conventions**
6. ✅ **Constants** instead of magic strings
7. ✅ **Small, focused classes**
8. ✅ **Separation of concerns**
9. ✅ **SOLID principles**
10. ✅ **Clean code standards**

---

## 🎯 Learning Outcomes

This architecture demonstrates understanding of:

- **Spring Boot architecture**
- **Design patterns**
- **SOLID principles**
- **Clean code**
- **Enterprise Java practices**
- **Professional development standards**

---

## 📖 References

- Spring Boot Documentation
- Clean Code by Robert C. Martin
- Effective Java by Joshua Bloch
- Enterprise Integration Patterns

---

**This is how real developers structure production applications!** 🚀
