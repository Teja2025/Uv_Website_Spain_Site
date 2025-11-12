package Ireland_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Ireland_BaseClasses.Ireland_BaseClass;
import Ireland_PageObjects.Ireland_DeliveryDetails_Page;
import Ireland_PageObjects.Ireland_Signin_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class Ireland_DeliveryDetailsPage_Test extends Ireland_BaseClass {
	Ireland_Signin_Page ireland_Signin_Page;
	Ireland_DeliveryDetails_Page ireland_DeliveryDetails_Page;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/ie/signin");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_Signin_Page=new Ireland_Signin_Page(driver); 
		ireland_DeliveryDetails_Page=new Ireland_DeliveryDetails_Page(driver); 
	}  


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 1)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void accept_All()
	{
		ireland_Signin_Page.accept_All();
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 2)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Enter_Email()
	{
		ireland_Signin_Page.enter_Email("hocomol735@fogdiver.com");
	}

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 3)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Consent_Checkbox()
	{
		ireland_Signin_Page.consent_Checkbox();
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 4)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Subscribe_Button()
	{
		ireland_Signin_Page.subscribe_Button();
	}


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 5)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Proceed_Button() throws InterruptedException
	{
		ireland_Signin_Page.proceed_Button();
		Thread.sleep(6000);	
		ireland_Signin_Page.proceed_Button();
		Thread.sleep(6000);
	}

	@Test(description=".",priority = 6)
	@Feature("")
	@Description("")
	public void enter_Name() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_DeliveryDetails_Page.Enter_Name);
		ireland_DeliveryDetails_Page.enter_Name("Testing");
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 8)
	@Feature("")
	@Description("")
	public void enter_Phone_Number() throws InterruptedException
	{
		ireland_DeliveryDetails_Page.enter_Phone_Number("576565");
		ireland_DeliveryDetails_Page.Enter_Phone_Number.clear();
		Thread.sleep(3000);
		ireland_DeliveryDetails_Page.enter_Phone_Number("815294639");
	}
	
	@Test(description=".",priority = 9)
	@Feature("")
	@Description("")
	public void enter_Postal_Code() throws InterruptedException
	{
		ireland_DeliveryDetails_Page.enter_Postal_Code("57656TT5");
		Thread.sleep(3000);
		ireland_DeliveryDetails_Page.Enter_Postal_Code.clear();
		Thread.sleep(3000);
		ireland_DeliveryDetails_Page.enter_Postal_Code("D02 X285");
	}

	@Test(description=".",priority = 10)
	@Feature("")
	@Description("")
	public void check_Box()
	{
		ireland_DeliveryDetails_Page.check_Box();
	}

	@Test(description=".",priority = 11)
	@Feature("")
	@Description("")
	public void proceed_Button() throws InterruptedException
	{
		ireland_DeliveryDetails_Page.proceed_Button();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 12)
	@Feature("")
	@Description("")
	public void Configure_Your_Ride() throws InterruptedException 
	{
		waitForElementToBeVisible(ireland_DeliveryDetails_Page.Configure_Your_Ride);
		ireland_DeliveryDetails_Page.configure_Your_Ride();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 13)
	@Feature("")
	@Description("")
	public void Sign_Out() throws InterruptedException
	{
		ireland_DeliveryDetails_Page.sign_Out();
		Thread.sleep(3000);
	}

}
