package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CommonPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CommonPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void handleCookieBanner() {
        try {
            // 1. Locate shadow host
            List<WebElement> shadowHosts = driver.findElements(By.cssSelector("#gpc-banner-container"));
            if (shadowHosts.isEmpty()) {
                System.out.println("Cookie banner not present.");
                return;
            }

            WebElement shadowHost = shadowHosts.get(0);

            // 2. Get shadow root
            SearchContext shadowRoot = shadowHost.getShadowRoot();

            // 3. Locate the main div inside shadow root
            WebElement mainDiv = shadowRoot.findElement(By.cssSelector("div"));

            // 4. Find all button descendants
            List<WebElement> buttons = mainDiv.findElements(By.tagName("button"));

            // 5. Loop through buttons to find the one with text "Opt Out"
            for (WebElement button : buttons) {
                if (button.getText().trim().equalsIgnoreCase("Opt Out")) {
                    button.click();
                    System.out.println("Clicked the Opt Out button.");
                    return;
                }
            }

            System.out.println("Opt Out button not found inside banner.");

        } catch (Exception e) {
            System.out.println("Error handling cookie banner: " + e.getMessage());
        }
    }
}
//        try {
//            // Wait for the banner container to be present
//            WebElement bannerContainer = wait.until(
//                    ExpectedConditions.presenceOfElementLocated(By.id("gpc-banner-container"))
//            );
//
//            // Get the shadow root (SearchContext)
//            SearchContext shadowRoot = bannerContainer.getShadowRoot();
//            // Find all buttons inside shadow root
//            List<WebElement> buttons = shadowRoot.findElements(By.cssSelector("button"));
//
//            // Loop through buttons to find the one with text "Opt Out"
//            for (WebElement btn : buttons) {
//                if (btn.getText().trim().equalsIgnoreCase("Opt Out")) {
//                    wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
//                    System.out.println("Clicked on 'Opt Out' button successfully.");
//                    break;
//                }
//            }
//        } catch (Exception e) {
//            System.out.println("No cookie banner found or button not clickable.");
//            // optionally log the exception e.printStackTrace();
//        }
 //   }




