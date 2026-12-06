import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.junit.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.Assert.*;

public class MySeleniumJUnitProject00 {

    private WebDriver driver;
    private static ExtentReports extent;
    private ExtentTest test;

    // Initialize ExtentReports
    @BeforeClass
    public static void setUpReport() {

        ExtentSparkReporter spark = new ExtentSparkReporter("target/reports/index.html");

        spark.config().setDocumentTitle("Automation Report");
        spark.config().setReportName("JUnit Automation Testing");

        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Framework", "Selenium + JUnit");
        extent.setSystemInfo("Browser", "Brave");
        extent.setSystemInfo("OS", "Windows 11");
        extent.setSystemInfo("Java", System.getProperty("java.version"));
    }

    // Initialize browser
    @Before
    public void setUp() {

        test = extent.createTest("Verify Checkout Form");

        try {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.setBinary("C:/Program Files/BraveSoftware/Brave-Browser/Application/brave.exe");

            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
            test.info("Browser launched successfully");

        } catch (RuntimeException e) {
            test.fail(e);
            throw e;
        }
    }

    // Execute automation test
    @Test
    public void testFormFilling() {

        try {
            // Navigate to website
            driver.get(
                    "https://getbootstrap.com/docs/5.3/examples/checkout/"
            );

            test.info("Navigate to checkout page");
            // Enter first name
            driver.findElement(By.id("firstName")).sendKeys("John");
            test.info("Enter first name: John");

            // Enter last name
            driver.findElement(By.id("lastName")).sendKeys("Doe");
            test.info("Enter last name: Doe");

            // Validate page title
            assertEquals("Checkout example · Bootstrap v5.3", driver.getTitle());
            test.pass("Page title validated successfully");
            // Validate first name
            assertEquals(
                    "John",
                    driver.findElement(By.id("firstName"))
                            .getAttribute("value")
            );

            test.pass("First name validated successfully");

            // Validate last name
            assertEquals("Doe", driver.findElement(By.id("lastName")).getAttribute("value"));

            test.pass("Last name validated successfully");

            // Capture successful test evidence
            captureScreenshot("Checkout form validation");
            test.pass("Automation test completed successfully");

        } catch (AssertionError | RuntimeException e) {
            test.fail(e);
            captureScreenshot("Test failure evidence");
            throw e;
        }
    }

    // Capture screenshot
    public void captureScreenshot(String description) {

        if (driver != null) {
            try {
                String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                test.info(description, MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());

            } catch (Exception e) {
                test.warning("Unable to capture screenshot: " + e.getMessage());
            }
        }
    }

    // Close browser
    @After
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
                test.info("Browser closed successfully");
            } catch (RuntimeException e) {
                test.fail(e);
                throw e;
            }
        }
    }

    // Generate HTML report
    @AfterClass
    public static void generateReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("Report generated: target/reports/index.html");
        }
    }
}
