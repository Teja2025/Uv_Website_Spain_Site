package Ireland_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Ireland_BaseClasses.Ireland_BaseClass;
import Ireland_PageObjects.Ireland_Testride_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class Ireland_Testride_Test extends Ireland_BaseClass{

	Ireland_Testride_Page ireland_Testride_Page;


	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/ie/testride");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_Testride_Page=new Ireland_Testride_Page(driver); 
	} 

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void accept_All()
	{
		ireland_Testride_Page.accept_All();
	}

	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Enter_Name() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Testride_Page.Enter_Name);
		ireland_Testride_Page.enter_Name("6576gfgfv");
		Thread.sleep(2000);
		ireland_Testride_Page.Enter_Name.clear();
		Thread.sleep(2000);
		ireland_Testride_Page.enter_Name("Testing");
	}

	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void Enter_Email() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Testride_Page.Enter_Email);
		ireland_Testride_Page.enter_Email("gtfygujgj.com");
		Thread.sleep(2000);
		ireland_Testride_Page.Enter_Email.clear();
		Thread.sleep(2000);
		ireland_Testride_Page.enter_Email("tejashwini.c@gmail.com");
	}

	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Mobile_Number() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Testride_Page.Mobile_Number);
		ireland_Testride_Page.mobile_Number("657667687gfgfv");
		Thread.sleep(2000);
		ireland_Testride_Page.Mobile_Number.clear();
		Thread.sleep(2000);
		ireland_Testride_Page.mobile_Number("815294639");
	}

	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void Enter_Pincode() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Testride_Page.Enter_Pincode);
		ireland_Testride_Page.enter_Pincode("65BHG");
		Thread.sleep(2000);
		ireland_Testride_Page.Enter_Pincode.clear();
		Thread.sleep(2000);
		ireland_Testride_Page.enter_Pincode("D02 X285");
		Thread.sleep(2000);
	}

	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Consent_Checkbox() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Testride_Page.Consent_Checkbox);
		ireland_Testride_Page.consent_Checkbox();
		Thread.sleep(2000);

	}

	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Subscribe_Checkbox() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Testride_Page.Subscribe_Checkbox);
		ireland_Testride_Page.subscribe_Checkbox();
		Thread.sleep(2000);

	}

	@Test(description="",priority = 7)
	@Feature("")
	@Description("")
	public void Book_Button() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Testride_Page.Book_Button);
		ireland_Testride_Page.book_Button();
		Thread.sleep(2000);
	}

}
