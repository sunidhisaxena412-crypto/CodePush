package Selenium_Day1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateRegisterbutton {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver;
		driver= new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");  
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Register")).click();  
		driver.findElement(By.id("FirstName")).sendKeys("Sunidhi");    
		driver.findElement(By.id("LastName")).sendKeys("Ankit");
		driver.findElement(By.id("Email")).sendKeys("sel@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("123456");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[4]/input")).click(); //Full Xpath
		
		
		//label[@for='gender-female']
		
	}

}
