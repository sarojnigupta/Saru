# Selenium POM Automation Framework

A professional-grade automation framework built using Java and Selenium WebDriver, following the Page Object Model (POM) design pattern.

## 🚀 Project Overview
This project automates the login flow of the SauceDemo website. It is designed to be scalable, maintainable, and stable by using explicit waits and a clean separation of concerns.

## 🛠️ Tech Stack
* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Design Pattern:** Page Object Model (POM)
* **Build Tool:** Maven
* **Wait Strategy:** Explicit Waits (WebDriverWait)

## 📁 Project Structure
* `src/main/java/base`: Contains driver initialization and browser configuration.
* `src/main/java/pages`: Contains locators and actions for each web page.
* `src/main/java/utils`: Contains reusable utility classes (e.g., WaitUtils).
* `src/test/java/tests`: Contains the actual test execution logic.

## ⚙️ Key Features
* **Chrome Options:** Configured to disable password popups and run in incognito mode.
* **Wait Utility:** Centralized explicit waits to handle dynamic elements and avoid `Thread.sleep()`.
* **Clean Code:** No hardcoded locators inside test methods.

## 👨‍💻 How to Run
1. Clone the repository.
2. Open in IntelliJ IDEA.
3. Run `LoginTest.java`.

---
*Created by Sarojni Gupta*
