package Ireland_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import Ireland_BaseClasses.Ireland_Basepage;


public class Ireland_Press_Page extends Ireland_Basepage {

	//Constructor 
	public Ireland_Press_Page(WebDriver driver)
	{
		super(driver);
	}

	//Locators 
	public @FindBy(xpath="//div[text()='ACCEPT ALL']")
	WebElement Accept_All;

	// Top_News

	public @FindBy(xpath="//body//div//div[2]//div[2]//div[10]//div[1]")
	WebElement Read_More_Selector_Line10; 

	public @FindBy(xpath="(//a[contains(@class,'absolute bottom-0 right-0 w-32 h-[2.475rem] bg-white text-black text-center text-sm font-medium flex items-center justify-center m-[3.125rem] rounded-sm')][normalize-space()='Read more'])[10]")
	WebElement Read_More_Button10;

	public @FindBy(xpath="//body//div//div[2]//div[2]//div[9]//div[1]")
	WebElement Read_More_Selector_Line9;

	public @FindBy(xpath="(//a[contains(@class,'absolute bottom-0 right-0 w-32 h-[2.475rem] bg-white text-black text-center text-sm font-medium flex items-center justify-center m-[3.125rem] rounded-sm')][normalize-space()='Read more'])[9]")
	WebElement Read_More_Button9;

	public @FindBy(xpath="//body//div//div[2]//div[2]//div[8]//div[1]")
	WebElement Read_More_Selector_Line8;

	public @FindBy(xpath="(//a[contains(@class,'absolute bottom-0 right-0 w-32 h-[2.475rem] bg-white text-black text-center text-sm font-medium flex items-center justify-center m-[3.125rem] rounded-sm')][normalize-space()='Read more'])[8]")
	WebElement Read_More_Button8;

	public @FindBy(xpath="//body//div//div[2]//div[2]//div[7]//div[1]")
	WebElement Read_More_Selector_Line7;

	public @FindBy(xpath="(//a[contains(@class,'absolute bottom-0 right-0 w-32 h-[2.475rem] bg-white text-black text-center text-sm font-medium flex items-center justify-center m-[3.125rem] rounded-sm')][normalize-space()='Read more'])[7]")
	WebElement Read_More_Button7;

	public @FindBy(xpath="//body//div//div[2]//div[2]//div[6]//div[1]")
	WebElement Read_More_Selector_Line6;

	public @FindBy(xpath="(//a[contains(@class,'absolute bottom-0 right-0 w-32 h-[2.475rem] bg-white text-black text-center text-sm font-medium flex items-center justify-center m-[3.125rem] rounded-sm')][normalize-space()='Read more'])[6]")
	WebElement Read_More_Button6;

	public @FindBy(xpath="//body//div//div[2]//div[2]//div[5]//div[1]")
	WebElement Read_More_Selector_Line5;

	public @FindBy(xpath="(//a[contains(@class,'absolute bottom-0 right-0 w-32 h-[2.475rem] bg-white text-black text-center text-sm font-medium flex items-center justify-center m-[3.125rem] rounded-sm')][normalize-space()='Read more'])[5]")
	WebElement Read_More_Button5;

	public @FindBy(xpath="//body//div//div[2]//div[2]//div[4]//div[1]")
	WebElement Read_More_Selector_Line4;

	public @FindBy(xpath="(//a[contains(@class,'absolute bottom-0 right-0 w-32 h-[2.475rem] bg-white text-black text-center text-sm font-medium flex items-center justify-center m-[3.125rem] rounded-sm')][normalize-space()='Read more'])[4]")
	WebElement Read_More_Button4;

	public @FindBy(xpath="//body//div//div[2]//div[2]//div[3]//div[1]")
	WebElement Read_More_Selector_Line3;

	public @FindBy(xpath="(//a[contains(@class,'absolute bottom-0 right-0 w-32 h-[2.475rem] bg-white text-black text-center text-sm font-medium flex items-center justify-center m-[3.125rem] rounded-sm')][normalize-space()='Read more'])[3]")
	WebElement Read_More_Button3;

	public @FindBy(xpath="//body//div//section//div[2]//div[2]//div[2]//div[1]")
	WebElement Read_More_Selector_Line2;

