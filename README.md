# Campus-Snack-Ordering-System

A Campus Snack Ordering System developed with an emphasis on clean code, consistent formatting, code refactoring, modular structure, and maintainable software development practices.
CampusCrate – Campus Snack Ordering System

A Java-based Campus Snack Ordering System developed with an emphasis on Clean Code principles, code refactoring, modular design, and maintainable software development practices.

About the Project

CampusCrate is a Java-based Campus Snack Ordering System developed as part of a Software Engineering assignment focused on Clean Code and Refactoring.

The application simulates a campus snack ordering process in which students can select snacks, place orders, calculate bills, apply discounts, make simulated payments, and generate receipts.

The primary objective is to demonstrate how Clean Code principles and refactoring techniques can improve software readability, organization, and maintainability.

Features
Student information management
Snack selection and pricing
Order placement and quantity management
Automatic bill and tax calculation
Student discount application
Cash and card payment simulation
Order status management
Receipt generation
Technologies Used
Language: Java
Concepts: Object-Oriented Programming (OOP)
IDE: Visual Studio Code
Version Control: Git and GitHub
Project Structure
text
CampusCrate/
│
├── Original/
│ └── CampusCrate.java
│
├── Refactored/
│ ├── CampusCrate.java
│ ├── constants/
│ ├── model/
│ ├── service/
│ ├── payment/
│ └── receipt/
│
├── .gitignore
└── README.md

Clean Code Principles and Refactoring

The original source code was analyzed to identify code smells and improve its overall structure, readability, and maintainability.

The following refactoring techniques were applied:

Meaningful Naming: Replaced unclear variable and method names with descriptive alternatives.
Extract Method: Divided lengthy methods into smaller, focused methods.
Extract Class: Separated responsibilities into individual classes.
Introduce Parameter Object: Grouped related order information into an OrderDetails class.
Remove Duplicate Code: Centralized repeated calculations and logic.
Replace Magic Numbers with Constants: Introduced named constants for fixed values.
Remove Dead Code: Eliminated unused methods and unnecessary code.
Use Interfaces: Introduced a Payment interface with separate cash and card implementations.
Comment Improvement: Removed unnecessary comments and added meaningful explanations where appropriate.
How to Run
Prerequisites
Java Development Kit (JDK)
Visual Studio Code (or another Java-compatible IDE)
Java Extension Pack for VS Code (recommended)
Execution
Clone or download this repository.
Open the project folder in Visual Studio Code.
Navigate to the Refactored directory.
Open the main Java application file.
Run the application using VS Code's Java Run option.

Note: Ensure that the Java source files are compiled together with their required packages and dependencies.

Payment Disclaimer

Cash and card payments are simulated for educational purposes. The application does not process real financial transactions or connect to an actual payment gateway.

Project Objectives

This project demonstrates the practical application of:

Clean Code principles
Code smell identification
Refactoring techniques
Modular software design
Object-oriented programming
Separation of responsibilities
Software maintainability
Author

Murtaza Khan

Software Engineering Department

Project: CampusCrate – Campus Snack Ordering System
Identified Code Issues and Violated Principles

The original version of CampusCrate was implemented using a single class containing multiple responsibilities. After examining the source code, several issues affecting readability and maintainability were identified.

Identified issue

Problem in original code

Poor naming

Short names such as n, p, and a did not clearly explain their purpose.

Long Method

The order placement method performed multiple tasks, including calculations, payment processing, and receipt generation.

Long Parameter List

The receipt method required too many separate parameters.

Duplicate Code

Student and guest bill calculations contained repeated logic.

Magic Numbers

Values such as 0.05 and 0.10 were directly written inside calculations.

Dead Code

An unused old order method remained in the program.

Large Class

Student, snack, order, payment, and receipt responsibilities were combined in one class.

Poor Comments

Some comments were unclear, unnecessary, or simply repeated the code.

These issues made the original application difficult to understand, modify, and maintain.

Refactoring Techniques and Clean Code Principles Applied

To improve the application, the original implementation was reorganized into smaller classes, each having a clearly defined responsibility.

Refactoring techniques

Rename Variables: Unclear variable names were replaced with meaningful names to improve readability.

Extract Method: Large methods were divided into smaller methods that perform specific tasks.

Extract Class: Related responsibilities were moved into separate classes, such as Student, Snack, Order, and ReceiptPrinter.

Introduce Parameter Object: Related order information was grouped into an OrderDetails object instead of passing many individual values.

Extract Duplicate Code: Repeated bill and tax calculations were moved into reusable calculation methods.

Replace Magic Numbers with Constants: Important values, such as tax and discount rates, were moved into a constants class.

Remove Dead Code: Unused methods were removed.

Use Interfaces: A Payment interface was introduced to support separate cash and card payment implementations.

Comment and formatting improvements

The original comments were reviewed to remove unnecessary or unclear explanations. Meaningful comments were added where additional information was useful.

Examples include warning comments explaining that payment processing is simulated, TODO comments identifying future improvements, and clarification comments explaining important business rules.

Code formatting, indentation, spacing, and naming consistency were also improved to make the source code easier to read.

Before(Long method issue)

Refactored using move method

Before-and-After Code Comparison.

Before(long parameter list)

Old unused methods removed
