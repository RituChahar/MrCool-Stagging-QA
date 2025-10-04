// ========== HomePage.java ==========
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // ✅ Locators
    private By cookiePopup = By.id("gdprCookieBar");
    private By agreeAllBtn = By.xpath("//button[text()='Agree All']");
    private By countryDropdown = By.id("countrySelect");
    private By closePopupBtn = By.xpath("//a[@class='z-close']");
    private By countryIcon = By.cssSelector("img[alt^='duty and tax information for']");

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
	        // Locate the popup by its dropdown element (id = countrySelect)
	        List<WebElement> popup = driver.findElements(By.id("countrySelect"));

	        if (popup.size() > 0 && popup.get(0).isDisplayed()) {
	            System.out.println("Country popup is open - selecting country...");

	            // ✅ Select the given country from the dropdown
	            Select sel = new Select(driver.findElement(By.id("countrySelect")));
	            sel.selectByVisibleText(countryName);

	            // ✅ Wait for close button (cross icon) and click it
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            WebElement closeBtn = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                    By.cssSelector("a.z-close") // fixed: use CSS selector instead of SVG XPath
	                )
	            );
	            closeBtn.click();

	            // ✅ Ensure popup disappears after closing
	            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("countrySelect")));
	            System.out.println("Country selected");

	        } else {
	            System.out.println("Country popup not open - trying to open it manually...");

	            try {
	                // ✅ Click the country flag icon in footer (dynamic alt text handled)
	                WebElement countryTrigger = driver.findElement(
	                    By.cssSelector("img[alt^='duty and tax information for']")
	                );
	                countryTrigger.click();

	                // ✅ Wait until popup appears
	                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("countrySelect")));

	                // ✅ Call same function again to handle popup now that it’s open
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
    /**
     * Get the currently displayed country (based on the visible flag img).
     * If popup is open, fallback to dropdown value.
     */
    public String getDisplayedCountry() {
        try {
            // First check if popup dropdown is visible
            List<WebElement> popup = driver.findElements(countryDropdown);
            if (popup.size() > 0 && popup.get(0).isDisplayed()) {
                Select sel = new Select(driver.findElement(countryDropdown));
                return sel.getFirstSelectedOption().getText().trim();
            } else {
                // Fallback: read from flag img alt text
                WebElement flag = driver.findElement(By.cssSelector("img[alt^='duty and tax information for']"));
                String altText = flag.getAttribute("alt"); 
                // alt looks like: "duty and tax information for India"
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

}
