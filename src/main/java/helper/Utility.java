package helper;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Utility {
	
	public static String screenshot(WebDriver driver)
	{
		 TakesScreenshot ts =(TakesScreenshot)driver;
		 
		 File src= ts.getScreenshotAs(OutputType.FILE);
		 
		 
String path=System.getProperty("user.dir")+"/ScreenShots/screenshot_"+System.currentTimeMillis()+".png";

		File destination=new File(path);	
		
		try
		{
			FileUtils.copyFile(src, destination);
		}
		catch(IOException e)
		{
			System.out.println("could not captured screenshot"+ e.getMessage());
		}
		
		
		return path;
			
		}
		
		
		
	}

