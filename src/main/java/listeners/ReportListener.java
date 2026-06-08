package listeners;

import java.io.File;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.chaintest.plugins.ChainTestListener;

import factory.BrowserFactory;
import helper.ConfigReader;
import helper.Utility;


//add dependency
//add properties
//add listener
//added screenshot on failure
//added getter method to get the ddriver
//all these about listeners class today.
public class ReportListener  implements ITestListener
{

	// here we are overriding 3 methods on test success,failure,skipped 
	//and also  here we are attaching screen shots by using embed.
	
	public void onTestSuccess(ITestResult result)
	{
		if(ConfigReader.getValue("screenshot_on_success").equalsIgnoreCase("true"))
		{
	ChainTestListener.embed(new File(Utility.screenshot(BrowserFactory.getDriver())), "image/png");
		}
		ChainTestListener.log("Test Executed- passed"+ result.getMethod().getMethodName());
	}
	
	
	
	public void onTestFailure(ITestResult result)
	{
		if(ConfigReader.getValue("screenshot_on_failure").equalsIgnoreCase("true")) 
		{
	  ChainTestListener.embed(new File(Utility.screenshot(BrowserFactory.getDriver())), "image/png");
		}
		
		ChainTestListener.log("Test Executed- failed"+ result.getMethod().getMethodName());
		ChainTestListener.log("Exception trace"+ result.getThrowable().getMessage());
      }
	
	
	public void onTestSkipped(ITestResult result)
	{
		if(ConfigReader.getValue("screenshot_on_skip").equalsIgnoreCase("true"))
		{
			ChainTestListener.embed(new File(Utility.screenshot(BrowserFactory.getDriver())), "image/png");
		}
		ChainTestListener.log("Test Executed- skipped"+ result.getMethod().getMethodName());
	}
	
	
}
