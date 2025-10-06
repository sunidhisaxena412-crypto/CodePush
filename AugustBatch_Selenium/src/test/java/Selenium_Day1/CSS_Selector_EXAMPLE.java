package Selenium_Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSS_Selector_EXAMPLE {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver;
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/"); 
		
		//tag id
		
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Mobiles");
		
		//tag class
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Mobiles");
		
		//tag attribute
		//driver.findElement(By.cssSelector("input[id='small-searchterms']")).sendKeys("Mobiles");

		
		//tag class attribute
		driver.findElement(By.cssSelector("input.search-box-text[id='small-searchterms']")).sendKeys("Mobiles");
		
	}

}
