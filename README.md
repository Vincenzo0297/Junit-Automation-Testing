# Selenium JUnit Automation Testing

## 1. Project Overview

This project is a web automation testing framework developed using Selenium WebDriver, Java, JUnit and Maven. It automates web application workflows, performs assertion-based validations and generates HTML execution reports with screenshot evidence.

The framework separates test orchestration, business process methods and reusable Selenium helper methods to improve maintainability, readability and code reusability.

## 2. Technologies and Tools

| Technology | Version | Purpose |
|---|---|---|
| Java OpenJDK | 27 | Programming language |
| Selenium WebDriver | 4.54.0 | Browser automation |
| JUnit | 4.13.2 | Test execution and assertions |
| WebDriverManager | 5.6.3 | Browser driver management |
| ExtentReports | 5.1.2 | HTML reporting |
| SLF4J | 2.0.10 | Logging API |
| Apache Maven | Maven 3 | Dependency and build management |
| IntelliJ IDEA | Community Edition | Development environment |
| Brave Browser | Chromium-based | Browser execution |
| Git / GitHub | — | Version control |

Versions are based on the documented project configuration; refer to `pom.xml` for the actual dependency versions and compatibility requirements.

## 3. Framework Features

- Browser initialization, configuration and cleanup.
- Automatic driver management using WebDriverManager.
- JUnit lifecycle annotations and assertion-based testing.
- Modular business process methods and reusable Selenium functions.
- Explicit waits for element visibility and interactability.
- Optional fixed delays for local debugging and demonstrations.
- Exception propagation and failure reporting.
- Base64 screenshot evidence for successful and failed tests.
- HTML reporting using ExtentReports.
- Maven dependency management and Git version control.

## 4. Project Structure

```text
JUnit-Automation-Testing/
├── src/
│   └── test/
│       └── java/
│           ├── MySeleniumJUnitProject00.java
│           ├── MySeleniumJUnitProject01.java
│           └── Vuln_Banking_01.java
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
| `src/test/java` | Automation test classes |
| `pom.xml` | Maven dependencies and build configuration |
| `target/test-classes` | Compiled test classes |
| `target/reports` | Generated reports |
| `index.html` | ExtentReports HTML report |
| `.gitignore` | Files excluded from version control |
| `README.md` | Project documentation |

The tree illustrates the documented test classes and the new banking class; adjust paths if the banking test resides in a separate repository.

## 5. Automation Test Scenarios

### 5.1 Bootstrap Checkout Form

**Application:** https://getbootstrap.com/docs/5.3/examples/checkout/

| Step | Test action | Expected result |
|---|---|---|
| 1 | Launch browser | Browser launches successfully |
| 2 | Navigate to checkout page | Checkout page is displayed |
| 3 | Enter first name | First name is populated |
| 4 | Enter last name | Last name is populated |
| 5 | Validate page title | Title matches expected title |
| 6 | Validate first name | Entered first name matches expected value |
| 7 | Validate last name | Entered last name matches expected value |
| 8 | Capture screenshot | Screenshot is attached to report |
| 9 | Close browser | Browser closes successfully |
| 10 | Generate report | HTML report is generated |

### 5.2 Vuln Banking

**Application:** https://vulnbank.org/login

| Step | Test action | Expected result |
|---|---|---|
| 1 | Navigate to login page | Login page is displayed |
| 2 | Register a test user (optional) | Registration is submitted |
| 3 | Enter credentials and log in | Dashboard becomes available |
| 4 | Dismiss welcome pop-up | Pop-up closes if present |
| 5 | Validate account number | Displayed account number contains digits only |
| 6 | Open virtual cards section | Virtual card form becomes available |
| 7 | Enter card limit of 50 | Limit is populated |
| 8 | Select USD | Currency is selected |
| 9 | Select Premium | Card type is selected |
| 10 | Submit and validate card creation | Planned; not yet implemented in the shared method |

Registration can be skipped when using an existing test account. The virtual card method currently fills the form; successful card creation is not yet verified. Use only authorized demo accounts and avoid real banking credentials.

## 6. Framework Architecture

```mermaid
graph TD
    A[JUnit Test Method] --> B[Business Process Methods]
    B --> C[Reusable Selenium Functions]
    C --> D[Selenium WebDriver]
    D --> E[Brave Browser]
    A --> F[ExtentReports]
    A --> G[Screenshot Evidence]
    G --> F
