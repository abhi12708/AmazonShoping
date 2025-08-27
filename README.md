# Amazon Hybrid Automation Framework

This project implements a Hybrid Framework (Data Driven + Page Object Model) for Amazon.in automation using Java, Selenium, Maven, and TestNG.

## Structure
- `src/main/java/pages`: Page Object classes
- `src/main/java/locators`: Element locators
- `src/main/java/utils`: Utilities (Excel, screenshots, etc.)
- `src/test/java/tests`: TestNG test cases
- `testdata`: Excel files for data-driven testing

## Features
- Data-driven testing with Excel integration
- Page Object Model for maintainability
- Screenshot capture for failed test cases
- Skipping failed test cases and printing failure reasons
- TestNG reports for execution results
- Iterates tests until all pass

## Getting Started
1. Install Java, Maven, and ChromeDriver
2. Run `mvn clean test` to execute tests

## Author
Automation Tester (Java + Selenium)
