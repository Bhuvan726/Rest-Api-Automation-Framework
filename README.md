# 🚀 REST API Automation Framework

![Java](https://img.shields.io/badge/Java-17+-blue?style=for-the-badge&logo=java)
![JUnit 5](https://img.shields.io/badge/JUnit-5-red?style=for-the-badge)
![RestAssured](https://img.shields.io/badge/RestAssured-API%20Testing-green?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven)
![Automation](https://img.shields.io/badge/Testing-Automation-orange?style=for-the-badge)
![CI/CD](https://img.shields.io/badge/CI/CD-GitHub%20Actions-black?style=for-the-badge&logo=githubactions)

A reusable REST API test automation framework built using Java, JUnit 5, and RestAssured.

This project simulates real-world QA automation practices including functional testing, regression testing, negative testing, and performance validation.

------------------------------------------------------------

## 📌 Project Overview

This framework validates REST-based backend systems by testing:

- HTTP status codes
- JSON response structure
- Required fields validation
- Negative scenarios (invalid inputs, wrong methods)
- Boundary testing
- Performance thresholds
- Full regression test execution

It is designed as an independent automation project that can test any REST API backend.

------------------------------------------------------------

## 🏗 Architecture

Automation Framework (Test Layer)
        ↓
System Under Test (Spring Boot Backend)
        ↓
Database (MySQL / Any Backend DB)

This separation mirrors real-world QA environments where automation suites test external backend systems.

------------------------------------------------------------

## ✅ Implemented Test Coverage

✔ Health endpoint validation  
✔ Functional API validation  
✔ Response structure verification  
✔ Negative testing (404, 405, 400 scenarios)  
✔ Boundary testing  
✔ Performance validation (<2–3s thresholds)  
✔ Regression suite execution  

Total automated tests: 17+

------------------------------------------------------------

## 🛠 Tech Stack

- Java
- JUnit 5
- RestAssured
- Maven
- Hamcrest
- GitHub Actions (CI/CD Ready)

------------------------------------------------------------

## 📂 Project Structure

src/test/java  
 ├── base  
 │    └── BaseTest.java  
 ├── tests  
 │    ├── HealthApiTest.java  
 │    ├── AnalyticsSummaryTest.java  
 │    ├── TopCustomersApiTest.java  
 │    ├── DateRangeApiTest.java  
 │    ├── ProcessApiTest.java  
 │    └── NegativeApiTest.java  

------------------------------------------------------------

## ▶️ How to Run

1. Start your backend application (example: Spring Boot app running on port 8080).

2. Update base configuration if needed inside:

BaseTest.java

Example:
RestAssured.baseURI = "http://localhost";
RestAssured.port = 8080;

3. Run the test suite:

In Eclipse:
Right click project → Run As → JUnit Test

OR using Maven:
mvn clean test

------------------------------------------------------------

## 🔁 How To Reuse This Framework For Other Projects

This framework is fully reusable for any REST API project.

To use it with another backend:

1. Change the base URI and port in BaseTest.java.
2. Create new test classes for new endpoints.
3. Add functional, negative, and regression tests.
4. Execute the full test suite.

It can validate:
- E-commerce APIs
- Authentication services
- Microservices architectures
- A/B testing systems
- Analytics platforms
- Cloud-based APIs

------------------------------------------------------------

## 🧠 Real-World Relevance

This framework reflects how QA teams automate API validation in production environments:

- Detect failures early
- Validate business logic
- Ensure regression safety
- Support CI/CD pipelines
- Improve software reliability

Built as a real-world QA automation simulation project using Java and RestAssured.
