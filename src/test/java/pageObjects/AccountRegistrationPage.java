package pageObjects;

import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
		/*this is contains in BasePage class using PageFactory we can use @findby annotation
		 * 
		 * this.driver=driver;
		 * PageFactory.initElements(driver, this);
		 * 
		 */	
	}
	
	//use selector hub to take multiple xpath for diff web element

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement txtFirstname;
	
	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement txtLastname;
	
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement txtEmail;
	
	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement txtTelephone;
	
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txtPassword;
	

	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement txtConfirmPassword;
	
	@FindBy(xpath = "//input[@name='agree']")
	WebElement chkdPolicy;
	
	@FindBy(xpath = "//input[@value='Continue']")
	WebElement btnContinue;

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;
	
	public void setFirstname(String firstname) {
		txtFirstname.sendKeys(firstname);
	}

	public void setLastname(String lastname) {
		txtLastname.sendKeys(lastname);;
	}

	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}

	public void setTelephone(String telephone) {
		txtTelephone.sendKeys(telephone);
	}

	public void setPassword(String password) {
		txtPassword.sendKeys(password);
	}

	public void setConfirmPassword(String confirmPassword) {
		txtConfirmPassword.sendKeys(confirmPassword);
	}

	public void setPrivacypolicy() {
		chkdPolicy.click();
	}
	
	public void clickButton()
	{
		//Sol1
		btnContinue.click();
		
		//Sol2
		//btnContinue.submit();
		
		//Sol3
		//Actions action=new Actions(driver);
		//action.moveToElement(btnContinue).click().build().perform();
		
		//Sol4
		//btnContinue.sendKeys(Keys.RETURN);
		
		//sol5
		//JavascriptExecutor js=(JavascriptExecutor) driver;
		//js.executeScript("arguments[0].click();", btnContinue);
	}
	
	public String getConfirmationMsg()
	{
		try {
			return(msgConfirmation.getText());
		}
		catch(Exception e){
			return (e.getMessage());
		}
		
	}
	
	
	
	
	
	
	
	
	
	
}
