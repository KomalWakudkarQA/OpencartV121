package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups = { "Sanity","Master"})
	public void verify_login_test()
	{
		logger.info("*******Starting TC002_LoginTest*********** ");
		try
		{
		HomePage hp = new HomePage(driver);
		
		hp.clickMyAccount();
		logger.info("Clicked on my account link...");
		
		hp.clickLogin();
		logger.info("Clicked on login link...");
		
		//open login page
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clicklogin();
		
		//check myaccount is diplayed after login
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetpage=macc.isMyAccountPageExist();
		
		//Assert.assertTrue(targetpage);
		Assert.assertEquals(targetpage,true,"Login Failed");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		finally {
			
		}
		
		logger.info("****Finished TC002_LoginTest.*********.");
		
		
	}
	
	
	
	

}
