 package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import factory.BrowserFactory;
import helper.ConfigReader;

public class BaseClass 

{
	
	public WebDriver driver;
	
	@BeforeClass
	public void setupApplication() 
	{
		System.out.println("*** Executing browser before class");
		
		//In base class whatever we give browser name it will execute,from login test class.
		String browser =ConfigReader.getValue("browser");
		//String browser = "chrome";
		driver=BrowserFactory.startBowser(browser);
	}
	
	
	@AfterClass
	public void tearDownApplication()
	{
		System.out.println("*** Executing browser After class");
		driver.quit();
	}

}
