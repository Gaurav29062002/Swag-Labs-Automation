package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		
		this.driver=driver;
		
	}
	
	By username = By.id("user-name");
	By password = By.id("password");
	By button = By.id("login-button");
	By title = By.xpath("//div[@class=\"app_logo\"]");
	
	public void enterusername(String user) {
		driver.findElement(username).sendKeys(user);
	}
	
	public void enterpassword(String pass) {
		driver.findElement(password).sendKeys(pass);
	}
	
	public void buttonclick() {
		driver.findElement(button).click();
	}
	
	public String title() {
	    String webtitle = driver.findElement(title).getText();
		return webtitle;
	}

}
