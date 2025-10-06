package Selenium_Day1;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoRegisterScrollandScreenshot {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");  
	
		driver.findElement(By.xpath("//a[@class='ico-register']")).click();
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,800)", "");

		driver.findElement(By.xpath("//label[@for='gender-female']")).click();
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("Sunidhi");
		
		driver.findElement(By.xpath("//input[@id='LastName']")).sendKeys("SA");
		
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("sunidhi26@sunidhi.com");
		
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("123456");
		
		
		driver.findElement(By.xpath("//input[@id='ConfirmPassword']")).sendKeys("123456");
		
		driver.findElement(By.xpath("//input[@id='register-button']")).click();
		
		TakesScreenshot ts= (TakesScreenshot)driver;
		File sourcefile= ts.getScreenshotAs(OutputType.FILE);
		File targetfile= new File("C:\\Users\\Ankit\\eclipse-workspace\\AugustBatch_Selenium\\Screenshot\\register.png");
		sourcefile.renameTo(targetfile);
		Thread.sleep(5000);
		driver.quit();
		
		
		
		
		
		
	}

}
