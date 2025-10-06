package Selenium_Day1;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
				WebDriver driver;
				driver= new ChromeDriver();
				driver.get("https://demowebshop.tricentis.com/");
				System.out.println(driver.getTitle()); // To get the title
				System.out.println(driver.getCurrentUrl()); // To get the current URL
				System.out.println(driver.getPageSource());  //To get the complete source code
				driver.manage().window().maximize();
				Thread.sleep(5000); 
				driver.quit();
				
	}

}
