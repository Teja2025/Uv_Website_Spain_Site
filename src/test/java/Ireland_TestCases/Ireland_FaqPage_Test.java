package Ireland_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Ireland_BaseClasses.Ireland_BaseClass;
import Ireland_PageObjects.Ireland_FaqPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class Ireland_FaqPage_Test extends Ireland_BaseClass{
	
	Ireland_FaqPage ireland_FaqPage;
	
	@BeforeClass
	public void setup() 
	{
		driver.get("https://www.ultraviolette.com/ie/faq");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_FaqPage= new Ireland_FaqPage(driver);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority= 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		ireland_FaqPage.pageTitle();
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 1)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void accept_All() throws InterruptedException
	{
		ireland_FaqPage.accept_All();
		Thread.sleep(1000);
		
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 2)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Service() throws InterruptedException
	{
		ireland_FaqPage.service();
		Thread.sleep(1000);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 3)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Sales() throws InterruptedException
	{
		ireland_FaqPage.sales();
		Thread.sleep(1000);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 4)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void  Product() throws InterruptedException
	{
		ireland_FaqPage.product();
		Thread.sleep(1000);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 5)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Warranty() throws InterruptedException
	{
		ireland_FaqPage.warranty();
		Thread.sleep(1000);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 6)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Range() throws InterruptedException
	{
		ireland_FaqPage.range();
		Thread.sleep(1000);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 7)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Battery() throws InterruptedException
	{
		ireland_FaqPage.battery();
		Thread.sleep(1000);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 8)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void General() throws InterruptedException
	{
		ireland_FaqPage.general();
		Thread.sleep(1000);
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 9)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void F77_Mach2() throws InterruptedException
	{
		ireland_FaqPage.f77_Mach2();
		Thread.sleep(1000);
	}
	
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 10)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Configure() throws InterruptedException
	{
		parentToSwitch(ireland_FaqPage.Configure);
		Thread.sleep(1000);
			
	}
	
	@Test(description="The actual page title perfectly matches the expected page title.",priority = 11)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void Here_Smarttech() throws InterruptedException
	{
		parentToSwitch(ireland_FaqPage.Here_Smarttech);
		Thread.sleep(1000);
		
	}

}
