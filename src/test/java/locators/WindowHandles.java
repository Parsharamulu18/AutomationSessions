package locators;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandles {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.findElement(By.xpath("//input[@class='whTextBox']")).sendKeys("selenium");
		String parentwindow=driver.getWindowHandle();
		System.out.println(parentwindow);
		//what is the return type for window handle and window handles
		WebElement ele=driver.findElement(By.xpath("//button[@id='newWindowBtn']"));
		//Actions a=new Actions(driver);
		//a.click(driver.findElement(By.xpath("//button[@id='newWindowBtn']"))).build().perform();
	     JavascriptExecutor js= (JavascriptExecutor)driver;
	     js.executeScript("arguments[0].click();", ele);
		Set<String> windows=driver.getWindowHandles();
		System.out.println(windows);
		for(String windows1:windows)
		{
			if(!windows1.contains(parentwindow))
			{
				driver.switchTo().window(windows1);
				driver.manage().window().maximize();
				driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("firstname");
				Thread.sleep(3000);
				driver.close();
			}
		}
		driver.switchTo().window(parentwindow);
		driver.findElement(By.xpath("//input[@class='whTextBox']")).clear();
		driver.findElement(By.xpath("//input[@class='whTextBox']")).sendKeys("java");
		Thread.sleep(3000);
		driver.close();
	}
}
