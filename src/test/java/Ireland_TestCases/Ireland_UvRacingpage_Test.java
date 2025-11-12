package Ireland_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Ireland_BaseClasses.Ireland_BaseClass;
import Ireland_PageObjects.Ireland_Uvracing_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class Ireland_UvRacingpage_Test extends Ireland_BaseClass {
	
	Ireland_Uvracing_Page ireland_Uvracing_Page;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/ie/f99");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_Uvracing_Page=new Ireland_Uvracing_Page(driver); 
	} 
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void accept_All()
	{
		ireland_Uvracing_Page.accept_All();
	}
	

	@Test(description="",priority = 1)
	@Feature("PageTitle")
	@Description("")
	public void Landing_Page_Play_Video_Button() throws InterruptedException
	{
		ireland_Uvracing_Page.landing_Page_Play_Video_Button();
		waitForElementToBeClickable(ireland_Uvracing_Page.Landing_Page_Play_Video_Button);
		Thread.sleep(3000);

	}

	@Test(description="",priority = 2)
	@Feature("PageTitle")
	@Description("")
	public void Landing_Page_Video_Close_Button() throws InterruptedException
	{
		waitForElementToBeClickable(ireland_Uvracing_Page.Landing_Page_Video_Close_Button);
		ireland_Uvracing_Page.landing_Page_Video_Close_Button();
		//waitForElementToBeClickable(uvRacingPage.Landing_Page_Video_Close_Button);
		//Thread.sleep(3000);
	}

	@Test(description="",priority = 3)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling1() throws InterruptedException
	{
		scrollToElement(ireland_Uvracing_Page.Image_1st);
		Thread.sleep(3000);

	}
	@Test(description="",priority = 4)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling2() throws InterruptedException
	{
		scrollToElement(ireland_Uvracing_Page.Images_2nd);
		Thread.sleep(3000);
	}


	@Test(description="",priority = 5)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling3() throws InterruptedException
	{
		scrollToElement(ireland_Uvracing_Page.F99_Values);
		Thread.sleep(3000);
	}


	@Test(description="",priority = 6)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling4() throws InterruptedException
	{

		scrollToElement(ireland_Uvracing_Page.Image_4th);
		Thread.sleep(3000);
	}

	@Test(description="",priority = 7)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling5() throws InterruptedException
	{

		scrollToElement(ireland_Uvracing_Page.F99_Track_Spec);
		Thread.sleep(3000);
	}

	@Test(description="",priority = 8)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling6() throws InterruptedException
	{
		scrollToElement(ireland_Uvracing_Page.The_Apex_Predator);
		Thread.sleep(3000);

	}

	@Test(description="",priority = 9)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling7() throws InterruptedException
	{
		scrollToElement(ireland_Uvracing_Page.Active_Aerodynamics);
		Thread.sleep(3000);

	}

	@Test(description="",priority = 10)
	@Feature("PageTitle")
	@Description("")
	public void Scrolling8() throws InterruptedException
	{
		scrollToElement(ireland_Uvracing_Page.Sortie_Never_Ends);
		Thread.sleep(3000);


	}

	@Test(description="",priority = 11)
	@Feature("PageTitle")
	@Description("")
	public void Iam_Interested_Button() throws InterruptedException
	{
		ireland_Uvracing_Page.iam_Interested_Button();
		Thread.sleep(3000);
		navigateback();
	}

}
