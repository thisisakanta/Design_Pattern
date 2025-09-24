# Design Pattern Implementations

This repository contains comprehensive implementations of various software design patterns using Java. Each project demonstrates specific design patterns with practical real-world applications.

## Project Overview

### 1. Banking System

**Design Patterns Implemented:** Inheritance, Polymorphism, Encapsulation

- **Location:** `Banking_System/`
- **Description:** A comprehensive banking system demonstrating object-oriented design principles
- **Key Components:**
  - **Account Management:** Base `Account` class with specialized account types
    - `SavingsAccount`: Standard savings account with interest calculations
    - `FixedDepositAccount`: Time-locked deposit accounts with higher interest rates
    - `StudentAccount`: Special account type for students with reduced fees
  - **Employee Hierarchy:** Role-based employee system
    - `Employee`: Base employee class
    - `Cashier`: Handles customer transactions
    - `Officer`: Mid-level management with additional privileges
    - `ManagingDirector`: Executive-level access and operations
  - **Bank Operations:** Central `Bank` class managing accounts and employees
  - **Application Layer:** `BankingSystem` main application class

### 2. Linux System and Imposter

**Design Patterns Implemented:** Decorator Pattern, Composite Pattern

- **Location:** `Linux_system_and_imposter/`
- **Problem 1 - Imposter System:**
  - `CrewMate`: Base crew member implementation
  - `Imposter`: Special crew member with different behaviors
  - `Passenger`: Base passenger class
  - `PassengerDecorator`: Decorator pattern implementation for adding features to passengers
- **Problem 2 - File System:**
  - `Component`: Abstract component for file system elements
  - `File`: Leaf component representing individual files
  - `Folder`: Composite component containing files and other folders
  - `Drive`: Root level storage component

### 3. Shake Shop

**Design Patterns Implemented:** Builder Pattern, Factory Pattern

- **Location:** `shake_shop/`
- **Description:** A shake ordering system demonstrating the Builder pattern for creating complex objects
- **Key Components:**
  - **Builder Pattern Implementation:**
    - `ShakeBuilder`: Abstract builder for creating shakes
    - `ChocolateShake`, `CoffeeShake`, `StrawberryShake`, `VanillaShake`: Concrete builders for specific shake types
    - `ZeroShake`: Special low-calorie shake builder
  - **Factory Pattern:**
    - `ShakeBuilderFactory`: Factory for creating appropriate shake builders
  - **Director Pattern:**
    - `Director`: Controls the construction process of shakes
  - **Product Classes:**
    - `Shake`: Final product with ingredients
    - `Ingredient`: Individual components of shakes
    - `OrderedShake`: Represents completed shake orders
  - **Application:** `ShakeShop` main application class

### 4. Stock Management System

**Design Patterns Implemented:** Observer Pattern, Thread Safety, Client-Server Architecture

- **Location:** `Stock/`
- **Description:** A multi-threaded stock management system with real-time updates
- **Key Components:**
  - **Observer Pattern:**
    - `Stock`: Subject that notifies observers of price changes
    - `Person`: Observer that reacts to stock price updates
    - `StockManager`: Manages multiple stocks and observers
  - **Multi-threading Implementation:**
    - `ReadThreadClient`: Handles read operations from client side
    - `WriteThreadClient`: Handles write operations from client side
    - `ReadThreadServer`: Server-side read thread management
    - `WriteThreadStockEditor`: Thread-safe stock editing operations
  - **Network Communication:**
    - `Client`: Client-side application for stock operations
    - `Server`: Server-side application managing stock data
  - **Data Management:**
    - `StockEditor`: Interface for editing stock information
    - `input.txt`: Configuration file for stock data

## Design Patterns Demonstrated

1. **Creational Patterns:**

   - **Builder Pattern** (Shake Shop): Constructs complex shake objects step by step
   - **Factory Pattern** (Shake Shop): Creates shake builders without specifying exact classes

2. **Structural Patterns:**

   - **Decorator Pattern** (Linux System): Adds new functionality to objects dynamically
   - **Composite Pattern** (Linux System): Treats individual objects and compositions uniformly

3. **Behavioral Patterns:**

   - **Observer Pattern** (Stock System): Defines one-to-many dependency between objects

4. **Object-Oriented Design Principles:**
   - **Inheritance** (Banking System): Employee and Account hierarchies
   - **Polymorphism** (All Projects): Method overriding and interface implementation
   - **Encapsulation** (All Projects): Data hiding and access control

## Technical Features

- **Multi-threading:** Implemented in Stock Management System for concurrent operations
- **File I/O:** Configuration and data persistence across projects
- **Network Programming:** Client-server architecture in Stock Management
- **Exception Handling:** Robust error handling across all implementations
- **Thread Safety:** Synchronized operations in multi-threaded components

## How to Run

Each project contains a main application class:

- Banking System: Run `BankingSystem.java`
- Linux System: Run respective `Main.java` files in problem directories
- Shake Shop: Run `ShakeShop.java`
- Stock System: Run `Server.java` first, then `Client.java`

## Learning Objectives

This repository demonstrates:

- Practical implementation of GOF (Gang of Four) design patterns
- Object-oriented programming principles in Java
- Multi-threaded application development
- Client-server architecture design
- Real-world application of software engineering principles
