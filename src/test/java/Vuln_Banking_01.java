import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Vuln_Banking_01 {
    private WebDriver driver;
    private static ExtentReports extent;
    private ExtentTest test;

    // ==================== Reusable Functions ====================

    public void timer(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    public void handlePopUp() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Got it']"))).click();
        timer(4000);
    }

    public void clickElement(String xpath) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        element.click();
        timer(4000);
    }

    public void enterText(String xpath, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        element.clear();
        element.sendKeys(value);
        timer(4000);
    }

    public void selectDropDown(String xpath, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        Select selectDropDown = new Select(element);
        selectDropDown.selectByVisibleText(value);
        timer(4000);
    }

    public void validationText(String xpath, String expectedValue) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String validateDetails = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText().trim();
        Assert.assertTrue("Validation failed: " + validateDetails, validateDetails.matches(expectedValue));
        test.pass("Validation successful: " + validateDetails);
        timer(4000);
    }

    // ==================== Initialize ExtentReports ====================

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

    // ==================== Initialize Browser ====================

    @Before
    public void setUp() {
        test = extent.createTest("Vuln Banking Test");
        try {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.setBinary("C:/Program Files/BraveSoftware/Brave-Browser/Application/brave.exe");
            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
        } catch (RuntimeException e) {
            test.fail(e);
            throw e;
        }
    }

    // ==================== Execute Automation Test ====================

    @Test
    public void vuln_Banking_Process() {
        try {
            // Insert functions
            NavigatetoVulnBankPage();
            //RegistrationPage();
            LoginToUser();
            handlePopUp();
            validationUserDetails();
            createVirtualCards();


            captureScreenshot("Vuln Test Validation");  // Capture successful test evidence
        } catch (AssertionError | RuntimeException e) {
            test.fail(e);
            captureScreenshot("Test failure evidence");
            throw e;
        }
    }

    // ==================== Business Process Methods ====================

    public void NavigatetoVulnBankPage() {
        try {
            driver.get("https://vulnbank.org/login");
        } catch (RuntimeException e) {
            e.printStackTrace();
            throw e;
        }
    }

    // Navigate to Registration Page
    public void RegistrationPage() {
        try {
            clickElement("/html/body/div[2]/div/div[2]/a[1]"); // Click registration link
            enterText("//*[@id=\"username\"]", "Admin321");
            enterText("//*[@id=\"password\"]", "Admin123");
            clickElement("//*[@id=\"registerForm\"]/button");
        } catch (RuntimeException e) {
            e.printStackTrace();
            throw e;
        }
    }

    // Navigate to Login Page
    public void LoginToUser() {
        try {
            enterText("//*[@id=\"username\"]", "Admin321");
            enterText("//*[@id=\"password\"]", "Admin123");
            clickElement("//*[@id=\"loginForm\"]/button");
        } catch (RuntimeException e) {
            e.printStackTrace();
            throw e;
        }
    }

    // Validate User Details
    public void validationUserDetails() {
        try {
            validationText("//div[contains(@class, \"account-card-number\")]/span", "\\d+");
        } catch (RuntimeException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public void createVirtualCards() {
        try {
            clickElement("//*[@id=\"main-content\"]/div[3]/div[3]");
            clickElement("//*[@id=\"virtual-cards\"]/div[1]/button");
            enterText("//*[@id=\"card_limit\"]", "50");
            selectDropDown("//*[@id=\"card_currency\"]", "USD");
            selectDropDown("//*[@id=\"card_type\"]", "Premium");
        } catch (RuntimeException e) {
            e.printStackTrace();
            throw e;
        }
    }

    // ==================== Capture Screenshot ====================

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

    // ==================== Close Browser ====================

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

    // ==================== Generate HTML Report ====================

    @AfterClass
    public static void generateReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("Report generated: target/reports/index.html");
        }
    }
}
