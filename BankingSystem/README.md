# Java Banking System

## Overview
A simple Banking System developed using Java to demonstrate object-oriented programming principles and basic banking operations.

The application allows a bank to manage customers and their bank accounts, perform deposits and withdrawals, and maintain transaction histories.

## Features
- Create and manage customers.
- Create Savings and Current accounts.
- Allow customers to own multiple bank accounts.
- Deposit money into accounts.
- Withdraw money from accounts.
- Support overdraft limits for Current accounts.
- Search for customers and bank accounts.
- Display customer and account information.
- Maintain transaction histories.

## Object-Oriented Programming Concepts
This project demonstrates the following OOP concepts:

- **Encapsulation:** Private fields and public methods to control access to object data.
- **Inheritance:** SavingsAccount and CurrentAccount inherit from BankAccount.
- **Abstraction:** BankAccount is an abstract class.
- **Polymorphism:** Different account types implement their own withdrawal behaviour.
- **Composition:** Customers contain bank accounts, and bank accounts maintain transaction histories.

## Technologies Used
- Java
- IntelliJ IDEA
- Git and GitHub

## Project Structure
- `Bank.java` – Manages bank accounts and customers.
- `BankAccount.java` – Abstract parent class for bank accounts.
- `Customer.java` – Stores customer information and associated accounts.
- `SavingsAccount.java` – Implements savings account withdrawal behaviour.
- `CurrentAccount.java` – Implements current account withdrawal behaviour with an overdraft facility.
- `Transaction.java` – Stores transaction information.
- `Main.java` – Tests the banking system functionality.

## Author
Kululekani Mboyana
