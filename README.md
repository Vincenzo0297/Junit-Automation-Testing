# Selenium JUnit Automation Testing

## 1. Project Overview

This project is a web automation testing framework developed using Selenium WebDriver, Java and JUnit. It is designed to automate web application functionalities, perform validations and generate detailed HTML test execution reports.

The project demonstrates browser automation, element interactions, assertion-based testing, exception handling, screenshot capture and test reporting.

## 2. Technologies and Tools

| Technology | Version | Purpose |
|---|---|---|
| Java OpenJDK | 27 | Programming language |
| Selenium WebDriver | 4.54.0 | Web automation |
| JUnit | 4.13.2 | Test execution and assertions |
| WebDriverManager | 5.6.3 | Browser driver management |
| ExtentReports | 5.1.2 | HTML test reporting |
| SLF4J | 2.0.10 | Logging |
| Apache Maven | Maven 3 | Dependency and build management |
| IntelliJ IDEA | Community Edition | Development environment |
| Brave Browser | Chromium-based | Browser test execution |
| Git / GitHub | — | Version control |

## 3. Framework Features

- Automated browser initialization and configuration.
- Automatic browser driver management using WebDriverManager.
- Web element identification and interaction using Selenium.
- Test execution using JUnit annotations.
- Assertion-based validation.
- Exception and failure handling.
- Screenshot capture for successful and failed tests.
- HTML test report generation using ExtentReports.
- Application logging using SLF4J.
- Automatic browser cleanup after test execution.
- Maven dependency management.

## 4. Project Structure

```text
JUnit-Automation-Testing/
├── src/
│   └── test/
│       └── java/
│           ├── MySeleniumJUnitProject00.java
│           └── MySeleniumJUnitProject01.java
├── target/
│   ├── test-classes/
│   └── reports/
│       └── index.html
├── .gitignore
├── pom.xml
└── README.md
```

| File / Directory | Description |
|---|---|
| src/test/java | Contains automation test classes |
| pom.xml | Maven dependencies and build configuration |
| target/test-classes | Compiled test classes |
| target/reports | Generated automation reports |
| index.html | ExtentReports HTML report |
| .gitignore | Defines files excluded from version control |
| README.md | Project documentation |

## 5. Automation Test Scenario

**Application Under Test:** https://getbootstrap.com/docs/5.3/examples/checkout/

**Test Scenario: Verify Checkout Form**

| Step | Test Action | Expected Result |
|---|---|---|
| 1 | Launch browser | Browser launches successfully |
| 2 | Navigate to checkout page | Checkout page is displayed |
| 3 | Enter first name | First name is populated |
| 4 | Enter last name | Last name is populated |
| 5 | Validate page title | Actual title matches expected title |
| 6 | Validate first name | Entered first name is correct |
| 7 | Validate last name | Entered last name is correct |
| 8 | Capture screenshot | Screenshot is attached to report |
| 9 | Close browser | Browser closes successfully |
| 10 | Generate report | HTML report is generated |

## 6. Test Execution Workflow

```mermaid
flowchart TD
    A[Start Test Execution] --> B[Initialize ExtentReports]
    B --> C[Configure WebDriverManager]
    C --> D[Launch Browser]
    D --> E[Execute Test Actions]
    E --> F[Perform Assertions]
    F --> G{Validation Successful?}
    G -->|Yes| H[Record Passed Result]
    G -->|No| I[Record Failed Result]
    H --> J[Capture Screenshot]
    I --> J
    J --> K[Close Browser]
    K --> L[Generate HTML Report]
    L --> M[End Test Execution]
```

## 7. JUnit Lifecycle

| Annotation | Description |
|---|---|
| @BeforeClass | Initializes ExtentReports before all tests |
| @Before | Initializes the browser before each test |
| @Test | Executes automation test actions and validations |
| @After | Closes the browser after each test |
| @AfterClass | Generates the final HTML report |

