package Ireland_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Ireland_BaseClasses.Ireland_Basepage;

public class Ireland_F99Enquiry_page extends Ireland_Basepage {

	//Constructor
	public Ireland_F99Enquiry_page(WebDriver driver)
	{
		super(driver);
	}

	//locators
	public @FindBy(xpath="//div[text()='ACCEPT ALL']")
	WebElement Accept_All;

	public @FindBy(xpath="//input[@id='enteredFullName']")
	WebElement Full_Name;

//	public @FindBy(xpath="(//div[@id='react-select-2-option-2'])[1]")
//	WebElement Switzerland;

	public	@FindBy(xpath="//input[@id='phone-text']")
	WebElement Mobile_Number;

	public	@FindBy(xpath="//input[@id='enteredPincode']")
	WebElement Pincode;

	public	@FindBy(xpath="//input[@id='enteredEmailId']")
	WebElement Email;

	public	@FindBy(xpath="(//input[contains(@type,'checkbox')])[1]")
	WebElement Consent_Checkbox;

	public	@FindBy(xpath="(//input[contains(@type,'checkbox')])[2]")
	WebElement Subscribe_Checkbox;

	public	@FindBy(xpath="//div[text()='NEXT']")
	WebElement Next;

	//Action methods

	public void accept_All() 
	{
		Accept_All.click();
	}

	public void full_Name(String name)
	{
		Full_Name.sendKeys(name);
	}

//	public void country() throws InterruptedException
//	{
//		Actions action = new Actions(driver);
//		action.moveToElement(Country).click().sendKeys("Switzerland").build().perform();
//		Switzerland.click(); 
//	}

	public void mobile_Number(String mobilenumber)
	{
		Mobile_Number.sendKeys(mobilenumber);
	}

	public void pincode(String mobilenumber)
	{
		Pincode.sendKeys(mobilenumber);
	}

	public void email(String email)
	{
		Email.sendKeys(email);
	}

	public void consent_Checkbox()
	{
		Consent_Checkbox.click();
	}

	public void subscribe_Checkbox()
	{
		Subscribe_Checkbox.click();
	}

	public void next()
	{
		Next.click();
	}

}
