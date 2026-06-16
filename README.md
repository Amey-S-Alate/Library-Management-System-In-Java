# Library-Management-System-In-Java

## Overview

A console-based Library Management System developed using Core Java and Object-Oriented Programming (OOP) concepts. The system allows librarians to manage books, register members, issue books, return books, and search books through a menu-driven interface.

---

## Technologies Used

* Java
* OOP Concepts
* Arrays
* Exception Handling
* Scanner Class
* Menu-Driven Programming

---

## Project Structure

### Main.java

**Entry Point of the Application**

* Contains the `main()` method.
* Displays the menu-driven interface.
* Takes user input using Scanner.
* Calls methods from the Library class.

**Run this file to start the project.**

---

### Library.java

**Core Management Class**

* Stores books and members using arrays.
* Adds books.
* Registers members.
* Issues books.
* Returns books.
* Searches books by ID.
* Demonstrates Polymorphism and Dynamic Method Dispatch.

---

### Book.java

**Book Entity Class**

* Stores book details.
* Maintains availability status.
* Handles issue and return operations.
* Demonstrates Encapsulation using private variables and getter/setter methods.

---

### Member.java

**Abstract Parent Class**

* Stores common member details.
* Defines the abstract method `getBorrowLimit()`.
* Acts as the parent class for StudentMember and TeacherMember.

---

### StudentMember.java

**Child Class of Member**

* Represents student members.
* Overrides `getBorrowLimit()`.
* Students can borrow a maximum of 2 books.

---

### TeacherMember.java

**Child Class of Member**

* Represents teacher members.
* Overrides `getBorrowLimit()`.
* Teachers can borrow a maximum of 5 books.

---

## OOP Concepts Implemented

### Encapsulation

* Book.java
* Member.java

### Inheritance

* StudentMember extends Member
* TeacherMember extends Member

### Polymorphism

* registerMember(Member member)

### Method Overriding

* getBorrowLimit()

### Dynamic Method Dispatch

* member.getBorrowLimit()

### Abstract Class

* Member.java

---

## Features

* Add Book
* View Books
* Register Student
* Register Teacher
* View Members
* Issue Book
* Return Book
* Search Book by ID
* Input Validation using Exception Handling

---

## How to Run

1. Open the project in Eclipse or any Java IDE.

2. Navigate to:

   `com.tka.library.Main`

3. Run `Main.java`.

4. Use the menu to perform library operations.

---

Topics Covered : 

java
oops
library-management-system
core-java
inheritance
polymorphism
encapsulation
abstract-class
menu-driven-program
java-project
student-project

## Author

Amey Sameer Alate

