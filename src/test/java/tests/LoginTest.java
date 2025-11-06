package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.Loginpage;

public class LoginTest {
	
	WebDriver driver;
	Loginpage loginpage;
	@BeforeMethod
	public void launchSrasysacademy()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		loginpage=new Loginpage(driver);
		loginpage.launchApplication();	
	}
	
	@AfterMethod
	public void closeBrowser()
	{
		driver.close();
	}
	
	@Test
	public void loginTest()
	{
		loginpage.enterLoginCredentials("arrakuta.parsharamulu891@gmail.com", "Samanvi@18");
	}

}
