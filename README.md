# Music Album Sales Platform  
*A Software Engineering Project – Individual Work*  
**Developed by: Amir Eslamloo**

---

## 🎯 Project Overview

This project is a fully functional online platform for advertising and selling music albums.  
It was developed as part of my Software Engineering coursework and demonstrates end-to-end design, implementation, and evaluation of a multi-role web system using modern development practices such as:

- Iterative development (Sprints)  
- UML use-case analysis  
- MVC architectural design  
- Database-driven back-end using Hibernate ORM and MySQL  

The system provides distinct capabilities for **Admin**, **Guest**, and **Registered Member**, covering album browsing, purchasing, voting, and content management.

---

## 🧩 Motivation & Problem Statement

The music industry increasingly relies on digital distribution. Many small producers or independent singers lack an integrated platform to:

- Showcase albums  
- Sell music online  
- Track best-selling or top-rated albums  
- Collect user feedback  

This project aims to address this gap by designing a structured, user-friendly, and scalable platform that centralizes album management and music sales, while maintaining clear role-based access control.

---

## 👥 User Roles & Capabilities

### 🔹 Guest
- Browse all albums  
- Register for an account  
- Log in  

### 🔹 Registered Member
- View available albums  
- Purchase albums  
- Download sample music  
- Vote for albums  
- Log out  

### 🔹 Admin
- Add new singers  
- Add and manage albums  
- View best-selling albums  
- View top-rated albums based on user votes  

---

## 🚀 Development Process (Sprints)

### **Sprint 1**
- Database design using Hibernate ORM  
- Welcome page implementation  

### **Sprint 2**
- User roles and authentication  
- Login / Signup system  
- Admin panel implementation  
- Display albums  

### **Sprint 3**
- Album purchase system  
- Sample music download  
- Best-selling albums section  

### **Sprint 4**
- Rating / voting system  
- Top-rated albums section  

---

## 🛠️ System Architecture

### **Architecture Overview**
The platform follows the **MVC (Model–View–Controller)** pattern:

- **Model** – Java classes mapped using Hibernate ORM for persistence  
- **View** – HTML/CSS/JavaScript front-end pages  
- **Controller** – Servlets / Java controllers handling requests  

### **Database Layer**
- MySQL relational database  
- Hibernate mappings for Album, Singer, User, and Transaction entities  
- Database connection configured in `hibernate.cfg.xml`

### **Back-end Logic**
- Role-based authentication  
- Album purchase and transaction handling  
- Vote tracking and score aggregation  

---

## 📊 UML Use Case Diagram
*(Add your diagram here)*  
Example placeholder:

```markdown
![Use Case Diagram](./usecase_diagram.png)


The system was analyzed using UML diagrams to identify interactions between Admin, Member, and Guest, ensuring a structured and maintainable design.

🧪 How to Run the Project

-Import the project into IntelliJ IDEA or Eclipse.

-Set up database credentials in hibernate.cfg.xml.

-Run the application server.

-Open the front-end pages in your browser to access the system.

📚 Key Learning Outcomes

Through this project, I gained hands-on experience in:

-Full-cycle software development

-MVC architecture and ORM integration

-Designing relational databases for scalable applications

-Implementing authentication and role-based authorization

-Building interactive interfaces with HTML/CSS/JavaScript

-Applying UML diagrams in real-world system design

-Managing development through iterative sprint-based workflows

These skills directly support my interest in pursuing advanced studies in Software Engineering and Artificial Intelligence.

🚀 Future Improvements

Planned enhancements include:

-RESTful API for mobile or external integration

-Migration to Spring Boot for improved scalability

-Integration of album preview streaming

-Enhanced analytics dashboard for administrators

-Improved UI/UX with modern frameworks (React or Vue)

-Support for online payments

👨‍💻 Developer Information

Name: Amir Eslamloo
Email: eslamlooamir37@gmail.com

📄 License

This project is intended for academic and portfolio use.
