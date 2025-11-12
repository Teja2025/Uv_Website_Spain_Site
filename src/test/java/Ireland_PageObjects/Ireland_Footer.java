package Ireland_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Ireland_BaseClasses.Ireland_Basepage;

public class Ireland_Footer extends Ireland_Basepage{

	//Constructor
	public  Ireland_Footer (WebDriver driver)
	{
		super(driver);
	}

	//Locators
	
	//**********F77*********
	
	public @FindBy(xpath="//div[text()='ACCEPT ALL']")
	WebElement Accept_All;

	public @FindBy(xpath="//a[text()='FAQ’s']")
	WebElement Faqs;
	
	public @FindBy(xpath="//a[text()='Locations']")
	WebElement Location;

	public @FindBy(xpath="//a[text()='Enquiry']")
	WebElement Enquiry;

	public @FindBy(xpath="//a[text()='Retail Partnership']")
	WebElement Retail_Partnership;

	//**********Ultraviolette*********

	public @FindBy(xpath="//a[text()='About']")
	WebElement About;
	
	public @FindBy(xpath="(//a[text()='Press'])[2]")
	WebElement Press;

	public @FindBy(xpath="//a[text()='Contact']")
	WebElement Contact;

	//**********Legal*************

	public @FindBy(xpath="//a[text()='Privacy Notice']")
	WebElement Privacy_Notice;

	public @FindBy(xpath="//a[text()='Cookie Notice']")
	WebElement Cookie_Notice;

	public @FindBy(xpath="//span[text()='Cookie Settings']")
	WebElement Cookie_Settings;

	public @FindBy(xpath="/html/body/div[3]/div[2]/div/div/div[1]/img")
	WebElement Cookie_Settings_Close_Button;

	public @FindBy(xpath="//a[text()='Terms Of Use']")
	WebElement Terms_Of_Use;

	public @FindBy(xpath="//a[text()='Manage Your Data Consent']")
	WebElement Manage_Consent;
	
	public @FindBy(xpath="//div[text()='Back']")
	WebElement SignIn_Back_Button;
	

	//*******Social********

	public @FindBy(xpath="//a[text()='Instagram']")
	WebElement Instagram;

	public @FindBy(xpath="//a[text()='YouTube']")
	WebElement You_Tube;

	public @FindBy(xpath="//a[text()='Twitter']")
	WebElement Twitter;

	public @FindBy(xpath="//a[text()='LinkedIn']")
	WebElement Linked_In;


	//*********F77**********
	
	public void accept_All() 
	{
		Accept_All.click();
	}
	
	public void faqs()
	{
		Faqs.click();
	}
	
	public void location()
	{
		Location.click();
	}
	
	public void enquiry()
	{
		Enquiry.click();
	}
	
	public void retail_Partnership()
	{
		Retail_Partnership.click();
	}
	
	//**********Ultraviolette*********
	

	public void about()
	{
		About.click();
	}

	public void press()
	{
		Press.click();
	}
	
	public void contact()
	{
		Contact.click();
	}

	//*******Legal********

	public void privacy_Notice()
	{
		Privacy_Notice.click();
	}

	public void cookie_Notice()
	{
		Cookie_Notice.click();
	}

	public void cookie_Settings()
	{
		Cookie_Settings.click();
	}

	public void cookie_Settings_Close_Button()
	{
		Cookie_Settings_Close_Button.click();
	}

	public void terms_Of_Use()
	{
		Terms_Of_Use.click();
	}

	public void manage_Consent()
	{
		Manage_Consent.click();
	}
	
	public void signIn_Back_Button()
	{
		SignIn_Back_Button.click();
	}
		
	//*******Social********

	public void  instagram()
	{
		Instagram.click();
	}

	public void  you_Tube()
	{
		You_Tube.click();
	}
	
	public void linked_In()
	{
		Linked_In.click();
	}

	public void twitter()
	{
		Twitter.click();
	}	
}
