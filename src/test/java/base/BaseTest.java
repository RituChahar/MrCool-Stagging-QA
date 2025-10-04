// ========== BaseTest.java ==========
package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import pages.HomePage;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected HomePage homePage;

    @BeforeClass
    public void setUp() {
        // ✅ Correct property key
  //      System.setProperty("webdriver.chrome.driver", "C:/Eclipse/chrome driver/chromedriver-win64/chromedriver.exe");
        // Automatically downloads correct ChromeDriver
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);

        driver.get("https://mrcool:$apr1$sqn16e54$q9GoBSfgoRSE3SpDBR0kJ1@mrcoolstaging.24livehost.com");

        homePage = new HomePage(driver, wait);
        homePage.acceptCookies();
        homePage.handleCountryPopup("United States");
    
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
