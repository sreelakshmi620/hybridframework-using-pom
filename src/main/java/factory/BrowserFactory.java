package factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import helper.ConfigReader;

public class BrowserFactory 
{
	static  WebDriver driver=null;
	
	//getter method
	public static WebDriver getDriver()
	{
		return driver;
	}
	
	
   public static WebDriver startBowser(String browser)
   {
	   
	   System.out.println("**** Starting session on "+browser);
	   
	   //TO go with local var its mandtory to go with null.
	   //when we go with global or class level variables automatically it gets default values.
	   //But when we go with localvar we have to assign as null.
	   
	  
	   
	   if(browser.equalsIgnoreCase("chrome"))
	   {
		  driver=new ChromeDriver();
	   }
				
				
		else if(browser.equalsIgnoreCase("FireFox"))
		{
			driver=new FirefoxDriver();
		}
		
	    driver.manage().window().maximize();
	    
	String value = ConfigReader.getValue("pageloadtime");
	   
	   // convert String > long or string >Integer
	
	
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Integer.parseInt(ConfigReader.getValue("pageloadtime"))));//300
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(ConfigReader.getValue("implicit-wait"))));//0
	
	driver.get( ConfigReader.getValue("Qaenvironment"));
			
		return driver;
		
	}
	   
	   
   }
   

