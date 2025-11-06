package testNGConcepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNGannotationsdemo {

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
	}

	@Test(priority=0)
	public void radioButtonTest() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='radio1']")).click();
	}
	

}
