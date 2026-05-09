# Banking System 🏦

A robust, console-based **Banking Management System** developed in **Java** using **JDBC** and **MySQL**. This project demonstrates a clean modular architecture, secure database interactions, and professional error handling—ideal for an entry-level Java Developer portfolio.

## 🚀 Features

* **Customer Onboarding:** Create new customer profiles and link them to unique bank accounts.


* **Secure Transactions:** Perform deposits, withdrawals, and fund transfers with ACID compliance using JDBC Transaction Management.


* **Balance Management:** Real-time account balance tracking.


* **Transaction Logs:** Automatically records every financial activity in a dedicated transaction table for auditing.


* **Custom Exceptions:** Includes specialized error handling for scenarios like "Insufficient Balance" or "Invalid Account".



## 🛠️ Tech Stack

* **Language:** Java 17


* **Database:** MySQL 8.0


* **Build Tool:** Maven


* **Database Connectivity:** JDBC (Java Database Connectivity)



## 📁 Project Structure

The project follows a **Modular Layered Architecture** to ensure high maintainability:

* `com.banking.main`: Application entry point and menu logic.


* `com.banking.dao`: Data Access Object layer for SQL interactions.


* `com.banking.model`: POJO classes representing the data entities.


* `com.banking.util`: Database connection utilities and configuration.


* `com.banking.exception`: Custom business-logic exceptions.



## ⚙️ Setup and Installation

### 1. Prerequisites

* Java JDK 17 or higher
* MySQL Server
* An IDE (VS Code, IntelliJ, or Eclipse)

### 2. Database Configuration

1. Open MySQL Workbench.
2. Execute the script found in `src/main/resources/schema.sql` to set up the database and tables.


3. Open `src/main/java/com/banking/util/DBUtil.java` and update your MySQL `USER` and `PASS`.



### 3. Running the Project

1. Navigate to the project root folder.
2. Build the project using Maven:
```bash
mvn clean install

```


3. Run the application:

```bash
   java -cp target/BankingSystem-1.0-SNAPSHOT.jar com.banking.main.BankingApp

```

*(Or simply run the `main` method in `BankingApp.java` from your IDE.)*

## 📊 Database Schema

The system utilizes three relational tables:

* **Customers:** Stores personal details (Name, Email, Phone).


* **Accounts:** Stores account numbers, types, and current balances.


* **Transactions:** Stores history of all deposits, withdrawals, and transfers.



## 🔮 Future Enhancements

* Add **User Authentication** (Login/Password).
* Implement **Account Statements** export to PDF.
* Develop a **GUI or Web Interface** using React or Spring Boot.

---


