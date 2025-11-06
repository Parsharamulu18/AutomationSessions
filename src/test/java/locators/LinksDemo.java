package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class LinksDemo {
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.navigate().to("https://www.hyrtutorials.com/p/alertsdemo.html");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		List<WebElement> l=driver.findElements(By.tagName("a"));
		int count=0;
		for(WebElement l1:l)
		{
			System.out.println(l1.getAttribute("href"));
			count++;
		}
		System.out.println("total links from webpage" +count);
		Thread.sleep(3000);
		driver.close();
		

	}

}
