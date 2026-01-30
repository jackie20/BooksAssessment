# 📚 Book Management System – Spring Boot API

This project is a **Spring Boot RESTful API** for managing books.  
It supports full CRUD operations, validation, pagination, sorting, search, soft deletes, Swagger documentation, and Dockerized deployment.

---

## 🚀 Tech Stack

- Java 25
- Spring Boot 4.x
- Spring Data JPA
- MySQL (XAMPP)
- Hibernate
- Jakarta Validation
- Swagger / OpenAPI
- Docker
- Lombok

---

## 📂 Paginated URls
Correct URL examples

Default (no sorting):
GET http://localhost:8080/books

GET http://localhost:8080/books?page=0&size=10


Sort by title ascending:

GET http://localhost:8080/books?page=0&size=10&sort=title,asc


Sort by author descending:

GET http://localhost:8080/books?page=0&size=10&sort=author,desc


Multiple sorts (Spring supports it):

GET http://localhost:8080/books?page=0&size=10&sort=author,asc&sort=title,desc

