package Ireland_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import Ireland_BaseClasses.Ireland_Basepage;


public class Ireland_FaqPage extends Ireland_Basepage {

		public  Ireland_FaqPage(WebDriver driver) {
			super(driver);
		}
		
		public @FindBy(xpath="//div[text()='ACCEPT ALL']")
		WebElement Accept_All;
		
		@FindBy(xpath="//h1[text()='Service']")
		WebElement Service; 
		
		@FindBy(xpath="//h1[text()='Sales']")
		WebElement Sales; 
		
		@FindBy(xpath="//h1[text()='Product']")
		WebElement Product; 
		
		@FindBy(xpath="(//h3[text()='Warranty'])[1]")
		WebElement Warranty; 
		
		@FindBy(xpath="(//h3[text()='Range'])[1]")
		WebElement Range; 
		
		@FindBy(xpath="(//h3[text()='Battery'])[1]")
		WebElement Battery;
		
		@FindBy(xpath="(//h3[text()='General'])[1]")
		WebElement General;
		
		@FindBy(xpath="(//h3[text()='F77 MACH 2'])[1]")
		WebElement F77_Mach2;
		
		public @FindBy(xpath="//a[text()='Configure']")
		WebElement Configure;
		
		public @FindBy(xpath="//a[text()='here']")
		WebElement Here_Smarttech;
		
		public void pageTitle()
		{
			String title=driver.getTitle();
			if(title.equals("Ultraviolette FAQs | Answers to Common Questions"))
			{
				System.out.println(title);
			}
			else
			{
				System.out.println("Actual title not matching with the expected title");
			}
		}
		
		public void accept_All() 
		{
			Accept_All.click();
		}
		
		public void  service()
		{
			 Service.click();
		}
		
		public void  sales()
		{
			Sales.click();
		}
		
		public void  product()
		{
			Product.click();
		}

		public void  warranty()
		{
			Warranty.click();
		}

		public void range()
		{
			Range.click();
		}
		
		public void battery()
		{
			Battery.click();
		}
		
		public void general()
		{
			General.click();
		}
		
		public void f77_Mach2()
		{
			F77_Mach2.click();
		}
		
		
		public void configure()
		{
			Configure.click();
		}
		
		public void here_Smarttech()
		{
			Here_Smarttech.click();
		}

}
