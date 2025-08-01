package orangeHRMpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpages {
	
	private WebDriver driver;
	
	public loginpages(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//Locators or pageElements
	
	private By user= By.xpath("//input[@name='username']");
	private By pass =By.name("password");
	private By cl=By.xpath("//button[@type='submit']");
	
	//Action methods
//	public void username(String un)
//	{
//		driver.findElement(user).sendKeys(un);
//	}
	
	public void password(String pw)
	{
		driver.findElement(pass).sendKeys(pw);
	}
	
	public void clbtn()
	{
		driver.findElement(cl).click();
	}

	public void username(String un) {
		// TODO Auto-generated method stub
		driver.findElement(user).sendKeys(un);
	}
	

}


