package testNGConcepts;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assetions {
	
	public static WebDriver driver;

	@BeforeMethod
	public void launchBrowser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.navigate().to("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(3000);
		driver.close();
	}

	@Test(priority=-1)
	public void searchTest() throws InterruptedException {
		driver.findElement(By.xpath("//input[@class='gsc-input']")).sendKeys("cars");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@class='gsc-search-button']")).click();
		String actualvalue=driver.findElement(By.xpath("//a[text()='Show all posts']")).getText();
		System.out.println(actualvalue);
		String expectedvalue="Show all post";
		Assert.assertEquals(actualvalue, expectedvalue);
		System.out.println("this test case is going to fail");
	}

	@Test(priority=0, enabled=true)
	public void radioButtonTest() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@class='gsc-input']")).sendKeys("cars");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@class='gsc-search-button']")).click();
		String actualvalue1=driver.findElement(By.xpath("//a[text()='Show all posts']")).getText();
		System.out.println(actualvalue1);
		String expectedvalue1="Show all post";
		SoftAssert asserts=new SoftAssert();
		Assert.assertEquals(actualvalue1, expectedvalue1);
		asserts.assertAll();
		System.out.println("this 2nd test case is going to fail");
	}

}
