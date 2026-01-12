package testCases;

import java.util.Base64;

import org.testng.Assert;
import org.testng.annotations.Test;



import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*Data is valid  - login success - test pass  - logout
	login failed - test fail

Data is invalid - login success - test fail  - logout
	login failed - test pass
*/
public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider = "LoginData",dataProviderClass=DataProviders.class,groups = "DataDriven") //getting data from different dataprovider
	public void verify_loginDDT(String email, String pwd, String exp) throws InterruptedException
	{
		try {
		//Homepage
       HomePage hp = new HomePage(driver);
	    hp.clickMyAccount();
		hp.clickLogin();
		
		
		//open login page
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clicklogin();
		
		//check myaccount is diplayed after login
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetpage=macc.isMyAccountPageExist();
		
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetpage==true)
			{			
				macc.clickLogout();
				Assert.assertTrue(true);
				
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetpage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(false);
				
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		
		}
	   catch(Exception e)
		{
			Assert.fail();
		}
		Thread.sleep(3000);
		logger.info("***** Finished TC_003_LoginDDT ******");
		
		
	}
	
	
	
	

}
