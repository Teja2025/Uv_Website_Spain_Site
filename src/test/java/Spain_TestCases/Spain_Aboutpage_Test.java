package Spain_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Spain_BaseClasses.Spain_BaseClass;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class Spain_Aboutpage_Test extends Spain_BaseClass{

	Ireland_About_Page ireland_About_Page;

	@BeforeClass
	public void setup() 
	{
		driver.get("https://www.ultraviolette.com/ie/about");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_About_Page= new Ireland_About_Page(driver);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority=0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		ireland_About_Page.pageTitle();
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 1)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void accept_All()
	{
		ireland_About_Page.accept_All();
	}
	
	@Test(description="The actual page heading perfectly matches the expected page heading.",priority=2)
	@Feature("PageHeading")
	@Description("The actual page heading perfectly matches the expected page heading.")
	public void PageHeading() throws InterruptedException
	{
		ireland_About_Page. pageHeading();
		scrollToElement(ireland_About_Page.Footer_Logo);
		Thread.sleep(3000);
		scrollToElement(ireland_About_Page.Page_Heading);
		Thread.sleep(3000);
	}
}
