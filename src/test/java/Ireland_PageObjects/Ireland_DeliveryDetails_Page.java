package Ireland_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import Ireland_BaseClasses.Ireland_Basepage;

public class Ireland_DeliveryDetails_Page extends Ireland_Basepage {

	//Constructor

	public Ireland_DeliveryDetails_Page(WebDriver driver)
	{
		super(driver);
	}

	//locators
	public @FindBy(xpath="//input[@placeholder='FULL NAME']")
	WebElement Enter_Name;

	public @FindBy(xpath="//input[@placeholder='PHONE NUMBER']")
	WebElement Enter_Phone_Number;

	public @FindBy(xpath="//input[@placeholder='POSTAL CODE']")
	WebElement Enter_Postal_Code;

	public @FindBy(xpath="//input[@type='checkbox']")
	WebElement Check_Box;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div[1]/div[2]/img")
	WebElement Proceed_Button;

	public @FindBy(xpath="//*[@id=\"__next\"]/div/div[2]/div/div[1]/div[1]/div[4]/div[2]/img")
	WebElement Configure_Your_Ride;

	public @FindBy(xpath="(//div[text()='SIGN OUT'])[1]")
	WebElement Sign_Out;


	//Action Methods

	public void enter_Name(String name) {
		Enter_Name.sendKeys(name);
	}

	public void enter_Phone_Number(String phonenumber) {
		Enter_Phone_Number.sendKeys(phonenumber);
	}

	public void enter_Postal_Code(String postalcode) {
		Enter_Postal_Code.sendKeys(postalcode);
	}


	public void check_Box() {
		Check_Box.click();
	}

	public void proceed_Button() {
		Proceed_Button.click();
	}

	public void configure_Your_Ride() {
		Configure_Your_Ride.click();
	}

	public void sign_Out() {
		Sign_Out.click();
	}
}