```

| Layer | Responsibility | Examples |
|---|---|---|
| Test orchestration | Controls workflow and failure reporting | `vuln_Banking_Process()` |
| Business process | Groups actions into application workflows | `LoginToUser()`, `createVirtualCards()` |
| Reusable functions | Performs individual browser actions | `enterText()`, `clickElement()` |
| Browser automation | Interacts with web elements | Selenium WebDriver |
| Reporting | Records outcomes and evidence | ExtentReports |

This is a modular structure within the current test class, not yet a full Page Object Model.

### Business Process Methods

| Method | Purpose |
|---|---|
| `NavigatetoVulnBankPage()` | Opens the banking login page |
| `RegistrationPage()` | Enters and submits registration details |
| `LoginToUser()` | Enters credentials and clicks login |
| `validationUserDetails()` | Validates the displayed account number |
| `createVirtualCards()` | Opens and fills the virtual card form |

### Reusable Functions

| Method | Purpose |
|---|---|
| `clickElement(String xpath)` | Waits for a visible, enabled element and clicks it |
| `enterText(String xpath, String value)` | Waits for an input, clears it and enters text |
| `selectDropDown(String xpath, String value)` | Selects visible text in a native HTML select element |
| `validationText(String xpath, String expectedValue)` | Reads visible text and validates it against a regular expression |
| `handlePopUp()` | Dismisses the welcome pop-up |
| `captureScreenshot(String description)` | Attaches browser screenshot evidence to the report |

Example:

```java
public void clickElement(String xpath) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
    element.click();
}
```

Business methods can call this helper without repeating the wait and click logic.

## 7. JUnit Lifecycle and Annotations

JUnit 4 annotations define when setup, test and cleanup methods execute. JUnit invokes these methods automatically; they do not need to be called manually from the test.

| Annotation | Execution frequency | Purpose in this framework |
|---|---|---|
| `@BeforeClass` | Once before all tests in the class | Initialize ExtentReports |
| `@Before` | Before every test method | Create report entry and initialize browser |
| `@Test` | Once per selected test method | Execute actions and assertions |
| `@After` | After every test method | Quit browser and release resources |
| `@AfterClass` | Once after all tests in the class | Flush the final HTML report |

### @BeforeClass — Class-level setup

Runs once before the test methods. In JUnit 4, this method must be public, static, void and take no arguments. It is suitable for resources shared by the entire class.

```java
@BeforeClass
public static void setUpReport() {
    ExtentSparkReporter spark = new ExtentSparkReporter("target/reports/index.html");
    extent = new ExtentReports();
    extent.attachReporter(spark);
}
```

### @Before — Test-level setup

Runs before each `@Test`. It prepares a fresh browser session and a separate report entry, helping isolate test executions.

```java
@Before
public void setUp() {
    test = extent.createTest("Vuln Banking Test");
    WebDriverManager.chromedriver().setup();
    ChromeOptions options = new ChromeOptions();
    options.setBinary("C:/Program Files/BraveSoftware/Brave-Browser/Application/brave.exe");
    driver = new ChromeDriver(options);
    driver.manage().window().maximize();
}
```

### @Test — Test execution

Identifies a method as a JUnit test. The method executes the business workflow and assertions. An uncaught exception or failed assertion causes the test to fail.

```java
@Test
public void vuln_Banking_Process() {
    try {
        NavigatetoVulnBankPage();
        // RegistrationPage(); // Enable when a new account is required.
        LoginToUser();
        handlePopUp();
        validationUserDetails();
        captureScreenshot("Vuln Test Validation");
    } catch (AssertionError | RuntimeException e) {
        test.fail(e);
        captureScreenshot("Test Failure");
        throw e;
    }
}
```

### @After — Test-level cleanup

Runs after each test, including failed tests. It closes the browser session. A null check protects cleanup when driver initialization fails.

```java
@After
public void tearDown() {
    if (driver != null) {
        driver.quit();
    }
}
```

### @AfterClass — Class-level cleanup

Runs once after all tests in the class. It must be public, static, void and take no arguments in JUnit 4. Flushing ExtentReports writes accumulated results to the HTML report.

```java
@AfterClass
public static void generateReport() {
    if (extent != null) {
        extent.flush();
    }
}
```

The examples illustrate lifecycle responsibilities; they are not a replacement for the full test class and its existing logging/configuration.

### Lifecycle Execution Order

```mermaid
graph TD
    A[BeforeClass: Initialize report] --> B[Before: Set up browser for Test 1]
    B --> C[Test 1: Execute actions and assertions]
    C --> D[After: Quit browser]
    D --> E[Before: Set up browser for Test 2]
    E --> F[Test 2: Execute actions and assertions]
    F --> G[After: Quit browser]
    G --> H[AfterClass: Flush report]
