package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class LoginPage extends BasePage
{
	
	// By using super keyword we have to call parentclass constructor
	//Because here we are extending base page with login page, so previously we had 
	// 2 webdrivers so we will get error so  to remove that we have to call from  parent class--
	//--constructor by using super key word.
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
		
	}
	
	//here we are using encapsulation concept
	//Binding  data member into member  into a single unit is called a class
	// And here we are using data hiding, all the var are private only method is public so this class can access this.
	
	private By username=By.xpath("//input[@placeholder='Enter Email']");
	private By password=By.xpath("//input[@placeholder='Enter Password']");
	private By signin=By.xpath("//button[text()='Sign in']");
	
	
	public DashBoardPage logintoapp(String uname,String pass)//these are methods.
	{
//since we already written login in basepage 2 so here we are inherting  we no need obj we acn say type.
		
		type(username ,uname);
	 //driver.findElement(username).sendKeys(uname);
		
		type(password,pass);
	//driver.findElement(password).sendKeys(pass);
		
		click(signin);
	//driver.findElement(signin).click();
		
		DashBoardPage dbp= new DashBoardPage(driver);
		return dbp;
		
	}
	

}
