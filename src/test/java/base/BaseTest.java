package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.HomePage;

public class BaseTest {

	protected WebDriver driver;
	protected WebDriverWait wait;
	protected HomePage homePage;

	private static final String STAGING_URL = "https://mrcoolstaging.24livehost.com";
	private static final String STAGING_URL_WITH_AUTH = "https://mrcool:$apr1$sqn16e54$q9GoBSfgoRSE3SpDBR0kJ1@mrcoolstaging.24livehost.com";
	private static final String PROD_URL = "https://www.mrcool.us/";

	@BeforeClass
	public void setUp() throws IOException {
		// ✅ Correct property key
//      System.setProperty("webdriver.chrome.driver", "C:/Eclipse/chrome driver/chromedriver-win64/chromedriver.exe");
		// Automatically downloads correct ChromeDriver
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// ✅ Get env value (Jenkins/system property > config.properties >
		// default=staging)
		String env = System.getProperty("env");

		if (env == null || env.isEmpty()) {
			Properties props = new Properties();
			FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
			props.load(fis);
			env = props.getProperty("env", "staging");
		}

		if (env.equalsIgnoreCase("staging")) {
			driver.get(STAGING_URL_WITH_AUTH);

			homePage = new HomePage(driver, wait);
			homePage.acceptCookies();
			homePage.handleCountryPopup("United States");

			driver.get(STAGING_URL);

		} else if (env.equalsIgnoreCase("prod")) {
			driver.get(PROD_URL);
			homePage = new HomePage(driver, wait);
			homePage.acceptCookies();
			homePage.handleCountryPopup("United States");

		} else {
			throw new IllegalArgumentException("❌ Unknown env: " + env);
		}
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
