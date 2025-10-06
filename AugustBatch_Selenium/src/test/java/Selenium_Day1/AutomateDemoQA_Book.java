package Selenium_Day1;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateDemoQA_Book {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver;
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/books/"); 
		
		//Scroll
		JavascriptExecutor js= (JavascriptExecutor)driver;
	    js.executeScript("window.scrollBy(0,500)", "");
				
	    driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
		
	    //New User Register
	    driver.get("https://demoqa.com/register");
	    
	   //driver.findElement(By.xpath("//button[@id='newUser']")).click();
	    
	    driver.findElement(By.xpath("//input[@id='firstname']")).sendKeys("Sunidhi"); 
	    
	    driver.findElement(By.xpath("//input[@id='lastname']")).sendKeys("SA"); 
	    
	    driver.findElement(By.xpath("//input[@id='userName']")).sendKeys("Suvik"); 
	    
	    driver.findElement(By.xpath("//input[@id='password']")).sendKeys("123456"); 
	    
	    //Captcha
	    
	   // driver.findElement(By.xpath("//label[@id='recaptcha-anchor-label']")).click();
	    
	    driver.findElement(By.xpath("//button[@id='register']")).click();
	    
	    
	   //Taking Screenshot
	    

		TakesScreenshot ts= (TakesScreenshot)driver;
		File sourcefile= ts.getScreenshotAs(OutputType.FILE);
		File targetfile= new File("C:\\Users\\Ankit\\eclipse-workspace\\AugustBatch_Selenium\\Screenshot\\cap1.png");
	    sourcefile.renameTo(targetfile);
		Thread.sleep(5000);
		driver.quit();
	  
	    
	 
	  
	    
	    
	
	 
	   
	}

}
