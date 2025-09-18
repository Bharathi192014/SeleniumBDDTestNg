package stepDefinitions;

import base.BaseTest;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;
import utils.ExtentManager;
import com.aventstack.extentreports.Status;

public class Hooks {

    private BaseTest baseTest;
//    private WebDriver driver;
//    private SoftAssert softAssert;

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static ThreadLocal<SoftAssert> softAssert = new ThreadLocal<>();


    // Constructor for dependency injection
    public Hooks(BaseTest baseTest) {
        this.baseTest = baseTest;
    }

    @BeforeAll
    public static void beforeAll() {
        ExtentManager.initReports();
    }

    @Before
    public void setUp(Scenario scenario) {
        driver.set(baseTest.initializeDriver());
        softAssert.set(new SoftAssert());
//        driver = baseTest.initializeDriver();
//
//        // Initialize SoftAssert for each scenario
//        softAssert = new SoftAssert();

        // Create Extent test for scenario
        ExtentManager.createTest(scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            boolean failed = false;

            // First check SoftAssert failures
            try {
                if (softAssert != null) {
                    //softAssert.assertAll();
                    softAssert.get().assertAll();
                }
            } catch (AssertionError ae) {
                failed = true;

                // Attach screenshot for SoftAssert failure
                String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                ExtentManager.getTest().log(
                        Status.FAIL,
                        "Soft assertion failed: " + ae.getMessage(),
                        com.aventstack.extentreports.MediaEntityBuilder
                                .createScreenCaptureFromBase64String(base64Screenshot)
                                .build()
                );

                // Attach to Cucumber report as well
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "SoftAssert Failure Screenshot");

                // Mark scenario as failed in Cucumber
                scenario.log("Soft assertion failed: " + ae.getMessage());
            }

            // Then check Cucumber scenario failure
            if (scenario.isFailed() || failed) {
                String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                ExtentManager.getTest().log(
                        Status.FAIL,
                        "Scenario failed: " + scenario.getName(),
                        com.aventstack.extentreports.MediaEntityBuilder
                                .createScreenCaptureFromBase64String(base64Screenshot)
                                .build()
                );
            } else {
                ExtentManager.getTest().log(Status.PASS, "Scenario passed: " + scenario.getName());
            }

        } finally {
            // Quit driver
            if (driver != null) {
                baseTest.quitDriver();
            }
        }
    }

    @AfterAll
    public static void afterAll() {
        ExtentManager.flushReports();
    }

    // Getter for WebDriver
    public WebDriver getDriver() {
       // return driver;
        return driver.get();
    }

    // Getter for SoftAssert so steps can access it
    public SoftAssert getSoftAssert() {
       // return softAssert;
        return softAssert.get();
    }
}
