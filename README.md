# Chapter 92: Remote Selenium 4 Smoke Tests with GitHub Actions

This project demonstrates how to run Selenium 4 smoke tests for Chapter 2 using GitHub Actions, Maven, and Java 17 on a Windows runner.

Project Objective
The objective is to establish a remote CI test runner that executes a basic regression of Selenium 4 (Ch02 smoke) on a remote Windows VM.

Scope
Provide a reusable baseline test framework that demonstrate cross-browser test execution on a remote Windows VM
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
URL used: 
    https://selenium.dev
    http://www.example.com
    http://the-internet.herokuapp.com/hovers
Browser Configuration:
    Chrome tests run in headless mode when `CI=true` (as in GitHub Actions) or when started with `-Dheadless=true`
    Otherwise, Chrome runs locally with its normal browser window. Selenium Manager locates the browser driver.
YAML: Java CI with Maven
permissions: write
on: push& pull branches [ "main" ]
runs-on: ubuntu-latest
steps: Set up JDK 17
       run: mvn clean test
       Generate Test Summary on Actions Page
POM: 
    java version 17        
    junit jupiter version 5.11.4
    junit vintage version 5.11.4
    junit platform version 1.11.4
    maven-compiler-plugin version 3.7.0    
    maven-surefire-plugin version 3.5.2>
    configuration include  **/*Test.java</include>
                  excludee **/MouseHovers_3_Test.java</exclude>
    selenium-java version 4.23.1
        selenium-java version 4.0.0 +4.33.0
        commons-io version 2.15.1
        org.junit.jupiter
            junit-jupiter-api
            junit-jupiter-engine
            junit.vintage
        org.junit.platform
            junit-platform-launcher
        org.hamcrest 2.2
            hamcrest-core 1.3
        org.projectlombok
            lombok 1.18.34
        org.slf4j</groupId>
            slf4j-api 2.0.13
        org.apache.httpcomponents
            httpclient 4.5.14
        org.apache.httpcomponents
            httpcore 4.4.16
        org.seleniumhq.selenium
            selenium-devtools-v126 4.24.0

        
        
#### See Project Files
README.md
    RESULT:
        Runtime Durations
