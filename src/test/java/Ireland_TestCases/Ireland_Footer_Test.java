package Ireland_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Ireland_BaseClasses.Ireland_BaseClass;
import Ireland_PageObjects.Ireland_Footer;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class Ireland_Footer_Test extends Ireland_BaseClass {

	Ireland_Footer ireland_Footer;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/ie/f77");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_Footer=new Ireland_Footer(driver); 
	}    

	//************F77***************

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void accept_All()
	{
		ireland_Footer.accept_All();
	}

	@Test(description="Verify that the Faqs footer link is visible, clickable, and directs the user correctly to the Faqs page.",priority = 1)
	@Feature("")
	@Description("Verify that the Faqs footer link is visible, clickable, and directs the user correctly to the Faqs page.")
	public void Faqs() throws InterruptedException
	{
		scrollToElement(ireland_Footer.Faqs);
		waitForElementToBeVisible(ireland_Footer.Faqs);
		waitForElementToBeClickable(ireland_Footer.Faqs);
		ireland_Footer.faqs();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	@Test(description="Verify that the Retail_Partnership footer link is visible, clickable, and directs the user correctly to the Retail_Partnership page.",priority = 2)
	@Feature("")
	@Description("Verify that the Retail_Partnership footer link is visible, clickable, and directs the user correctly to the Retail_Partnership page.")
	public void Location() throws InterruptedException
	{
		scrollToElement(ireland_Footer.Location);
		waitForElementToBeVisible(ireland_Footer.Location);
		waitForElementToBeClickable(ireland_Footer.Location);
		ireland_Footer.location();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	@Test(description="Verify that the Enquiry footer link is visible, clickable, and directs the user correctly to the Enquiry page.",priority = 3)
	@Feature("")
	@Description("Verify that the Enquiry footer link is visible, clickable, and directs the user correctly to the Enquiry page.")
	public void Enquiry() throws InterruptedException
	{
		scrollToElement(ireland_Footer.Enquiry);
		waitForElementToBeVisible(ireland_Footer.Enquiry);
		waitForElementToBeClickable(ireland_Footer.Enquiry);
		ireland_Footer.enquiry();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	
	@Test(description="Verify that the Retail_Partnership footer link is visible, clickable, and directs the user correctly to the Retail_Partnership page.",priority = 4)
	@Feature("")
	@Description("Verify that the Retail_Partnership footer link is visible, clickable, and directs the user correctly to the Retail_Partnership page.")
	public void Retail_Partnership() throws InterruptedException
	{
		scrollToElement(ireland_Footer.Retail_Partnership);
		waitForElementToBeVisible(ireland_Footer.Retail_Partnership);
		waitForElementToBeClickable(ireland_Footer.Retail_Partnership);
		ireland_Footer.retail_Partnership();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	//*******************Ultraviolette***************

	@Test(description="Verify that the About_Us footer link is visible, clickable, and directs the user correctly to the About_Us page.",priority = 5)
	@Feature("")
	@Description("Verify that the About_Us footer link is visible, clickable, and directs the user correctly to the About_Us page.")
	public void About() throws InterruptedException
	{
		scrollToElement(ireland_Footer.About);
		waitForElementToBeVisible(ireland_Footer.About);
		waitForElementToBeClickable(ireland_Footer.About);
		ireland_Footer.about();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	@Test(description="Verify that the About_Us footer link is visible, clickable, and directs the user correctly to the About_Us page.",priority = 6)
	@Feature("")
	@Description("Verify that the About_Us footer link is visible, clickable, and directs the user correctly to the About_Us page.")
	public void press() throws InterruptedException
	{
		scrollToElement(ireland_Footer.Press);
		waitForElementToBeVisible(ireland_Footer.Press);
		waitForElementToBeClickable(ireland_Footer.Press);
		ireland_Footer.about();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Contact footer link is visible, clickable, and directs the user correctly to the Contact page.",priority = 7)
	@Feature("")
	@Description("Verify that the Contact footer link is visible, clickable, and directs the user correctly to the Contact page.")
	public void Contact() throws InterruptedException
	{
		scrollToElement(ireland_Footer.Contact);
		waitForElementToBeVisible(ireland_Footer.Contact);
		waitForElementToBeClickable(ireland_Footer.Contact);
		ireland_Footer.contact();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}	

	//***********Legal*************

	@Test(description="Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.",priority = 8)
	@Feature("")
	@Description("Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.")
	public void Privacy_Notice() throws InterruptedException
	{
		scrollToElement(ireland_Footer.Privacy_Notice);
		waitForElementToBeVisible(ireland_Footer.Retail_Partnership);
		waitForElementToBeClickable(ireland_Footer.Retail_Partnership);
		parentToSwitch(ireland_Footer.Privacy_Notice);
		Thread.sleep(3000);
	}


	@Test(description="Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.",priority = 9)
	@Feature("")
	@Description("Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.")
	public void Cookie_Notice() throws InterruptedException
	{
		scrollToElement(ireland_Footer.Cookie_Notice);
		waitForElementToBeVisible(ireland_Footer.Cookie_Notice);
		waitForElementToBeClickable(ireland_Footer.Cookie_Notice);
		parentToSwitch(ireland_Footer.Cookie_Notice);
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.",priority = 10)
	@Feature("")
	@Description("Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.")
	public void Cookie_Settings() throws InterruptedException
	{
		scrollToElement(ireland_Footer.Cookie_Settings);
		waitForElementToBeVisible(ireland_Footer.Cookie_Settings);
		waitForElementToBeClickable(ireland_Footer.Cookie_Settings);
		ireland_Footer.cookie_Settings();	
		Thread.sleep(3000);
		ireland_Footer.cookie_Settings_Close_Button();	
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Terms_Of_Use footer link is visible, clickable, and that the Terms_Of_Use PDF loads properly.",priority = 11)
	@Feature("")
	@Description("Verify that the Terms_Of_Use footer link is visible, clickable, and that the Terms_Of_Use PDF loads properly.")
	public void Terms_Of_Use() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Footer.Terms_Of_Use);
		waitForElementToBeClickable(ireland_Footer.Terms_Of_Use);
		parentToSwitch(ireland_Footer.Terms_Of_Use);
		Thread.sleep(3000);
	}	

	@Test(description="Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.",priority = 12)
	@Feature("")
	@Description("Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.")
	public void Manage_Consent() throws InterruptedException
	{
		scrollToElement(ireland_Footer.Manage_Consent);
		waitForElementToBeVisible(ireland_Footer.Manage_Consent);
		waitForElementToBeClickable(ireland_Footer.Manage_Consent);
		ireland_Footer.manage_Consent();	
		Thread.sleep(3000);
		ireland_Footer.signIn_Back_Button();
		Thread.sleep(3000);
	}
	
	//*********Social***********

	@Test(description="Verify that the Instagram footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Instagram page.",priority = 13)
	@Feature("")
	@Description("Verify that the Instagram footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Instagram page.")
	public void  Instagram() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Footer.Instagram);	
		waitForElementToBeClickable(ireland_Footer.Instagram);
		ireland_Footer.instagram();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the You_Tube footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette You_Tube page.",priority = 14)
	@Feature("")
	@Description("Verify that the You_Tube footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette You_Tube page.")
	public void  You_Tube() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Footer.You_Tube);
		waitForElementToBeClickable(ireland_Footer.You_Tube);	
		ireland_Footer.you_Tube();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	@Test(description="Verify that the Twitter footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Twitter page.",priority = 15)
	@Feature("")
	@Description("Verify that the Twitter footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Twitter page.")
	public void Twitter() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Footer.Twitter);
		waitForElementToBeClickable(ireland_Footer.Twitter);		
		ireland_Footer.twitter();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Linked_In footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Linked_In page.",priority = 16)
	@Feature("")
	@Description("Verify that the Linked_In footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Linked_In page.")
	public void  Linked_In() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Footer.Linked_In);
		waitForElementToBeClickable(ireland_Footer.Linked_In);	
		ireland_Footer.linked_In();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
}
