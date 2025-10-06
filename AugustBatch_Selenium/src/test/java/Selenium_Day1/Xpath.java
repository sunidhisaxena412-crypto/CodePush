package Selenium_Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		WebDriver driver;
		driver= new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");  
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Mobiles");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
		
		
	}
	
	
	

}
