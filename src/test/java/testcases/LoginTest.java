package testcases;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import helper.DataProviders;
import pages.DashBoardPage;
import pages.LoginPage;

// here we are using inheritance concept
public class LoginTest extends BaseClass
{
	
	
@Test(description = "this test will cover valid login scenario",dataProvider="logindetails",dataProviderClass=DataProviders.class)	
    public void ValidLoginTest(String user,String pass)
    {
	
	LoginPage login = PageFactory.initElements(driver, LoginPage.class);
	
	DashBoardPage dbp=	login.logintoapp(user,pass);
	
	Assert.assertTrue(dbp.getWelcomeText().contains("Welcome"));
	
	
	
	
	
}



}
