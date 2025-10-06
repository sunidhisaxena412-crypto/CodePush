package Selenium_Day1;

import org.testng.annotations.Test;

public class Testng_Example {

	@Test(priority=2)
	void SampleTest()
	{
		System.out.println("Test case 1");
	}
	
	@Test(priority=0)
	void SampleTest2()
	{
		System.out.println("Test case 2");
	}
	
	@Test(priority=1)
	void SampleTest3()
	{
		System.out.println("Test case 3");
	}
	
	@Test(invocationCount=4)
	void SampleTest4()
	{
		System.out.println("Test case 4");
	}
	
}
