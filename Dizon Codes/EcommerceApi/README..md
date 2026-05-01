# 🛒 E-Commerce API (Lab 8)

## 📌 Project Overview
This project is a full-stack e-commerce system using:
- Spring Boot (Backend)
- MySQL (Database)
- Fetch API (Frontend)

The system stores data in a database and displays products dynamically on the frontend.

---

## ⚙️ Tech Stack
- Java (Spring Boot)
- MySQL
- JPA / Hibernate
- HTML, CSS, JavaScript
- Fetch API
- Gradle

---

## 🧱 Database Tables
- Category
- Product
- Order
- OrderItem

---

## 🔗 Relationships
- One Category → Many Products  
- One Order → Many OrderItems  
- One Product → Many OrderItems  

---

## 🌐 API Endpoints
- GET `/api/products`
- POST `/api/products`
- DELETE `/api/products/{id}`
- GET `/api/products/category/{name}`

---

## 🧱 Database Schema

### Tables

**Category**
- id (Primary Key)
- name

**Product**
- id (Primary Key)
- name
- price
- stock
- category_id (Foreign Key)

**Order**
- id (Primary Key)
- customer_name

**OrderItem**
- id (Primary Key)
- quantity
- product_id (Foreign Key)
- order_id (Foreign Key)

### Relationships
- One Category → Many Products  
- One Order → Many OrderItems  
- One Product → Many OrderItems  

## 🌍 CORS Configuration

Frontend origin allowed:
GET, POST, PUT, DELETE
Content-Type, Authorization


---

## 🧪 Testing Checklist
- [x] Products load from database  
- [x] No ArrayList used  
- [x] Fetch API working  
- [x] CORS resolved  
- [x] POST request saves data  
- [x] UI updates dynamically  
- [x] No console errors  


## 👨‍💻 Authors
- Judy Marie Dizon  
- Shella Mae Colele  
