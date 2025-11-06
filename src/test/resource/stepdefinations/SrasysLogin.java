package stepdefinations;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SrasysLogin {
	public WebDriver driver;
	public SoftAssert a;
	
	@Given("user should launch srasys appplication")
	public void user_should_launch_srasys_appplication() {
      WebDriverManager.chromedriver().setup();
      driver=new ChromeDriver();
      driver.get("https://srasysacademy.com/login");
      driver.manage().window().maximize();
      driver.manage().deleteAllCookies();
	}
	@When("user should enter valid {string} and valid {string}")
	public void user_should_enter_valid_and_valid(String username, String password) {
	  driver.findElement(By.xpath("//input[@name='email']")).sendKeys(username);
	  driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
	}
	@When("user should click on login button")
	public void user_should_click_on_login_button() {
       driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	}
	@Then("user should land on courses page")
	public void user_should_land_on_courses_page() throws InterruptedException {
     String actul= driver.findElement(By.xpath("//a[text()='Home']")).getText();
     String expected="Home";
     a=new SoftAssert(); 
     a.assertEquals(actul, expected, "test case got passed");
     a.assertAll();
     Thread.sleep(3000);
     driver.close();
	}
}