## 8. Prerequisites

- Java OpenJDK 27
- IntelliJ IDEA
- Apache Maven or IntelliJ bundled Maven
- Brave Browser
- Git

## 9. Installation and Configuration

### Step 1: Clone the Repository

```bash
git clone <repository-url>
```

### Step 2: Open the Project

Open the cloned project in IntelliJ IDEA.

### Step 3: Load Maven Dependencies

Reload the Maven project to download all required dependencies defined in `pom.xml`.

### Step 4: Configure the Java SDK

Navigate to **File → Project Structure → Project SDK** and select OpenJDK 27.

### Step 5: Configure the Browser

The framework uses Brave Browser through Selenium ChromeDriver.

```java
ChromeOptions options = new ChromeOptions();
options.setBinary(
    "C:/Program Files/BraveSoftware/Brave-Browser/Application/brave.exe"
);
driver = new ChromeDriver(options);
```

Update the browser executable path if Brave is installed in a different directory.

## 10. Running Automation Tests

### Method 1: IntelliJ IDEA

1. Navigate to `src/test/java`.
2. Select the automation test class.
3. Right-click the Java class.
4. Select Run.
5. Wait for the test execution to complete.

### Method 2: Maven

If Maven is configured in the system environment variables, execute:

```bash
mvn clean test -Dtest=MySeleniumJUnitProject00
```

Alternatively, execute the following goal using IntelliJ's bundled Maven:

```bash
clean test -Dtest=MySeleniumJUnitProject00
```

The test class is specified explicitly because the current class naming convention does not match Maven Surefire's default test discovery patterns.

## 11. Test Reporting

ExtentReports is integrated into the framework to generate HTML test execution reports.

The report includes test execution summary, passed and failed results, individual test steps, assertion results, execution duration, screenshot evidence, exception details and browser and environment information.

### Report Location

```text
target/reports/index.html
```

After test execution, open `index.html` in a web browser to view the automation report.

### Reporting Methods

| Method | Description |
|---|---|
| extent.createTest() | Creates a test report entry |
| test.info() | Records informational test steps |
| test.pass() | Records successful validations |
| test.fail() | Records failed validations |
| test.warning() | Records warning messages |
| extent.flush() | Writes test results to the HTML report |

## 12. Screenshot Implementation

Selenium TakesScreenshot is used to capture browser screenshots during test execution. Screenshots are converted into Base64 format and embedded directly into the ExtentReports HTML report. This provides visual evidence without requiring a separate screenshot directory.

## 13. Error Handling

The framework implements exception handling to record failures during automation execution. Failed assertions and runtime exceptions are recorded in ExtentReports and rethrown to ensure JUnit correctly identifies failed tests.

A null check is implemented during browser cleanup to prevent NullPointerException when browser initialization fails.

## 14. Best Practices

- Separate browser setup, test execution and cleanup.
- Validate actual results against expected results using assertions.
- Avoid unnecessary fixed waiting times.
- Implement explicit waits when required.
- Capture screenshots for test evidence.
- Maintain clear and meaningful test logs.
- Manage dependencies using Maven.
- Ensure browser resources are released after execution.
- Maintain source code using Git version control.

## 15. Future Enhancements

- Page Object Model (POM).
- Reusable BaseTest class.
- Centralized ExtentReports manager.
- Reusable screenshot utility.
- Explicit wait utilities.
- Data-driven testing.
- External test data management.
- Configuration properties.
- Cross-browser testing.
- Parallel test execution.
- Jenkins CI/CD integration.
- Docker integration.

## 16. Project Objectives

The objective of this project is to develop a structured, maintainable and reusable automation testing framework using Selenium WebDriver and JUnit while implementing reporting, logging and test evidence management.

The project also serves as a practical foundation for advanced automation framework development and CI/CD integration.
#   J u n i t - A u t o m a t i o n - T e s t i n g  
 