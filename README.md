# 🏨 Hotel Rating & Review System (Microservices-Based)

## 📌 Overview
The **Hotel Rating & Review System** is a microservices-based project that allows users to add, update, delete, and view hotel ratings and reviews.  
It is designed using **Spring Boot Microservices Architecture** with an **API Gateway** and **Eureka Service Discovery** for scalability and flexibility.  
The system demonstrates how distributed services interact seamlessly, with each microservice using a different database for better data management.  

---
# 🏨 Microservices Project

This project demonstrates a **microservices-based architecture** with API Gateway, Config Server, User Service, Hotel Service, Rating Service, and Eureka Service Discovery.  

---

## 📸 Project Screenshots  

### 🔹 Service Discovery  
**1. Spring Cloud Eureka Dashboard**  
![Spring Eureka Dashboard](./views/Spring-Eureka.png)  

---

### 🔹 API Testing (Postman)  
**2. Create User (POST request in Postman)**  
![Create User](./views/post-user.png)  

**3. Get User By ID (via API Gateway)**  
![Get User By ID](./views/getUserById-apiGateway.png)  

**4. Fetch All Hotels (GET request in Postman)**  
![Fetch All Hotels](./views/Hotel-view.png)  

**5. Fetch All User Ratings (GET request in Postman)**  
![Fetch All Ratings](./views/rattingsList.png)  

---

### 🔹 Database Snapshots  
**6. MySQL – micro-user Table (Users Data)**  
![MySQL micro-user Table](./views/MySQL.png)  

**7. PostgreSQL – hotels & user-ratings Tables**  
![PostgreSQL Records](./views/PostgreSql-Record.png)  

---

## 🧰 Technologies Used
- **Spring Boot**
- **Microservices Architecture**
- **API Gateway**
- **Eureka Client (Service Discovery)**
- **MySQL** (User & Hotel microservices)
- **PostgreSQL** (Rating microservice)
- **Postman** (API testing & documentation)

---

## 🔑 Features
- ➕ Add Hotel Rating  
- ✏️ Update Hotel Rating  
- ❌ Delete Hotel Rating  
- 🔍 Fetch User Ratings  
- 🚪 Route requests through API Gateway  
- 📡 Dynamic service registration with Eureka  
- 📬 APIs tested using Postman  

---

## 🗃️ Databases
- **MySQL** → Used for User and Hotel microservices  
- **PostgreSQL** → Used for Rating microservice  

---

## 🚀 Getting Started

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/MuhammadSaqibAbro/Hotel-Rating-Review-System.git
cd Hotel-Rating-Review-System
