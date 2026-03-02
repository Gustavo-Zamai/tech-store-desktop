# Tech Store Desktop

> Desktop Retail Management System built with Java Swing and MySQL.

Sistema-Gestao-Loja-BS is a monolithic desktop application developed
using **Java + Swing + JDBC**, designed to manage the core operations of
a retail store.

This project represents the original version of the system that was
later modernized into a web-based architecture using React and
TypeScript.

------------------------------------------------------------------------

## 📌 Project Overview

The system was developed to manage:

-   Employees
-   Customers
-   Suppliers
-   Product Categories
-   Products
-   Sales
-   Sale Items (multi-product sales)

It simulates a real-world retail ERP workflow, applying relational
database modeling and object-oriented programming principles.

------------------------------------------------------------------------

## 🏗 Architecture

The application follows a classic desktop layered structure:

-   **Model** -- Entity representation (Customer, Product, Sale, etc.)
-   **DAO (Data Access Object)** -- Database communication layer using
    JDBC
-   **View** -- Java Swing graphical interface
-   **Controller (implicit through UI actions)** -- Business flow
    handled via event-driven logic

The system uses a monolithic architecture typical of traditional desktop
enterprise applications.

------------------------------------------------------------------------

## 🧠 Database Modeling

The system uses a relational database named:

    techstore

### Core Relationships

    Customer 1:N Sale
    Employee 1:N Sale
    Sale 1:N SaleItem
    Product N:1 Supplier
    Product N:1 Category
    SaleItem N:1 Product

### Main Tables

-   Employee
-   Supplier
-   Category
-   Product
-   Customer
-   Sale
-   SaleItem

The schema enforces:

-   Primary Keys
-   Foreign Keys
-   Unique Constraints (CPF, CNPJ, Email)
-   Referential Integrity

------------------------------------------------------------------------

## 🔐 Business Rules

-   Each sale must be associated with:
    -   One Customer
    -   One Employee
-   Each sale can contain multiple products
-   Sale totals are calculated and stored
-   Products are linked to Suppliers and Categories
-   Employee access levels define system permissions

------------------------------------------------------------------------

## 🚀 Technologies Used

-   Java
-   Swing (GUI)
-   JDBC
-   MySQL
-   Relational Database Design
-   Object-Oriented Programming

------------------------------------------------------------------------

## 💼 Core Features

### 👥 Employee Management

-   Create, update, delete employees
-   Access level control

### 🧑‍💼 Customer Management

-   Full CRUD operations
-   Unique CPF validation

### 🏢 Supplier Management

-   Supplier registration
-   Linked to products

### 📦 Product Management

-   Stock quantity control
-   Category classification
-   Supplier association

### 💰 Sales Management

-   Create new sales
-   Multi-product sale support
-   Total calculation
-   Payment method recording
-   Historical sales tracking

------------------------------------------------------------------------

## 🛠 How to Run

1.  Clone the repository
2.  Import the project into your Java IDE (NetBeans / IntelliJ /
    Eclipse)
3.  Configure the MySQL database
4.  Execute the provided SQL script
5.  Update database credentials inside the project
6.  Run the main class

------------------------------------------------------------------------

## 🔄 Modernization Context

This project represents the original desktop version of the system.

A modern web-based rebuild was later developed using:

-   React
-   TypeScript
-   Modular architecture
-   REST-ready structure

This demonstrates a real-world legacy system evolution scenario.

------------------------------------------------------------------------

## 🎯 Engineering Highlights

-   Strong relational modeling
-   Proper foreign key usage
-   Multi-entity transactional logic
-   Object-oriented design
-   Separation of database logic using DAO pattern
-   Event-driven UI architecture

------------------------------------------------------------------------

## 📈 Future Improvements

-   Migration to REST backend
-   Implementation of layered MVC structure
-   JWT-based authentication
-   Inventory automation
-   Reporting module
-   Performance optimization

------------------------------------------------------------------------

## 👨‍💻 Author

Gustavo Simão Zamai\
Software Developer\
Focused on Software Engineering, System Architecture & Modernization
