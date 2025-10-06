package Selenium_Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Amazon_Test_Ng
{
	WebDriver driver;
	
	
	
	 @BeforeClass
	    public void setUp() 
	 {
	        	    
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.amazon.in");
	    }

	    @Test
	    public void Search() {
	        // Locate the search bar and enter a product name
	        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
	        searchBox.sendKeys("laptop");

	        // Click the search button
	        WebElement searchButton = driver.findElement(By.id("nav-search-submit-button"));
	        searchButton.click();

	        
	    }
	    
	    @Test
	    
	    public void Add() {
	    	
	  WebElement Add = driver.findElement(By.xpath("//img[@alt='Sponsored Ad - HP 15, 13th Gen Intel Core i5-1334U, (16GB DDR4,512GB SSD) Anti-Glare, Micro-Edge, FHD, 15.6''/39.6cm, Win1...']"));
	 Add.click();
	    	
		      
	    }
	    
	    
	    
	   

	    //@AfterClass
	    public void Close() {
	        // Close the browser
	        if (driver != null) {
	            //driver.quit();
	        }
	    }
	}
	
	
	
	

	
	


