# Government Scheme Information & Registration System:-

## Overview:

The Government Scheme Information & Registration System is a console-based Java project that provides real-world information about various Indian government schemes (Yojanas).
It allows users to:

View detailed scheme information (benefits, eligibility, documents, etc.)

Register for schemes using user input

Perform eligibility checks using if–else logic

Save registration data to files

Demonstrate key Java concepts like OOP, Interfaces, Exception Handling, and File Handling

---
## Tech Stack:

Language: Java

IDE: Visual Studio Code / Eclipse / NetBeans

Concepts Used:

Object-Oriented Programming (OOP)

Interface Implementation

Exception Handling (try-catch-finally, throw, throws)

File Handling (Read/Write Operations)

Conditional Logic (if-else)

---
## Package Structure:

GOVT_SCHEME_PROJECT/
└── java_/
    ├── Scheme.java              # Interface for all schemes
    ├── PMKisan.java             # PM-Kisan Samman Nidhi Yojana
    ├── PMAwas.java              # Pradhan Mantri Awas Yojana
    ├── FileHandler.java         # Handles file save/load
    ├── RegisterException.java   # Custom exception class
    └── (other schemes soon...)

---
## Concepts Demonstrated:
Concept	Description:

Interface	Common structure for all schemes (showDetails(), registerAndApply())
Inheritance & Polymorphism	Each Yojana class implements Scheme interface
File Handling	Stores user registration data in .txt files
Exception Handling	Handles invalid inputs and file errors gracefully
Encapsulation	Scheme data handled via class methods
Conditional Logic	Checks eligibility criteria using if–else

---
Example Schemes:
Class	Scheme Name	Description:-

PMKisan.java	Pradhan Mantri Kisan Samman Nidhi	Provides ₹6,000 annual support to small farmers
PMAwas.java	Pradhan Mantri Awas Yojana	Affordable housing for economically weaker sections

---
## File Handling Example:
Each successful registration is stored in a .txt file inside the project directory, e.g.:

PMKisanData.txt
PMAwasData.txt

---
## Developer:

Project By: Team Work
Language: Java
Version: 1.0
Date: October 2025