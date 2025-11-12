package Ireland_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import Ireland_BaseClasses.Ireland_Basepage;

public class Ireland_Signin_Page extends Ireland_Basepage{

	//Constructor

	public Ireland_Signin_Page(WebDriver driver)
	{
		super(driver);
	}

	//Locater

	public @FindBy(xpath="//div[text()='ACCEPT ALL']")
	WebElement Accept_All;

	public @FindBy(xpath="(//input[@placeholder='ENTER EMAIL'])[1]")
	WebElement Enter_Email;

	public @FindBy(xpath="(//input[contains(@type,'checkbox')])[1]")
	WebElement Consent_Checkbox;

	public @FindBy(xpath="(//input[contains(@type,'checkbox')])[2]")
	WebElement Subscribe_Button;

	public @FindBy(xpath="//div[text()='PROCEED']")
	WebElement Proceed_Button;

	// Action methods 

	public void accept_All() 
	{
		Accept_All.click();
	}

	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("Ultraviolette Automotive | Sign In"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}

	public void enter_Email(String email) {
		Enter_Email.sendKeys(email);	
	}

	public void consent_Checkbox()
	{
		Consent_Checkbox.click();
	}

	public void subscribe_Button()
	{
		Subscribe_Button.click();
	}

	public void proceed_Button()
	{
		Proceed_Button.click();
	}


}
