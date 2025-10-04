// ========== HomePageTest.java ==========
package tests;

import base.BaseTest;   // ✅ Import BaseTest from base package
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

	@Test
	public void verifyCountryIsUnitedStates() {
	    String actualCountry = homePage.getDisplayedCountry();
	    Assert.assertEquals(actualCountry, "United States", "Country verification failed!");
	    System.out.println("Country verified: " + actualCountry);
	}

}
