package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoactorsDemo {
	
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();  // it will maximise the window
		driver.findElement(By.name("q")).sendKeys("cars");   //sendkeys it will enter some values inside text boxes
		Thread.sleep(3000);
		driver.findElement(By.className("gsc-search-button")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("ta1")).sendKeys("my name is selenium");
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("#radio1")).click();   // class ".", id "#"
		//driver.findElement(By.partialLinkText("http://www.Selenium143")).click();
		//driver.findElement(By.linkText("http://www.Selenium143.blogspot.com")).click();
		driver.findElement(By.tagName("a")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='checkbox2']")).click();
		Thread.sleep(3000);
		driver.close();
	}
}
