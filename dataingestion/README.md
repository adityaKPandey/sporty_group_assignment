# Sports Data Ingestion Service

## Overview
A robust, polymorphic Spring Boot REST API for ingesting, validating, and translating disparate odds and bet settlement payloads from multiple sports data providers (Provider Alpha and Provider Beta) into a standardized downstream reporting format.


---

## 🛠️ Prerequisites
To build and run this application, ensure you have:
- **Java 21**
- **Maven** (3.8+)
- Active internet connection to pull dependencies 

---

## 🚀 How to Run

1. **Clean & Build the Project:**
    Open your terminal in the root directory (`dataingestion/`) and build the `.jar` package:
    ```bash
    mvn clean install
    ```

2. **Run the Application:**
    Start the embedded Tomcat 11 web server using the Spring Boot plugin:
    ```bash
    mvn spring-boot:run
    ```
    The application will forcefully start on `http://localhost:8080`.

---

## 📡 API Endpoints & Usage

With the server running, you can test the APIs in multiple ways:

### 1. View APIs in the Swagger User Interface
An intuitive Swagger interface parses OpenAPI definitions directly. You can try sample requests by navigating to:
👉 **[Swagger UI Endpoint Dashboard](http://localhost:8080/swagger-ui/index.html)**

### 2. Manual cURL Examples

#### Provider Alpha
**Odds Update Payload (`/provider-alpha/feed`)**
```bash
curl -X POST http://localhost:8080/provider-alpha/feed \
-H "Content-Type: application/json" \
-d '{"msg_type": "odds_update", "event_id": "ev123", "values": {"1": 2.0, "X": 3.1, "2": 3.8}}'
```

**Bet Settlement Payload (`/provider-alpha/feed`)**
```bash
curl -X POST http://localhost:8080/provider-alpha/feed \
-H "Content-Type: application/json" \
-d '{"msg_type": "settlement", "event_id": "ev123", "outcome": "1"}'
```

#### Provider Beta
**Odds Update Payload (`/provider-beta/feed`)**
```bash
curl -X POST http://localhost:8080/provider-beta/feed \
-H "Content-Type: application/json" \
-d '{"type": "ODDS", "event_id": "ev456", "odds": {"home": 1.95, "draw": 3.2, "away": 4.0}}'
```

**Bet Settlement Payload (`/provider-beta/feed`)**
```bash
curl -X POST http://localhost:8080/provider-beta/feed \
-H "Content-Type: application/json" \
-d '{"type": "SETTLEMENT", "event_id": "ev456", "result": "away"}'
```
