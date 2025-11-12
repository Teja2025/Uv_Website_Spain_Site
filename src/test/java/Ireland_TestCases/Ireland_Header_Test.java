package Ireland_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Ireland_BaseClasses.Ireland_BaseClass;
import Ireland_PageObjects.Ireland_Header;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class Ireland_Header_Test extends Ireland_BaseClass{
	
	Ireland_Header ireland_Header;
	

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/ie");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_Header=new Ireland_Header(driver); 
	} 


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void accept_All()
	{
		ireland_Header.accept_All();
	}
	
	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void F77_Mach2() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.F77_Mach2);
		waitForElementToBeClickable(ireland_Header.F77_Mach2);
		ireland_Header.f77_Mach2();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	

	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void Smart_Tech() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Smart_Tech);
		waitForElementToBeClickable(ireland_Header.Smart_Tech);
		ireland_Header.smart_Tech();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Uv_Racing() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Uv_Racing);
		waitForElementToBeClickable(ireland_Header.Uv_Racing);
		ireland_Header.uv_Racing();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void About_Us() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.About_Us);
		waitForElementToBeClickable(ireland_Header.About_Us);
		ireland_Header.about_Us();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Discover()throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Discover);
		waitForElementToBeClickable(ireland_Header.Discover);
		ireland_Header.discover();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Locate_Us()throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Locate_Us);
		waitForElementToBeClickable(ireland_Header.Locate_Us);
		ireland_Header.locate_Us();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 7)
	@Feature("")
	@Description("")
	public void Press() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Discover);
		waitForElementToBeClickable(ireland_Header.Discover);
		ireland_Header.discover();
		Thread.sleep(3000);
		waitForElementToBeVisible(ireland_Header.Press);
		waitForElementToBeClickable(ireland_Header.Press);
		ireland_Header.press();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 8)
	@Feature("")
	@Description("")
	public void Book_Test_Ride() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Book_Test_Ride);
		waitForElementToBeClickable(ireland_Header.Book_Test_Ride);
		ireland_Header.book_Test_Ride();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority = 9)
	@Feature("")
	@Description("")
	public void Configure() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Configure);
		waitForElementToBeClickable(ireland_Header.Configure);
		ireland_Header.configure();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}


	@Test(description="",priority = 10)
	@Feature("")
	@Description("")
	public void Country_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 11)
	@Feature("")
	@Description("")
	public void Nepal_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Nepal_Dropdown);
		waitForElementToBeClickable(ireland_Header.Nepal_Dropdown);
		ireland_Header.nepal_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 12)
	@Feature("")
	@Description("")
	public void India_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.India_Dropdown);
		waitForElementToBeClickable(ireland_Header.India_Dropdown);
		ireland_Header.india_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);

	}

	@Test(description="",priority = 13)
	@Feature("")
	@Description("")
	public void Germany_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Germany_Dropdown);
		waitForElementToBeClickable(ireland_Header.Germany_Dropdown);
		ireland_Header.germany_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 14)
	@Feature("")
	@Description("")
	public void Italy_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Italy_Dropdown);
		waitForElementToBeClickable(ireland_Header.Italy_Dropdown);
		ireland_Header.italy_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 15)
	@Feature("")
	@Description("")
	public void Netherlands_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Netherlands_Dropdown);
		waitForElementToBeClickable(ireland_Header.Netherlands_Dropdown);
		ireland_Header.netherlands_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 16)
	@Feature("")
	@Description("")
	public void Belgium_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Belgium_Dropdown);
		waitForElementToBeClickable(ireland_Header.Belgium_Dropdown);
		ireland_Header.belgium_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 17)
	@Feature("")
	@Description("")
	public void United_Kingdom_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.United_Kingdom_Dropdown);
		waitForElementToBeClickable(ireland_Header.United_Kingdom_Dropdown);
		ireland_Header.united_Kingdom_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 18)
	@Feature("")
	@Description("")
	public void Ireland_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Ireland_Dropdown);
		waitForElementToBeClickable(ireland_Header.Ireland_Dropdown);
		ireland_Header.ireland_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 19)
	@Feature("")
	@Description("")
	public void France_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.France_Dropdown);
		waitForElementToBeClickable(ireland_Header.France_Dropdown);
		ireland_Header.france_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 20)
	@Feature("")
	@Description("")
	public void Spain_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Spain_Dropdown);
		waitForElementToBeClickable(ireland_Header.Spain_Dropdown);
		ireland_Header.spain_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 21)
	@Feature("")
	@Description("")
	public void Portugal_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Portugal_Dropdown);
		waitForElementToBeClickable(ireland_Header.Portugal_Dropdown);
		ireland_Header.portugal_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 22)
	@Feature("")
	@Description("")
	public void Austria_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Austria_Dropdown);
		waitForElementToBeClickable(ireland_Header.Austria_Dropdown);
		ireland_Header.austria_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 23)
	@Feature("")
	@Description("")
	public void Luxembourg_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Luxembourg_Dropdown);
		waitForElementToBeClickable(ireland_Header.Luxembourg_Dropdown);
		ireland_Header.luxembourg_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}
	
	@Test(description="",priority = 24)
	@Feature("")
	@Description("")
	public void Switzerland_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Switzerland_Dropdown);
		waitForElementToBeClickable(ireland_Header.Switzerland_Dropdown);
		ireland_Header.switzerland_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 25)
	@Feature("")
	@Description("")
	public void Global_Dropdown() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Country_Dropdown);
		waitForElementToBeClickable(ireland_Header.Country_Dropdown);
		ireland_Header.country_Dropdown();
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_Header.Global_Dropdown);
		waitForElementToBeClickable(ireland_Header.Global_Dropdown);
		ireland_Header.global_Dropdown();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}

	@Test(description="",priority = 26)
	@Feature("")
	@Description("")
	public void Sign_In() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_Header.Discover);
		waitForElementToBeClickable(ireland_Header.Discover);
		ireland_Header.discover();
		Thread.sleep(3000);
		waitForElementToBeVisible(ireland_Header.Sign_In);
		waitForElementToBeClickable(ireland_Header.Sign_In);
		ireland_Header.sign_In();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

}
