# Chapter 92: Remote Selenium 4 Smoke Tests with GitHub Actions

This project demonstrates how to run Selenium 4 smoke tests for Chapter 2 using GitHub Actions, Maven, and Java 17 on a Windows runner

Project Objective
The objective is to establish a remote CI test runner that executes the Chapter 2 Selenium 4 smoke suite in a Windows environment

Scope
Provide a reusable baseline framework for future test automation chapters
Demonstrate cross-browser test execution on Windows.
Validate the latest stable Selenium 4 release.
    Verify core Selenium 4 features and interfaces.
    Execute smoke tests using a GitHub Actions YAML workflow.
Run tests on:
    A remote Windows virtual machine
    Java 17
    Maven with Selenium 4 dependencies
    Headless browser configurations
Run the tests against https://selenium.dev.

Validation Criteria
    The workflow executes successfully on GitHub Actions.
    Tests run unattended using Maven and Java 17.
    Selenium Manager locates the required browser drivers.
    Chrome, Edge, and Firefox tests run in headless mode.
    Test results are generated and available through the GitHub Actions workflow.

## CONVENTION
   Java Maven project  
   POM uses generic version for selenium-java i.e. <version>4.0.0+</version>
   System.setProperty not used (Selenium 4.23.1, includes Selenium Manager for automatic driver management)

### CONFIGURATION
YAML:
    Java17 
    Maven
    Test URL used: 
        https://selenium.dev
        http://www.example.com
        http://the-internet.herokuapp.com/hovers
    Browser Configuration:
        Chrome tests run in headless mode when `CI=true` (as in GitHub Actions) or when started with `-Dheadless=true`
        Otherwise, Chrome runs locally with its normal browser window. Selenium Manager locates the browser driver.
        
#### See Project Files
README.md
    RESULT:
        Runtime Durations
