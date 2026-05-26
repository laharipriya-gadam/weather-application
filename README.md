# City Weather Application

A simple Weather Forecast Web Application built using React and Spring Boot.

This application allows users to search for any city and view real-time weather information using an external weather API.

---

# Technologies Used

## Frontend
- React JS
- Axios
- HTML
- CSS

## Backend
- Spring Boot
- Maven
- Java

## External API
- OpenWeather API

---

# Project Architecture

React Frontend  
↓  
Spring Boot Backend  
↓  
OpenWeather API

---

# Features

- Search weather by city name
- Real-time weather updates
- Responsive UI
- Weather details display
- External API integration
- REST API communication

---

# Weather Details Displayed

- City
- Country
- Temperature
- Weather Condition
- Humidity
- Wind Speed

---

# Backend API Endpoint

GET /api/weather?city=Hyderabad

Example:

```text
http://localhost:8080/api/weather?city=Hyderabad
```

---

# Example JSON Response

```json
{
  "city": "Hyderabad",
  "country": "IN",
  "temperature": "32°C",
  "condition": "Clouds",
  "humidity": "55%",
  "windspeed": "10 km/h"
}
```

---

# How to Run Backend

## Step 1
Open backend project in IntelliJ IDEA.

## Step 2
Run:

```bash
mvn spring-boot:run
```

## Step 3
Backend runs on:

```text
http://localhost:8080
```

---

# How to Run Frontend

## Step 1
Open frontend folder.

## Step 2
Install dependencies:

```bash
npm install
```

## Step 3
Run React app:

```bash
npm start
```

## Step 4
Frontend runs on:

```text
http://localhost:3000
```

---

# External API Used

OpenWeather API

https://openweathermap.org/api

---

# Important Concepts

## Frontend
- React Components
- useState Hook
- Axios API Calls
- Conditional Rendering

## Backend
- REST API Development
- Spring Boot Controllers
- Service Layer
- JSON Parsing
- External API Integration

---

# Screenshots

## Welcome Page

![Welcome Page](screenshots/welcome-page.png)

---

## Search Page

![Search Page](screenshots/search-page.png)

---

## Weather Result

![Weather Result](screenshots/weather-result.png)

---

## Backend Running

![Backend Running](screenshots/backend-running.png)

---

## JSON Response

![JSON Response](screenshots/json-response.png)

---

# Future Enhancements

- Weather icons
- 7-day forecast
- Dark mode
- Location detection
- Responsive mobile design
- Search history

---
