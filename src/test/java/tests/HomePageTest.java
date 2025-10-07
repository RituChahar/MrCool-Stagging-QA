// ========== HomePageTest.java ==========
package tests;

import base.BaseTest;   // ✅ Import BaseTest from base package

//import java.time.Duration;

//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

	@Test
	public void verifyCountryIsUnitedStates() {
	    String actualCountry = homePage.getDisplayedCountry();
	    Assert.assertEquals(actualCountry, "United States", "Country verification failed!");
	    System.out.println("Country verified: " + actualCountry);
	//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	@Test
	public void verifyBannerShowsCurrentDate() {
	    // Get banner text from page
	    String bannerText = homePage.getBannerDateText();
	    System.out.println("Banner Text: " + bannerText);

	    // Extract only date part (before the dash)
	    String bannerDate = bannerText.split("–")[0].trim();

	    // Get system date in same format
	    java.time.LocalDate currentDate = java.time.LocalDate.now();
	    java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("MMMM dd, yyyy");
	    String expectedDate = currentDate.format(formatter);

	    System.out.println("Expected Date: " + expectedDate);

	    // Assertion
	    Assert.assertEquals(bannerDate, expectedDate, "❌ Banner date mismatch!");
	    System.out.println("✅ Banner date matches current system date.");
	}


}
