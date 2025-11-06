package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CommonMethodsInSelenium {
		public static WebDriver driver;
		public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		//deleteAllCookies()
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		//getText()
		String s=driver.findElement(By.xpath("//p[text()='PracticeAutomationHere']")).getText();
		System.out.println(s);
		//getCurrentUrl()
		String s1=driver.getCurrentUrl();
		System.out.println(s1);
		//getTitel()
		String s2=driver.getTitle();
		System.out.println(s2);
		//getAttribute()
		String s3=driver.findElement(By.xpath("//input[@id='radio1']")).getAttribute("name");
		System.out.println(s3);
		Thread.sleep(3000);
		driver.close();
		

	}

}
