package Selenium_Day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver;
		driver= new ChromeDriver();
		//Implicit Wait
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  
		driver.get("https://demowebshop.tricentis.com/");  
		driver.manage().window().maximize();
		
		//Explicit Wait
		//WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));//Initial wait to find the element
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='small-searchterms']")));
		//driver.findElement(By.xpath("//input[@value='Search']")).click();
		//driver.quit();
		
		//Fluent Wait
		
		Wait<WebDriver> wait= new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(30))  //Maximimun wait time given
				.pollingEvery(Duration.ofSeconds(5))  //check again after every 5 sec
				.ignoring(NoSuchElementException.class);
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='small-searchterms']")));
				driver.findElement(By.xpath("//input[@value='Search']")).click();
				driver.quit();
		
		
		
	}

}
