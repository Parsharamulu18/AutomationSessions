package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebtablesDemo {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2021/08/webtable-in-html.html");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		// Scenario-01: Get all the values which present in table
		List<WebElement> tableele = driver.findElements(By.xpath("//table[@id=\"customers\"]"));
		for (WebElement tableele1 : tableele) {
			String s1 = tableele1.getText();
			System.out.println(s1);
		}
		Thread.sleep(3000);
		// Scenario2: Check how many columns we have in table
		List<WebElement> coloumncount = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr/th"));
		int countOfColoumns = coloumncount.size();
		System.out.println("number of coloumns which present in side table: " + countOfColoumns);
		// Scenario3: Check how many rows we have
		List<WebElement> rowcount = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr"));
		int countOfRows = rowcount.size() - 1; // we are elimating heading
		System.out.println("number of rows present inside a table: " + countOfRows);
		// Scenario4: Check how many cells we have
		List<WebElement> cellcount = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr/td"));
		int Totalcellcount = cellcount.size();
		System.out.println("number of cells which present inside table" + Totalcellcount);
		// Scenario5: Check how many companies are available in table (only second
		// column)
		List<WebElement> compniescount = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr/td[2]"));
		int Totalcompaniesprsentinsidetable = compniescount.size();
		System.out.println("Total number of companies which prsent inside a table:" + Totalcompaniesprsentinsidetable);
		for (WebElement compniescount1 : compniescount) {
			System.out.println(compniescount1.getText());
		}
		// Scenario6: Check California available in country column
		List<WebElement> californiacountryvalidation = driver
				.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr/td[4]"));
		for (WebElement californiacountryvalidation1 : californiacountryvalidation) {
			if (californiacountryvalidation1.getText().contains("California")) {
				System.out.println("California presented inside a table");
			}
		}
		// Scenario7: click check box before selenium
		driver.findElement(By.xpath("//table[@id='customers']/tbody/tr[5]/td/input[@type='checkbox']")).click();
		Thread.sleep(3000);
		driver.close();
	}

}
