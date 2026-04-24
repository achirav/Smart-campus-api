# Smart Campus Sensor & Room Management API

## 👤 Author
- **Name:** Achira
- **W-ID": "w2120629@westminster.ac.uk"**
- **Module:** 5COSC022W – Client-Server Architectures  

---

## 📌 Overview

This project is a RESTful API developed for managing smart campus infrastructure, including rooms, sensors, and sensor readings.

The system allows:
- Creating and managing rooms
- Registering sensors and linking them to rooms
- Filtering sensors by type
- Storing and retrieving historical sensor readings
- Handling errors using proper HTTP status codes
- Logging all incoming requests and outgoing responses

The API is built using **JAX-RS (Jersey)** and deployed on **Apache Tomcat 9**, using **in-memory storage** (no database).

---

## 🛠 Technologies Used

- Java
- JAX-RS (Jersey)
- Maven
- Apache Tomcat 9
- JSON
- Postman (for testing)

---

## 🌐 Base URL

```text
http://localhost:8080/smart-campus-api/api/v1
