package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.PdfPage;
import utils.ScreenshotUtils;
import utils.WaitUtils;
import utils.ExtentManager;
import com.aventstack.extentreports.Status;
import java.util.List;
import utils.ExcelReader;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import java.time.Duration;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private PdfPage pdfPage;
    private Hooks hooks;

    // Constructor injection
    public LoginSteps(Hooks hooks) {
        this.hooks = hooks;
        this.driver = hooks.getDriver();
    }

    @Given("I login to myAT&T")
    public void i_login_to_att() {
        loginPage = new LoginPage(driver);
        loginPage.openHomePage();
        WaitUtils.sleep(3);

        String screenshotPath = ScreenshotUtils.takeScreenshot(driver, "AT&T Login page success");
        ExtentManager.getTest().log(Status.PASS, "Landed on AT&T")
                .addScreenCaptureFromPath(screenshotPath);
    }

    @When("I click on See Offer Details")
    public void i_click_on_offer_link() {
        loginPage.clickSeeOfferDetails();
        ExtentManager.getTest().log(Status.PASS, "offerDetails clicked");
    }

    @Then("the offer popup should display header {string}")
    public void the_offer_popup_should_display_header(String expectedHeader) {
        String actualHeader = loginPage.getPopupHeader();
        hooks.getSoftAssert().assertEquals(actualHeader, expectedHeader, "Header text mismatch!");
        ExtentManager.getTest().log(Status.PASS, "Header text validated");
    }

    @And("user click on AdditionalInfoTerms and verify header {string} in new window")
    public void click_AdditionalInfo(String expectedHeader) {
        String parentWindow = driver.getWindowHandle();
        loginPage.clickAdditionalInfoLinks();

        String actualHeader = loginPage.switchToNewWindowAndGetHeader(parentWindow);
        hooks.getSoftAssert().assertEquals(actualHeader, expectedHeader, "Header mismatch in new window");
        ExtentManager.getTest().log(Status.PASS, "Header text validated in new window");
        driver.close();
        driver.switchTo().window(parentWindow);
    }

    @When("I click on the pdf link")
    public void i_click_on_the_pdf_link() {
        pdfPage = new PdfPage(driver);
        pdfPage.openPdfPage();
        WaitUtils.sleep(2);
    }

    @Then("validate prices")
    public void validatePDFPrices() throws Exception {
        String page2Text = pdfPage.readPageText(2);
        hooks.getSoftAssert().assertTrue(page2Text.contains("$14"), "Tier 1 price missing");
        hooks.getSoftAssert().assertTrue(page2Text.contains("$14"), "Tier 2 price missing");
        ExtentManager.getTest().log(Status.PASS, "PDF page prices validated");
    }

    @Given("I open the login page")
    public void openLoginPage() {
        loginPage = new LoginPage(driver);
//        driver.manage().window().maximize();
//        driver.get("https://the-internet.herokuapp.com/login");  // sample demo URL
        loginPage.openLoginPage();
    }

    @When("I enter username and password from excel")
    public void     enterUsernamePasswordFromExcel() throws InterruptedException {
        List<String[]> users = ExcelReader.getUsers("src/test/resources/users.xlsx");

        for (String[] user : users) {
            String username = user[0];
            String password = user[1];

            loginPage.login(username, password);

            if (loginPage.isLoginSuccessful()) {
                System.out.println("Login successful for: " + username);
                loginPage.logout();
            } else {
                System.out.println(" Login failed for: " + username);
            }

            loginPage.openLoginPage();
            Thread.sleep(1000);
        }
    }

    @Then("I should see whether login was successful")
    public void verifyLoginOutcome() {
        driver.quit();
    }
}

