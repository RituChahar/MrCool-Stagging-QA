// ========== HomePage.java ==========
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // ✅ Locators (All grouped together)
    private By cookiePopup = By.xpath("//div[@class='mst-gdpr__cookie-bar']");
    private By agreeAllBtn = By.xpath("//button[text()='Agree All']");
    private By countryDropdown = By.id("countrySelect");
    private By closePopupBtn = By.cssSelector("a.z-close");
    private By countryIcon = By.cssSelector("img[alt^='duty and tax information for']");
    private By bannerDateText = By.xpath("//div[contains(@class,'mesg-top')]//p");

    // ✅ Constructor
    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // ✅ Accept cookies if visible
    public void acceptCookies() {
        List<WebElement> popup = driver.findElements(cookiePopup);
        if (popup.size() > 0 && popup.get(0).isDisplayed()) {
            driver.findElement(agreeAllBtn).click();
        }
    }

    // ✅ Handle country popup
    public void handleCountryPopup(String countryName) {
        try {
            List<WebElement> popup = driver.findElements(countryDropdown);

            if (popup.size() > 0 && popup.get(0).isDisplayed()) {
                System.out.println("Country popup is open - selecting country...");

                // Select country
                Select sel = new Select(driver.findElement(countryDropdown));
                sel.selectByVisibleText(countryName);

                // Wait for close button and click it
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(closePopupBtn));
                closeBtn.click();

                // Ensure popup disappears
                wait.until(ExpectedConditions.invisibilityOfElementLocated(countryDropdown));
                wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                System.out.println("Country selected");

            } else {
                System.out.println("Country popup not open - trying to open it manually...");

                try {
                    WebElement countryTrigger = driver.findElement(countryIcon);
                    countryTrigger.click();

                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                    wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));

                    handleCountryPopup(countryName);

                } catch (Exception ex) {
                    System.out.println("Unable to manually trigger country popup: " + ex.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("No popup found or error occurred: " + e.getMessage());
        }
    }

    // ✅ Verify currently selected country
    public String getDisplayedCountry() {
        try {
            List<WebElement> popup = driver.findElements(countryDropdown);
            if (popup.size() > 0 && popup.get(0).isDisplayed()) {
                Select sel = new Select(driver.findElement(countryDropdown));
                return sel.getFirstSelectedOption().getText().trim();
            } else {
                WebElement flag = driver.findElement(countryIcon);
                String altText = flag.getAttribute("alt");
                if (altText.toLowerCase().contains("for ")) {
                    return altText.substring(altText.lastIndexOf("for ") + 4).trim();
                }
                return altText.trim();
            }
        } catch (Exception e) {
            System.out.println("getDisplayedCountry error: " + e.getMessage());
            return "";
        }
    }

    // ✅ Get banner date text (dynamic date)
    public String getBannerDateText() {
        try {
            WebElement banner = driver.findElement(bannerDateText);
            return banner.getText().trim();
        } catch (Exception e) {
            System.out.println("Banner date not found: " + e.getMessage());
            return "";
        }
    }

}
