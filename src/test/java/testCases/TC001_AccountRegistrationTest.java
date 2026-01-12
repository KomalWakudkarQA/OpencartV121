package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test(groups = {"Regression","Master"})
	public void verify_account_registration() {
		logger.info("*******Starting TC001_AccountRegistrationTest*********** ");
		try
		{
		HomePage hp = new HomePage(driver);
		
		hp.clickMyAccount();
		logger.info("Clicked on my account link...");
		
		hp.clickRegister();
		logger.info("Clicked on my register link...");
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		logger.info("providing customer details...");
	    regpage.setFirstname(randomstring().toUpperCase());
		regpage.setLastname(randomstring().toUpperCase());
		regpage.setEmail(randomstring()+"@gmail.com");
		regpage.setTelephone(randomnumber());
		String password=randomAlphaNumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);

		
		regpage.setPrivacypolicy();
		regpage.clickButton();

		logger.info("validating expected message...");
		String confirmMSG = regpage.getConfirmationMsg();
		if(confirmMSG.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test Failed....");
			logger.debug("Debug Logs..");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(confirmMSG, "Your Account Has Been Created!");

	}
		catch(Exception e)
		{
			
			Assert.fail();
		}

		logger.info("****Finished TC001_AccountRegistrationTest.*********.");
	
	}
}
