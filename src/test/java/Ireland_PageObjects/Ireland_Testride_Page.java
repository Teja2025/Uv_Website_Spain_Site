package Ireland_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import Ireland_BaseClasses.Ireland_Basepage;

public class Ireland_Testride_Page extends Ireland_Basepage{

	//constructor
	public Ireland_Testride_Page(WebDriver driver)
	{
		super(driver);
	}

	//locators

	public @FindBy(xpath="//div[text()='ACCEPT ALL']")
	WebElement Accept_All;

	public	@FindBy(id="enteredfullName")
	WebElement Enter_Name;

	public	@FindBy(id="enteredEmailId")
	WebElement Enter_Email;

	public	@FindBy(id="phone-text")
	WebElement Mobile_Number;

	public	@FindBy(id="enteredPincode")
	WebElement Enter_Pincode;

	public	@FindBy(xpath="(//input[contains(@type,'checkbox')])[1]")
	WebElement Consent_Checkbox;

	public	@FindBy(xpath="(//input[contains(@type,'checkbox')])[2]")
	WebElement Subscribe_Checkbox;

	public	@FindBy(xpath="//div[text()='NEXT']")
	WebElement Book_Button;

	public	@FindBy(xpath="//div[text()='THANK YOU!']")
	WebElement MsgHeading;


	//Action methods

	public void accept_All() 
	{
		Accept_All.click();
	}

	public void enter_Name(String name)
	{
		Enter_Name.sendKeys(name);
	}

	public void enter_Email(String mail)
	{
		Enter_Email.sendKeys(mail);
	}

	public void mobile_Number(String number)
	{
		Mobile_Number.sendKeys(number);
	}

	public void enter_Pincode(String pincode)
	{
		Enter_Pincode.sendKeys(pincode);
	}

	public void consent_Checkbox()
	{
		Consent_Checkbox.click();
	}

	public void subscribe_Checkbox()
	{
		Subscribe_Checkbox.click();
	}

	public void book_Button()
	{
		Book_Button.click();
	}

	public boolean testRideBooked()
	{
		try {
			return(MsgHeading.isDisplayed());
		}
		catch(Exception e) {
			return false;
		}
	}

}
