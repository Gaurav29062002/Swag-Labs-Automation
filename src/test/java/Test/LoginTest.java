package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import Page.LoginPage;

public class LoginTest extends BaseClass {
	
	LoginPage lp;
	
	@Test
	public void logintest() {
		lp = new LoginPage(driver);
		lp.enterusername("standard_user");
		lp.enterpassword("secret_sauce");
		lp.buttonclick();
		Assert.assertEquals(lp.title(), "Swag Labs");
		
	}

}