	public @FindBy(xpath="//div[@id='card-1']//a[contains(@class,'absolute bottom-0 right-0 w-32 h-[2.475rem] bg-white text-black text-center text-sm font-medium flex items-center justify-center m-[3.125rem] rounded-sm')][normalize-space()='Read more']")
	WebElement Read_More_Button2;

	public @FindBy(xpath="//body/div/div/section/div[2]/div[2]/div[1]/div[1]")
	WebElement Read_More_Selector_Line1;

	public @FindBy(xpath="//a[contains(@href,'https://www.visordown.com/news/ultraviolette-arrives-uk-motomondo')]")
	WebElement Read_More_Button1;

	// Uv_Stories

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[1]/div[1]/img")
	WebElement Uv_Stories_1st_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[2]/div[1]/img")
	WebElement Uv_Stories_2nd_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[3]/div[1]/img")
	WebElement Uv_Stories_3rd_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[4]/div[1]/img")
	WebElement Uv_Stories_4th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[5]/div[1]/img")
	WebElement Uv_Stories_5th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[6]/div[1]/img")
	WebElement Uv_Stories_6th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[7]/div[1]/img")
	WebElement Uv_Stories_7th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[8]/div[1]/img")
	WebElement Uv_Stories_8th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[9]/div[1]/img")
	WebElement Uv_Stories_9th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[10]/div[1]/img")
	WebElement Uv_Stories_10th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[11]/div[1]/img")
	WebElement Uv_Stories_11th_Image;

	public @FindBy(xpath="(//img[@alt='story image'])[12]")
	WebElement Uv_Stories_12th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[13]/div[1]/img")
	WebElement Uv_Stories_13th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[14]/div[1]/img")
	WebElement Uv_Stories_14th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[15]/div[1]/img")
	WebElement Uv_Stories_15th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[16]/div[1]/img")
	WebElement Uv_Stories_16th_Image;

	public @FindBy(xpath="//*[@id=\"heading\"]/div[2]/div[17]/div[1]/img")
	WebElement Uv_Stories_17th_Image;

	public @FindBy(xpath="//div[text()='View more']")
	WebElement View_More_Button;

	// Award_Section

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[4]/div/div[2]/div[1]/div[1]/img")
	WebElement Award_Section;


	//  Read_More

	public @FindBy(xpath="//button[text()='Read More']")
	WebElement Read_More_Button;

	//  Choose_Your_Ride

	public @FindBy(xpath="//*[@id=\"__next\"]/div/section[5]/div/div[1]/button")
	WebElement Choose_Your_Ride_Button;



	//Action methods 

	public void accept_All() 
	{
		Accept_All.click();
	}

	//  Action_Methods

	public void pageTitle()
	{
		String title=driver.getTitle();
		if(title.equals("Ultraviolette Automotive | Press"))
		{
			System.out.println(title);	
		}
		else
		{
			System.out.println("Title not matching");
		}
	}

	public void read_More_Selector_Line10()
	{
		Read_More_Selector_Line10.click();
	}

	public void read_More_Selector_Line9()
	{
		Read_More_Selector_Line9.click();
	}

	public void read_More_Selector_Line8()
	{
		Read_More_Selector_Line8.click();
	}

	public void read_More_Selector_Line7()
	{
		Read_More_Selector_Line7.click();
	}

	public void read_More_Selector_Line6()
	{
		Read_More_Selector_Line6.click();
	}

	public void read_More_Selector_Line5()
	{
		Read_More_Selector_Line5.click();
	}

	public void read_More_Selector_Line4()
	{
		Read_More_Selector_Line4.click();
	}

	public void read_More_Selector_Line3()
	{
		Read_More_Selector_Line3.click();
	}

	public void read_More_Selector_Line2()
	{
		Read_More_Selector_Line2.click();
	}

	public void read_More_Selector_Line1()
	{
		Read_More_Selector_Line1.click();
	}
	public void read_More_Button1()
	{
		Read_More_Button1.click();
	}

	public void view_More_Button()
	{
		View_More_Button.click();
	}

	public void read_More_Button()
	{
		Read_More_Button.click();
	}

	public void choose_Your_Ride_Button()
	{
		Choose_Your_Ride_Button.click();

	}

}
