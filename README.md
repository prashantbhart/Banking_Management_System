🏦 Banking Management System (Spring Boot)

A robust Banking Management System built with Spring Boot, Spring Security, JPA/Hibernate, and MySQL.
This project provides RESTful APIs for managing users, accounts, addresses, and bank branches. It supports secure authentication, CRUD operations, DTO mapping using ModelMapper, automatic account number generation, and state-based queries.

Designed for learning and demonstration purposes, it simulates real-world banking workflows like user management, account handling, and branch association.

🚀 Features
🔐 User Management

Create, read, update, delete (CRUD) users.

Secure password handling using Spring Security + BCrypt.

Link users to multiple accounts and addresses.

🏦 Account Management

Automatically generates a 12+ digit unique account number.

Supports different account types (Saving, Current, etc.).

Linked to users and bank branches.

📍 Address & Branch Management

Each user can have multiple addresses.

Users are linked to specific Bank Branches.

Fetch users by state or city (e.g., find all users from UP or Mumbai).

🔄 DTO Mapping

Entities and DTOs separated using ModelMapper.

Clean request/response structure.

📊 Query Support

Get all users belonging to a specific state.

Fetch detailed account & branch data linked to users.

🛠️ Project Structure

Entity Layer → User, Account, Address, BankBranch

DTO Layer → UserDto, AccountDto, AddressDto, BankBranchDto

Repository Layer → Spring Data JPA Repositories

Service Layer → Business logic with DTO mapping

Controller Layer → REST APIs (User, Account, Address, Branch)

Security Layer → Authentication & password encryption

🗄️ Database Design
Example Tables
CREATE TABLE users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  number BIGINT,
  password VARCHAR(255)
);

CREATE TABLE addresses (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  city VARCHAR(100),
  district VARCHAR(100),
  state VARCHAR(100),
  pincode BIGINT,
  user_id BIGINT,
  FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE accounts (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  account_number BIGINT UNIQUE,
  account_type VARCHAR(50),
  user_id BIGINT,
  branch_id BIGINT,
  FOREIGN KEY (user_id) REFERENCES users(id),
  FOREIGN KEY (branch_id) REFERENCES bank_branch(id)
);

CREATE TABLE bank_branch (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  branch_name VARCHAR(100),
  location VARCHAR(100)
);

📡 API Endpoints
User APIs

POST /post → Create a new user

GET /getall → Get all users

GET /state?state=UP → Get users by state

PUT /users/{id} → Update user

DELETE /users/{id} → Delete user

Account APIs

POST /accounts → Create new account

GET /accounts/{id} → Get account details

Address & Branch APIs

POST /address → Add user address

POST /branch → Create a new branch

⚙️ Tech Stack

Backend: Spring Boot (Java)

ORM: JPA / Hibernate

Security: Spring Security + BCrypt PasswordEncoder

Database: MySQL

DTO Mapper: ModelMapper

Build Tool: Maven/Gradle

🔒 Security

Passwords are encrypted using Spring Security’s PasswordEncoder.

Authentication and role-based access can be extended for Admin/User.

🧑‍💻 Educational Value

This project demonstrates:
✔ REST API development with Spring Boot
✔ Layered architecture (Entity, DTO, Repository, Service, Controller)
✔ Secure password handling
✔ Database design for banking workflows
✔ Query building with JPA
✔ Using ModelMapper for cleaner DTO mapping

📥 Installation & Setup
Prerequisites

Java 17+

MySQL Server

Maven/Gradle

Steps

Clone the repo:

git clone https:https://github.com/prashantbhart/Banking_Management_System.git
cd banking-management-system


Configure application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/bankdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update


Build & Run:

mvn spring-boot:run


Test APIs via Postman/Swagger.

📜 License

This project is for educational and demonstration purposes only.
You are free to fork, modify, and use it for learning.
