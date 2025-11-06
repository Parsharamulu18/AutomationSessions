package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ValidationFunctions {
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.navigate().to("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		WebElement e = driver.findElement(By.xpath("//input[@id=\"radio1\"]"));
		boolean b = e.isEnabled();
		System.out.println("isEnabled method " + b);
		e.click();
		boolean b1 = e.isSelected();
		System.out.println("isSelected method " + b1);
		WebElement e1 = driver.findElement(By.xpath("//p[text()='PracticeAutomationHere']"));
		boolean b2 = e1.isDisplayed();
		System.out.println("isDisplayed method " + b2);
		Thread.sleep(3000);
		driver.close();
	}

}
