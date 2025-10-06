package Selenium_Day1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver;
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		//driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		//Alert myalert= driver.switchTo().alert();
		//myalert.accept();
		
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Alert myalert1= driver.switchTo().alert();
		Thread.sleep(5000);
		myalert1.dismiss();  //To cancel
		
		
		//driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		//Alert myalert2= driver.switchTo().alert();
		//myalert2.sendKeys("Hello");  //To enter data
		//Thread.sleep(5000);
		//myalert2.accept();
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
