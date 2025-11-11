# 📘 Learning Management System (LMS) 🚀

This repository contains a **Spring Boot-based Learning Management System (LMS)** developed using **Java** and **MySQL**.  
It provides a complete backend structure for managing students, instructors, and courses with **role-based access control**.

---

## 💡 Features

- 👨‍💼 **Admin** – Manage instructors, students, and courses  
- 👩‍🏫 **Instructor** – Create, update, and assign courses  
- 🎓 **Student** – Enroll in and view assigned courses  
- 🔐 **Role-Based Access** – Separate functionalities for each user type  

---

## 🛠️ Tech Stack

- **Java**
- **Spring Boot**
- **Spring Data JPA**
- **MySQL**
- **Maven**
- **Spring Tool Suite / Eclipse**

---

## 📁 Folder Structure

Each layer in the project follows a clean modular design:

src/main/java/com/lms
├── controller/ # Handles API endpoints
├── model/ # Entity classes (Admin, Instructor, Student, Course)
├── repository/ # JPA repositories
├── service/ # Business logic
└── LmsApplication.java

Configuration and resources are placed under:  

src/main/resources
├── application.properties
└── templates / static (optional)

---

## ⚙️ How to Run

1. Clone this repository
     
   ```bash
   git clone https://github.com/Harithamagesh/LMSApplication.git
   
2. Open the project in Spring Tool Suite or Eclipse

3. Update your database credentials in application.properties
   
   spring.datasource.url=jdbc:mysql://localhost:3306/lms
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update

4. Run the project using:
   
   mvn spring-boot:run

5. Access the app via

   👉 http://localhost:8080

🧠 What I Learned

Implementing role-based access control using Spring Boot

Structuring services, controllers, and repositories

Managing database relationships with JPA

Configuring and running Spring Boot apps in Eclipse

Handling backend logic for multiple user roles
