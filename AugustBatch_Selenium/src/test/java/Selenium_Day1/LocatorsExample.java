package Selenium_Day1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class LocatorsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver;
		driver= new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");  
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Log in")).click();  
		driver.findElement(By.id("Email")).sendKeys("abc@gmail.com"); //LOCATOR - ID
		driver.findElement(By.name("Password")).sendKeys("123456");   //LOCATOR - NAME
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")).click();
		
		
		
	}

}
