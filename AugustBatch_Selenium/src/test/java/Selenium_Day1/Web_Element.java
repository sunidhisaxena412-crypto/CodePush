package Selenium_Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Web_Element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		WebDriver driver;
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        WebElement button= driver.findElement(By.xpath("//button[@onclick='jsAlert()']"));
		Actions act= new Actions(driver);
	    act.contextClick(button).perform();
		
		
		
		
		
		
	}

}
