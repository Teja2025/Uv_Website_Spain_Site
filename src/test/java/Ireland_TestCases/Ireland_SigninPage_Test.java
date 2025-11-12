package Ireland_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Ireland_BaseClasses.Ireland_BaseClass;
import Ireland_PageObjects.Ireland_Signin_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class  Ireland_SigninPage_Test extends  Ireland_BaseClass {

	 Ireland_Signin_Page  ireland_Signin_Page;


	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/ie/signin");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_Signin_Page=new Ireland_Signin_Page(driver); 
	}  


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle() throws InterruptedException
	{
		ireland_Signin_Page.pageTitle();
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
		ireland_Signin_Page.enter_Email("tewipo2645@foxroids.com");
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
		Thread.sleep(5000);	
		ireland_Signin_Page.proceed_Button();
	}

}
