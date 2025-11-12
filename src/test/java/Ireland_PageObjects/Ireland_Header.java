package  Ireland_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import Ireland_BaseClasses.Ireland_Basepage;


public class  Ireland_Header extends Ireland_Basepage{

	//Constructor
	public Ireland_Header(WebDriver driver)
	{
		super(driver);
	}

	//Locators 

	public @FindBy(xpath="//div[text()='ACCEPT ALL']")
	WebElement Accept_All;

	public @FindBy(xpath="(//p[text()='F77'])[1]")
	WebElement F77_Mach2;

	public @FindBy(xpath="//p[text()='Smart Tech']")
	WebElement Smart_Tech;

	public @FindBy(xpath="//p[text()='UV Racing']")
	WebElement Uv_Racing;

	public @FindBy(xpath="//p[text()='About']")
	WebElement About_Us;

	public @FindBy(xpath="//P[text()='DISCOVER']")
	WebElement Discover;

	public @FindBy(xpath="//a[text()='Locate Us']")
	WebElement Locate_Us;

	public @FindBy(xpath="//a[text()='Press']")
	WebElement Press;

	public @FindBy(xpath="//a[text()='Sign In']")
	WebElement Sign_In;

	public @FindBy(xpath="//h1[text()='BOOK TEST RIDE']")
	WebElement Book_Test_Ride;

	public @FindBy(xpath="//span[text()='CONFIGURE']")
	WebElement Configure;

	public @FindBy(id="headlessui-menu-button-:r2:")
	WebElement Country_Dropdown;

	public @FindBy(xpath="//h2[text()='INDIA']")
	WebElement India_Dropdown;

	public @FindBy(xpath="//h2[text()='NEPAL']")
	WebElement Nepal_Dropdown;

	public @FindBy(xpath="//h2[text()='TÜRKIYE']")
	WebElement Turkiye_Dropdown;

	public @FindBy(xpath="//h2[text()='GERMANY']")
	WebElement Germany_Dropdown;

	public @FindBy(xpath="//h2[text()='ITALY']")
	WebElement Italy_Dropdown;

	public @FindBy(xpath="//h2[text()='Netherlands']")
	WebElement Netherlands_Dropdown;

	public @FindBy(xpath="//h2[text()='Belgium']")
	WebElement Belgium_Dropdown;

	public @FindBy(xpath="//h2[text()='United Kingdom']")
	WebElement United_Kingdom_Dropdown;

	public @FindBy(xpath="//h2[text()='Ireland']")
	WebElement Ireland_Dropdown;

	public @FindBy(xpath="//h2[text()='France']")
	WebElement France_Dropdown;

	public @FindBy(xpath="//h2[text()='Spain']")
	WebElement Spain_Dropdown;

	public @FindBy(xpath="//h2[text()='Portugal']")
	WebElement Portugal_Dropdown;

	public @FindBy(xpath="//h2[text()='Austria']")
	WebElement Austria_Dropdown;

	public @FindBy(xpath="//h2[text()='Luxembourg']")
	WebElement Luxembourg_Dropdown;

	public @FindBy(xpath="//h2[text()='Switzerland']")
	WebElement Switzerland_Dropdown;

	public @FindBy(xpath="//h2[text()='Global']")
	WebElement Global_Dropdown;


	//Action methods

	public void accept_All() 
	{
		Accept_All.click();
	}

	public void  f77_Mach2()
	{
		F77_Mach2.click();
	}

	public void smart_Tech()
	{
		Smart_Tech.click();
	}

	public void uv_Racing()
	{
		Uv_Racing.click();
	}

	public void discover()
	{
		Discover.click();
	}

	public void locate_Us()
	{
		Locate_Us.click();
	}


	public void about_Us()
	{
		About_Us.click();
	}

	public void press()
	{
		Press.click();
	}

	public void sign_In()
	{
		Sign_In.click();
	}

	public void book_Test_Ride()
	{
		Book_Test_Ride.click();
	}

	public void configure()
	{
		Configure.click();
	}

	public void country_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Country_Dropdown).click().perform();
		Thread.sleep(3000);
	}

	public void india_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(India_Dropdown).click().perform();
		Thread.sleep(3000);

	}

	public void nepal_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Nepal_Dropdown).click().perform();
		Thread.sleep(3000);

	}

	public void turkiye_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Turkiye_Dropdown).click().perform();
		Thread.sleep(3000);

	}

	public void germany_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Germany_Dropdown).click().perform();
		Thread.sleep(3000);

	}

	public void italy_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Italy_Dropdown).click().perform();
		Thread.sleep(3000);

	}

	public void netherlands_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Netherlands_Dropdown).click().perform();
		Thread.sleep(3000);

	}

	public void belgium_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Belgium_Dropdown).click().perform();
		Thread.sleep(3000);

	}

	public void united_Kingdom_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(United_Kingdom_Dropdown).click().perform();
		Thread.sleep(3000);

	}

	public void ireland_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Ireland_Dropdown).click().perform();
		Thread.sleep(3000);
	}

	public void france_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(France_Dropdown).click().perform();
		Thread.sleep(3000);	
	}

	public void spain_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Spain_Dropdown).click().perform();
		Thread.sleep(3000);
	}

	public void portugal_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Portugal_Dropdown).click().perform();
		Thread.sleep(3000);
	}

	public void austria_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Austria_Dropdown).click().perform();
		Thread.sleep(3000);
	}

	public void luxembourg_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Luxembourg_Dropdown).click().perform();
		Thread.sleep(3000);
	}

	public void switzerland_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Switzerland_Dropdown).click().perform();
		Thread.sleep(3000);
	}

	public void global_Dropdown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(Global_Dropdown).click().perform();
		Thread.sleep(3000);	
	}

}
