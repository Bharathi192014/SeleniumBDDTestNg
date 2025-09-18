package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;

    // Locators
    private String seeOfferDetails = "//div[@data-testid='flex-card-panel-layout'][1]/div/div/div/div/p/following-sibling::div/button";
    private String popupHeader = "//div[@class='collapsibleSection']/span/p";
    private String additionalTerms = "//summary";
    private String limitations = "//strong[contains(text(),'Limitations')]";
    private String serviceAgreementLink = "//a[contains(text(),'att.com/consumerserviceagreement')]";
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private CommonPage commonPage;
    private By logoutButton = By.cssSelector("a.button.secondary.radius");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.commonPage = new CommonPage(driver);
    }

    public void openHomePage() {
        driver.get("https://www.att.com");
        CommonPage commonPage = new CommonPage(driver);
        commonPage.handleCookieBanner();
    }

    public void clickSeeOfferDetails() {
        CommonPage commonPage = new CommonPage(driver);
        commonPage.handleCookieBanner();
        driver.findElement(By.xpath(seeOfferDetails)).click();
    }

    public String getPopupHeader() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement modal = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//div[@class='overflow-y-auto duc-modal-content-wrapper']")));
        return modal.findElement(By.xpath(popupHeader)).getText();
    }

    public void clickAdditionalInfoLinks() {
        driver.findElement(By.xpath(additionalTerms)).click();
        driver.findElement(By.xpath(limitations)).click();
        driver.findElement(By.xpath(serviceAgreementLink)).click();
    }
    public void openLoginPage() {
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    public void login(String username, String password) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginBtn.click();
    }

    public boolean isLoginSuccessful() {
        return driver.getCurrentUrl().contains("/secure");
    }
    public void logout() {
        if(driver.findElements(logoutButton).size() > 0){
            driver.findElement(logoutButton).click();
        }
    }

    public String switchToNewWindowAndGetHeader(String parentWindow) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(d -> driver.getWindowHandles().size() > 1);

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1")));
        return header.getText();
    }
}
