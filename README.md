# Weather Forecast Application (Spring Boot)

## 📌 Project Overview

The **Weather Forecast Application** is a backend-focused Spring Boot project that fetches **real-time weather information** and a **5-day weather forecast** using a third-party REST API (OpenWeatherMap).

The application exposes **RESTful endpoints** that return clean, structured JSON responses using the **DTO pattern**. This project demonstrates **REST API integration, JSON parsing, layered architecture, and global exception handling**.

> ⚠️ Note: This project is implemented as a **REST API only**. No web UI (Thymeleaf or frontend) is included.

---

## 🚀 Features

* Fetch **current weather** by city name
* Display **temperature, humidity, and weather description**
* Fetch **5-day weather forecast**
* Clean and API-independent **DTO-based responses**
* **Global exception handling** (no Whitelabel error page)
* Industry-standard **layered architecture**

---

## 🛠️ Technologies Used

* **Java** (17)
* **Spring Boot**
* **Spring Web (REST APIs)**
* **Maven** (Build tool)
* **OpenWeatherMap API**

---

## 📂 Project Structure

```
weather-forecast-app
 ├── controller
 │    └── WeatherController.java
 ├── service
 │    └── WeatherService.java
 ├── model
 │    ├── WeatherResponse.java
 │    └── ForecastResponse.java
 ├── dto
 │    └── WeatherDTO.java
 ├── exception
 │    └── GlobalExceptionHandler.java
 ├── resources
 │    └── application.properties
 └── WeatherForecastAppApplication.java
```

---

## 🔑 API Configuration

This project uses the **OpenWeatherMap API**.

### Steps to Configure API Key

1. Register at: [https://openweathermap.org/](https://openweathermap.org/)
2. Generate an API key from the **My API Keys** section
3. Update `application.properties` as shown below:

```properties
server.port=8080
weather.api.url=https://api.openweathermap.org/data/2.5
weather.api.key=YOUR_API_KEY_HERE
```

> ⏱️ Newly created API keys may take a few minutes to become active.

---

## ▶️ How to Run the Project

### Prerequisites

* Java 11 or 17
* Maven
* Eclipse / IntelliJ IDEA

### Steps

1. Clone the repository:

```
git clone https://github.com/your-username/weather-forecast-app.git
```

2. Open the project in your IDE
3. Update Maven dependencies
4. Run the main class:

```
WeatherForecastAppApplication.java
```

5. Application will start on:

```
http://localhost:8080
```

---

## 🌐 REST API Endpoints

### 1️⃣ Current Weather (Raw API Mapping)

```
GET /weather/{city}
```

### 2️⃣ Current Weather (Clean DTO Response)

```
GET /weather/clean/{city}
```

#### Sample Response

```json
{
  "city": "Hyderabad",
  "temperature": 15.73,
  "humidity": 63,
  "description": "haze"
}
```

---

### 3️⃣ 5-Day Weather Forecast

```
GET /weather/forecast/{city}
```

Returns forecast data in JSON format parsed from OpenWeatherMap.

---

## ❗ Error Handling

The application uses **global exception handling** to manage errors gracefully.

### Examples

* Invalid city name → `City not found`
* Invalid API key → `Invalid API key`
* External API issues → Proper HTTP status with message

Whitelabel error pages are disabled for clean API responses.

---

## 🎯 Learning Outcomes

* REST API integration using Spring Boot
* JSON-to-Java object mapping
* DTO pattern for clean and stable API contracts
* Layered architecture (Controller, Service, Model)
* Global exception handling with `@RestControllerAdvice`

---

## 👨‍💻 Author

**Chinmaya Jena**

---

## 📄 License

This project is created for **educational and learning purposes**.
