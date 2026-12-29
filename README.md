Student Management System

A Student Management REST API built using Java and Spring Boot. This project provides basic CRUD (Create, Read, Update, Delete) operations to manage student records.

🚀 Features

- Add new students
- Get all students
- Get student by ID
- Update student details
- Delete student records
- RESTful API architecture

🛠️ Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

📁 Project Structure

src
 └── main
     ├── java
     │   └── in.rajneesh.crudSpringBootDemo
     │       ├── Controller
     │       ├── Entity
     │       ├── Repository
     │       ├── Service
     │       └── CrudSpringBootDemoApplication.java
     └── resources
         └── application.properties

🔗 API Endpoints

Method| Endpoint| Description
POST| /students| Add Student
GET| /students| Get All Students
GET| /students/{id}| Get Student By ID
PUT| /students/{id}| Update Student
DELETE| /students/{id}| Delete Student

🧪 API Testing

APIs can be tested using Postman.

👨‍💻 Author

RAJNEESH RAJ

GitHub:  rajneesh06784raj-commits

📌 Future Improvements

- Soft Delete Functionality
- Exception Handling
- Input Validation
- Pagination and Sorting

---

⭐ If you find this project useful, feel free to explore it!