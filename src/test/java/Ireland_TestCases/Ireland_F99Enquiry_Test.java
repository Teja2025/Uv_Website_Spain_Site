package Ireland_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Ireland_BaseClasses.Ireland_BaseClass;
import Ireland_PageObjects.Ireland_F99Enquiry_page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class Ireland_F99Enquiry_Test extends Ireland_BaseClass{
	
	 Ireland_F99Enquiry_page  ireland_F99Enquiry_page;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/ie/f99/enquiry");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_F99Enquiry_page=new Ireland_F99Enquiry_page(driver); 
	} 
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void accept_All()
	{
		ireland_F99Enquiry_page.accept_All();
	}


	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Full_Name() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_F99Enquiry_page.Full_Name);
		ireland_F99Enquiry_page.full_Name("T654756");
		Thread.sleep(3000);
		ireland_F99Enquiry_page.Full_Name.clear();
		Thread.sleep(3000);
		ireland_F99Enquiry_page.full_Name("Testing");
	}

//	@Test(description="",priority = 2)
//	@Feature("")
//	@Description("")
//	public void Country() throws InterruptedException
//	{
//		waitForElementToBeClickable(netherlands_F99Enquiry_page.Country);
//		netherlands_F99Enquiry_page.country();
//		Thread.sleep(3000);
//
//	}

	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void mobile_Number() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_F99Enquiry_page.Mobile_Number);
		ireland_F99Enquiry_page.mobile_Number("666666666666666666");
		Thread.sleep(3000);
		ireland_F99Enquiry_page.Mobile_Number.clear();
		Thread.sleep(3000);
		ireland_F99Enquiry_page.mobile_Number("815294639");
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Pincode() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_F99Enquiry_page.Pincode);
		ireland_F99Enquiry_page.pincode("hfuy65677");
		ireland_F99Enquiry_page.Pincode.clear();
		Thread.sleep(3000);
		ireland_F99Enquiry_page.pincode("D02 X285");
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void Email() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_F99Enquiry_page.Email);
		ireland_F99Enquiry_page.email("fctrfv.com");
		ireland_F99Enquiry_page.Email.clear();
		Thread.sleep(3000);
		ireland_F99Enquiry_page.email("tejashwini.c@ultraviolette.com");
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Consent_Checkbox() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_F99Enquiry_page.Next);
		ireland_F99Enquiry_page.consent_Checkbox();
	}
	
	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Subscribe_Checkbox() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_F99Enquiry_page.Next);
		ireland_F99Enquiry_page.subscribe_Checkbox();
	}
	

	@Test(description="",priority = 7)
	@Feature("")
	@Description("")
	public void next() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_F99Enquiry_page.Next);
		ireland_F99Enquiry_page.next();
	}

}
