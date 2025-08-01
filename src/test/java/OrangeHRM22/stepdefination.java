package OrangeHRM22;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import orangeHRMpages.loginpages;


public class stepdefination extends BaseClass{
	
    private loginpages gl;

	
	@Given("I am on the OrangeHRM login page")
	public void i_am_on_the_orange_hrm_login_page() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 gl = new loginpages(driver); 
	}


	@Given("I have entered a valid username and password")
	public void i_have_entered_a_valid_username_and_password() {
		gl.username("Admin");
        gl.password("admin123");
	}

	@When("I click on the login button")
	public void i_click_on_the_login_button() {
		gl.clbtn();

	}

	@Then("I should be logged in successfully")
	public void i_should_be_logged_in_successfully() {
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");

	}

	@Given("I have entered invalid {string} and {string}")
	public void i_have_entered_invalid_and(String user, String pass) {
		   gl.username(user);
		   gl.password(pass);

	}

	@Then("I should see an error message indicating {string}")
	public void i_should_see_an_error_message_indicating(String string) {
		 Assert.assertEquals(driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")).isDisplayed(), true);

	}


}
