package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdownhandling {
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	driver= new ChromeDriver();
	driver.get("https://omayo.blogspot.com/");
	driver.manage().window().maximize();
	//select class 
	Select s=new Select(driver.findElement(By.xpath("//select[@id='multiselect1']")));
	s.selectByIndex(1);
	//s.selectByValue("ghi");
	s.selectByVisibleText("Audi");
	Thread.sleep(3000);
	driver.close();
}
}
