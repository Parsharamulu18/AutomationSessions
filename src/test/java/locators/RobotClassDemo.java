package locators;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class RobotClassDemo {
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException, AWTException, IOException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.navigate().to(" https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		Robot r = new Robot();
		driver.findElement(By.xpath("//input[@name='search']")).sendKeys("HP");
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		JavascriptExecutor js= (JavascriptExecutor)driver;   //typecasting
		js.executeScript("window.scrollBy(0, 750)", " ");
		r.delay(3000);
		js.executeScript("window.scrollBy(0, -250)", " ");
		r.delay(3000);	
		TakesScreenshot screen= (TakesScreenshot)driver;
		File src=screen.getScreenshotAs(OutputType.FILE);
		File target=new File("C://Eclipse_Automation//SeleniumLearning//screenshots//HPResults.jpg");
		FileUtils.copyFile(src, target);
		r.delay(3000);
		driver.close();
	}
}