```

For two test methods, `@BeforeClass` and `@AfterClass` run once each, while `@Before` and `@After` run twice each. The diagram illustrates lifecycle frequency, not a guaranteed ordering of named test methods.

## 8. Test Execution Workflow

```mermaid
graph TD
    A[Start Test Execution] --> B[Initialize ExtentReports]
    B --> C[Configure Driver and Launch Browser]
    C --> D[Execute Business Process Methods]
    D --> E[Perform Assertions]
    E --> F{Test Successful?}
    F -->|Yes| G[Record Successful Result]
    F -->|No| H[Record Failure and Rethrow]
    G --> I[Capture Screenshot Evidence]
    H --> I
    I --> J[Close Browser]
    J --> K[Flush HTML Report]
    K --> L[End Test Execution]
```

The failure path includes exceptions as well as assertion failures. Screenshot capture is best-effort when a browser session is available.

## 9. Synchronisation and Waits

### Explicit Wait — WebDriverWait

Waits until a specified condition is satisfied or the timeout expires. A ten-second timeout does not mean Selenium always waits ten seconds.

```java
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
WebElement element = wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
```

| Condition | Purpose |
|---|---|
| `elementToBeClickable()` | Waits until an element is visible and enabled |
| `visibilityOfElementLocated()` | Waits until an element is present and visible |
| `presenceOfElementLocated()` | Waits until an element exists in the DOM |
| `invisibilityOfElementLocated()` | Waits until an element is hidden or absent |

A clickable condition does not guarantee that an overlay cannot intercept a click. Wait for the relevant page state when necessary.

### Fixed Wait — Thread.sleep()

Pauses the current thread for a fixed duration, regardless of application readiness. It is useful for visual demonstrations but should not be used as the primary synchronisation mechanism.

```java
// Optional helper for local visual observation.
public void timer(long milliseconds) {
    try {
        Thread.sleep(milliseconds);
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new RuntimeException(e);
    }
}
```

| WebDriverWait | Thread.sleep() |
|---|---|
| Conditional wait | Fixed delay |
| Proceeds when condition is met | Waits for the specified duration |
| Throws TimeoutException when condition is unmet | Does not check application readiness |
| Preferred for automation and CI/CD | Optional for debugging and demonstrations |

The current reusable functions use explicit waits. A fixed timer can optionally be added for visual observation and disabled during automated regression or CI/CD execution.

## 10. Prerequisites

- Java OpenJDK 27 (as documented in the project configuration).
- IntelliJ IDEA or another Java IDE.
- Apache Maven or IntelliJ bundled Maven.
- Brave Browser.
- Git.
- Network access to download dependencies and access the demo applications.

## 11. Installation and Configuration

### Step 1: Clone the Repository

```bash
git clone <repository-url>
```

### Step 2: Open the Project

Open the cloned project in IntelliJ IDEA.

### Step 3: Load Maven Dependencies

Reload the Maven project to download dependencies defined in `pom.xml`.

### Step 4: Configure the Java SDK

Navigate to **File → Project Structure → Project SDK** and select the configured OpenJDK version. Ensure Maven uses a compatible JDK.

### Step 5: Configure the Browser

```java
WebDriverManager.chromedriver().setup();
ChromeOptions options = new ChromeOptions();
options.setBinary("C:/Program Files/BraveSoftware/Brave-Browser/Application/brave.exe");
driver = new ChromeDriver(options);
```

Update the executable path for your installation and ensure ChromeDriver is compatible with Brave's Chromium version.

## 12. Running Automation Tests

### Method 1: IntelliJ IDEA

1. Navigate to `src/test/java`.
2. Select the automation test class.
3. Right-click and select **Run**.
4. Wait for execution to complete and inspect the report.

### Method 2: Maven

Run the checkout test:

```bash
mvn clean test -Dtest=MySeleniumJUnitProject00
```

Run the banking test:

```bash
mvn clean test -Dtest=Vuln_Banking_01
```

Alternatively, use IntelliJ's bundled Maven with the goal `clean test -Dtest=Vuln_Banking_01`.

The class is specified explicitly because these class names do not match Maven Surefire's default discovery patterns. Running `clean` removes previous generated output in `target`.

## 13. Test Reporting

ExtentReports generates HTML execution reports containing recorded test results, validation messages, execution duration, screenshot evidence and exception details. Browser and environment information can be included through report configuration. Individual actions appear in the report only when explicitly logged.

**Report location:** `target/reports/index.html`

Open the generated file in a browser after execution.

| Method | Description |
|---|---|
| `extent.createTest()` | Creates a test report entry |
| `test.info()` | Records informational steps |
| `test.pass()` | Records successful validations |
| `test.fail()` | Records failures |
| `test.warning()` | Records warnings |
| `extent.flush()` | Writes report results to disk |

When multiple classes write to the same report path, later executions may overwrite earlier reports. A shared report manager or unique report names can address this in future.

## 14. Screenshot Implementation

Selenium `TakesScreenshot` captures browser screenshots. Base64 screenshots are embedded directly into the HTML report, avoiding a separate screenshot directory.

```java
String screenshot = ((TakesScreenshot) driver)
        .getScreenshotAs(OutputType.BASE64);
