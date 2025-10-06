package Selenium_Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment_1_Sel {

	private static final String Assert = null;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Assignment -1(Locators working with Web Elements)
		
		//➤ URL (https://demo.guru99.com/test/radio.html)
		//➤ Invoke Chrome browser

		WebDriver driver;
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("https://demo.guru99.com/test/radio.html"); 
		
		//➤ Verify the Page Title
		
		String Expected_title= "Radio Button & Check Box Demo";
		String Actual_Title= "";
		Actual_Title=driver.getTitle();
		System.out.println(Actual_Title);
		
		if (Actual_Title.contentEquals(Expected_title))
		{
			System.out.println("Page Title Verified");
		}
		else {
		
		System.out.println("Page title not verified");
		}
		
		//➤ Find Option 1 and select
		
		driver.findElement(By.xpath("//input[@value='Option 1']")).click();
		
		//➤Find Checkbox2 and Checkbox3 and select
		
		driver.findElement(By.xpath("//input[@value='checkbox2']")).click();
		
		driver.findElement(By.xpath("//input[@value='checkbox3']")).click();
		
		
		//➤ Suggested site(https://demo.guru99.com/test/newtours/register.php)
		
		driver.get("https://demo.guru99.com/test/newtours/register.php"); 
		
			//➤ Find Country Dropdown
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
	    js.executeScript("window.scrollBy(0,400)", "");
		
		
			//➤ Select “KUWAIT”

	    WebElement dropcountry= driver.findElement(By.name("country"));
		Select drocountry=	new Select(dropcountry);
		drocountry.selectByVisibleText("KUWAIT");
		
		
	}

}
