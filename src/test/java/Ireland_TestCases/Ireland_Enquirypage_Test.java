package Ireland_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Ireland_BaseClasses.Ireland_BaseClass;
import Ireland_PageObjects.Ireland_Enquiry_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class Ireland_Enquirypage_Test extends Ireland_BaseClass {
	
	Ireland_Enquiry_Page ireland_Enquiry_Page;
	
	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/ie/enquiry");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_Enquiry_Page=new Ireland_Enquiry_Page(driver); 
	} 
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void accept_All()
	{
		ireland_Enquiry_Page.accept_All();
	}


	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Select_One() throws InterruptedException
	{
		//waitForElementToBeClickable(germany_Enquirypage.Select_One);
		ireland_Enquiry_Page.select_One("F77 SUPERSTREET");

	}

	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void Select_Your_Query() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Enquiry_Page.Select_Your_Query);
		ireland_Enquiry_Page.select_Your_Query("Financing");
		Thread.sleep(4000);

	}
//
	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void enter_Name() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Enquiry_Page.Enter_Name);
		ireland_Enquiry_Page.enter_Name("Testing56576");
		Thread.sleep(3000);
		ireland_Enquiry_Page.Enter_Name.clear();
		Thread.sleep(3000);
		ireland_Enquiry_Page.enter_Name("Testing");
	}

//	@Test(description="",priority = 4)
//	@Feature("")
//	@Description("")
//	public void country() throws InterruptedException
//	{
//		waitForElementToBeClickable(netherlands_Enquiry_Page.Country);
//		netherlands_Enquiry_Page.country();
//		Thread.sleep(4000);
//
//	}

////	@Test(description="",priority = 4)
////	@Feature("")
////	@Description("")
////	public void State() throws InterruptedException
////	{
////		waitForElementToBeClickable(germany_Enquirypage.State);
////		germany_Enquirypage.state();
////		Thread.sleep(3000);
////
////	}
	
	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Enter_Phone_Number() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Enquiry_Page.Enter_Phone_Number);
		ireland_Enquiry_Page.enter_Phone_Number("5656t56776");
		Thread.sleep(3000);
		ireland_Enquiry_Page.Enter_Phone_Number.clear();
		Thread.sleep(3000);
		ireland_Enquiry_Page.enter_Phone_Number("815294639");

	}

	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Enter_Postal_Code() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Enquiry_Page.Enter_Postal_Code);
		ireland_Enquiry_Page.enter_Postal_Code("5656t");
		Thread.sleep(3000);
		ireland_Enquiry_Page.Enter_Postal_Code.clear();
		Thread.sleep(3000);
		ireland_Enquiry_Page.enter_Postal_Code("D02 X285");

	}

	@Test(description="",priority = 7)
	@Feature("")
	@Description("")
	public void Enter_Email_Id() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Enquiry_Page.Enter_Email_Id);
		ireland_Enquiry_Page.enter_Email_Id("fdryfc.com");
		Thread.sleep(3000);
		ireland_Enquiry_Page.Enter_Email_Id.clear();
		Thread.sleep(3000);
		ireland_Enquiry_Page.enter_Email_Id("tejashwini.c@ultraviolette.com");

	}
	
	@Test(description="",priority = 8)
	@Feature("")
	@Description("")
	public void consent_CheckBox()throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Enquiry_Page.Consent_CheckBox);
		ireland_Enquiry_Page.consent_CheckBox();

	}
	
	@Test(description="",priority = 9)
	@Feature("")
	@Description("")
	public void Subscribe_CheckBox() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Enquiry_Page.Subscribe_CheckBox);
		ireland_Enquiry_Page.subscribe_CheckBox();

	}

	@Test(description="",priority = 10)
	@Feature("")
	@Description("")
	public void next_Button() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Enquiry_Page.Next_Button);
		ireland_Enquiry_Page.next_Button();
		Thread.sleep(3000);
	}

}
