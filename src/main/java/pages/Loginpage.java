package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
	WebDriver driver;
	public final String url="https://srasysacademy.com/login";
			
	By usernameFiled=By.xpath("//input[@name='email']");
	By passwordField=By.xpath("//input[@name='password']");
	By loginButton=By.xpath("//button[@type='submit']");
	By registerButton=By.xpath("//button[text()='Register']");
	
	public Loginpage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void launchApplication()
	{
		driver.get(url);
	}
	
	public void enterLoginCredentials(String username, String password)
	{
		driver.findElement(usernameFiled).sendKeys(username);
		driver.findElement(passwordField).sendKeys(password);
		driver.findElement(loginButton).click();
	}
	
	public void navigateToregisterPage()
	{
		driver.findElement(registerButton).click();
	}
}
