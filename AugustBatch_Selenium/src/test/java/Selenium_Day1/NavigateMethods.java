package Selenium_Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethods  {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver= new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");   //First Page
		driver.manage().window().maximize();
		//driver.findElement(By.linkText("Log in")).click();  
		driver.findElement(By.partialLinkText("Log")).click();  //Second Page
		Thread.sleep(5000); 
		driver.navigate().back();  //Go back to first page
		Thread.sleep(5000); 
		driver.navigate().forward();  //Go to second page
		Thread.sleep(5000);
		driver.navigate().refresh(); //To refresh
		Thread.sleep(5000);
		driver.quit();
	}

}
