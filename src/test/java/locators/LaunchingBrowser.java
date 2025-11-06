package locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchingBrowser {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup(); // it will download chrome driver and it will setup for us
		 driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		//driver.navigate().to("https://omayo.blogspot.com/");
		Thread.sleep(3000);
		driver.close();
		//what is the difference between driver.close() and driver.quit()
	}

}