test.info(description,
        MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());
```

Capture evidence after successful validations and when failures occur, before closing the browser. Screenshot errors should be handled without masking the original test failure.

## 15. Assertions and Error Handling

### Assertion-based Validation

```java
public void validationText(String xpath, String expectedValue) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    String validateDetails = wait.until(ExpectedConditions
            .visibilityOfElementLocated(By.xpath(xpath))).getText().trim();
    Assert.assertTrue("Validation failed: " + validateDetails,
            validateDetails.matches(expectedValue));
    test.pass("Validation successful: " + validateDetails);
}
```

For example, `validationText(xpath, "\\d+")` checks that the entire displayed value consists of one or more digits. It does not verify account ownership or a specific account number.

### Exception Propagation

Reusable functions allow Selenium exceptions to propagate to business methods and the main test. Business methods may log and rethrow runtime exceptions; the main test catches both runtime exceptions and assertion errors to record failures and capture evidence.

| Exception | Meaning |
|---|---|
| `TimeoutException` | An explicit wait condition was not met |
| `NoSuchElementException` | An element could not be located |
| `ElementClickInterceptedException` | Another element prevented the click |
| `AssertionError` | Actual result did not satisfy the assertion |
| `InterruptedException` | A sleeping or waiting thread was interrupted |

Rethrow failures after reporting so JUnit correctly marks the test as failed. Avoid swallowing exceptions or duplicating unnecessary catch blocks.

The current `handlePopUp()` requires the pop-up to appear within ten seconds. If the pop-up is optional, catch `TimeoutException` specifically and record that it was absent; other failures should still propagate.

## 16. Best Practices

- Separate setup, test orchestration, business workflows and cleanup.
- Reuse Selenium helper methods instead of duplicating element interactions.
- Prefer explicit waits over fixed delays.
- Prefer stable IDs or relative locators over fragile absolute XPath expressions.
- Validate expected application outcomes using assertions.
- Keep test logs meaningful and capture evidence before browser cleanup.
- Avoid hardcoding real credentials; use environment variables or external test data.
- Use only authorized test environments and synthetic data.
- Manage dependencies with Maven and source code with Git.
- Exclude generated output and sensitive configuration from version control.

## 17. Future Enhancements

- Complete virtual card submission and success validation.
- Page Object Model (POM).
- Reusable BaseTest class and separate utility classes.
- Centralized ExtentReports manager and reusable screenshot utility across classes.
- Shared explicit wait configuration and configurable demonstration delays.
- Data-driven testing and external test data management.
- Configuration properties and environment-based credentials.
- Cross-browser and parallel test execution.
- Jenkins CI/CD integration.
- Docker integration.

## 18. Project Objectives

Develop a structured, maintainable and reusable Selenium WebDriver and JUnit automation framework while implementing browser synchronisation, modular workflows, reporting, exception handling and test evidence management.

The project serves as a practical foundation for advanced QA automation framework development and future CI/CD integration.
