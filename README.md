# 🚚 Dispatch Load Balancer – Spring Boot Backend

## 📌 Overview

**Dispatch Load Balancer** is a Spring Boot backend application that optimizes the allocation of delivery orders to a fleet of vehicles based on:

* Order priority (**HIGH, MEDIUM, LOW**)
* Vehicle capacity constraints
* Minimum travel distance calculated using the **Haversine formula**

The application exposes **RESTful APIs only** and returns an optimized dispatch plan.
No UI is included, making it ideal for backend-focused assignments and interviews.

---

## 🎯 Key Features

* Priority-first order allocation
* Capacity-aware vehicle assignment
* Distance optimization using geographic coordinates
* Graceful handling of unassignable orders
* Robust validation and error handling
* Clean, modular architecture
* Fully testable via Postman

---

## 🛠️ Tech Stack

* **Java 17**
* **Spring Boot**
* **Maven**
* **JUnit 5**
* In-memory repositories (DB-agnostic design)

---

## 📐 Dispatch Optimization Strategy

1. Orders are sorted by priority: **HIGH → MEDIUM → LOW**
2. For each order:

    * All vehicles with sufficient remaining capacity are evaluated
    * Distance is calculated using the **Haversine formula**
    * The nearest eligible vehicle is selected (greedy approach)
3. Vehicle capacity is reduced after assignment
4. Orders that cannot be assigned due to capacity constraints are skipped gracefully

This strategy ensures:

* Correctness
* Simplicity
* Strong real-world performance without overengineering

---

## 📡 API Endpoints

### 1️⃣ Add Delivery Orders

**POST** `/api/dispatch/orders`

```json
{
  "orders": [
    {
      "orderId": "ORD001",
      "latitude": 28.6139,
      "longitude": 77.2090,
      "address": "Connaught Place, Delhi, India",
      "packageWeight": 15,
      "priority": "HIGH"
    }
  ]
}
```

**Response**

```json
{
  "message": "Delivery orders accepted.",
  "status": "success"
}
```

---

### 2️⃣ Add Vehicles

**POST** `/api/dispatch/vehicles`

```json
{
  "vehicles": [
    {
      "vehicleId": "VEH001",
      "capacity": 100,
      "currentLatitude": 28.7041,
      "currentLongitude": 77.1025,
      "currentAddress": "Karol Bagh, Delhi, India"
    }
  ]
}
```

**Response**

```json
{
  "message": "Vehicle details accepted.",
  "status": "success"
}
```

---

### 3️⃣ Retrieve Dispatch Plan

**GET** `/api/dispatch/plan`

```json
{
  "dispatchPlan": [
    {
      "vehicleId": "VEH001",
      "totalLoad": 15,
      "totalDistance": "5.42 km",
      "assignedOrders": [
        {
          "orderId": "ORD001",
          "latitude": 28.6139,
          "longitude": 77.2090,
          "address": "Connaught Place, Delhi, India",
          "packageWeight": 15,
          "priority": "HIGH"
        }
      ]
    }
  ]
}
```

---

## ⚠️ Error Handling

| Scenario                                            | HTTP Status |
| --------------------------------------------------- | ----------- |
| Validation errors                                   | 400         |
| Business rule violations (no capacity, no vehicles) | 422         |
| Unexpected server errors                            | 500         |

All error responses are standardized and human-readable.

---

## 🧪 Testing

* Unit tests for Haversine distance calculation
* Unit tests for priority-based assignment
* Unit tests for capacity enforcement
* Explicit coverage of edge cases (unassignable orders)

Run tests using:

```bash
mvn test
```

---

## ▶️ How to Run the Project

### Prerequisites

* Java 17
* Maven

### Steps

```bash
mvn clean install
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

Use **Postman** to test the APIs.

---

## 🧠 Design Decisions

* Persistence is abstracted via repository interfaces to allow easy migration to H2 or PostgreSQL
* Business logic is fully decoupled from controllers and storage
* Greedy optimization is chosen for simplicity, correctness, and performance

---

## 🔮 Future Enhancements

* Integrate H2 or PostgreSQL using Spring Data JPA
* Add batch dispatch scheduling
* Improve routing with advanced optimization heuristics
* Persist dispatch history and analytics

---

## 👨‍💻 Author

Backend assignment implemented following **clean architecture**, **best practices**, and **production-ready design principles**.

---
