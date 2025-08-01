package OrangeHRM22;

//import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import orangeHRMpages.DashboardPage;

public class supportstep extends BaseClass {
	private DashboardPage dPage;
	
	@When("I close any popup if present")
	public void i_close_any_popup_if_present() {

		 dPage = new DashboardPage(driver); // Initialize here
	        dPage.closePopupIfPresent();
  
	}

	@When("I click the profile dropdown")
	public void i_click_the_profile_dropdown() {
		dPage = new DashboardPage(driver);
		  dPage.clickProfileDropdown();

	}

	@When("I click on Support link")
	public void i_click_on_support_link() {
		//   DashboardPage dashboardPage = null;
		  dPage.clickSupport();

	}

	@Then("I should see text {string}")
	public void i_should_see_text(String string) {
	//	DashboardPage dashboardPage = null;
		String expectedText = null;
		Assert.assertTrue(dPage.isGettingStartedTextVisible(),
                "Expected text was not found: " + expectedText);

	    
	}



}
