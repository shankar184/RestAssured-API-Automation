# 🚀 Reqres API Automation Framework

API automation framework built from scratch using **Java + REST Assured + TestNG**, with **Allure reports** and **JSON Schema validation**.  
The framework tests the public [Reqres API](https://reqres.in/) to demonstrate best practices for backend test automation.

---

## 📦 Tech Stack

- **Java 17**
- **REST Assured 5.x** – API testing library
- **TestNG** – test runner
- **Hamcrest** – fluent assertions
- **Allure Reports** – rich reporting
- **JSON Schema Validator** – contract testing

---

## 📂 Project Structure

├── pom.xml # Maven dependencies
├── testng.xml # TestNG suite runner
├── README.md # Project documentation
└── src
└── test
├── java
│ ├── base/ # Base test setup
│ ├── config/ # Config loader
│ ├── specs/ # Request/response specs
│ ├── pojo/ # Request/response POJOs
│ ├── tests/ # Test classes
│ └── utils/ # Helpers & data providers
└── resources
├── env.properties # Base URI, timeouts
└── schemas/ # JSON Schemas for validation
