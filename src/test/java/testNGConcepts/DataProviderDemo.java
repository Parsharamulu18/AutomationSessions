package testNGConcepts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProviderDemo {
	public WebDriver driver;
	@Test(dataProvider="data")
	public void DataProviderConcept(String username, String password) throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		Thread.sleep(3000);
		driver.close();
	}	
	@DataProvider(name="data")
	public Object[][] dataset()
	{
		Object[][] obj=new Object[4][2];
		obj[0][0]="standard_user";
		obj[0][1]="secret_sauce";
		
		obj[1][0]="locked_out_user";
		obj[1][1]="secret_sauce";
		
		obj[2][0]="problem_user";
		obj[2][1]="secret_sauce";
		
		obj[3][0]="performance_glitch_user";
		obj[3][1]="secret_sauce";
			
		return obj;
	}

}
