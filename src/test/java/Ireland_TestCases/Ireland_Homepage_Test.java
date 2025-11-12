package Ireland_TestCases;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Ireland_BaseClasses.Ireland_BaseClass;
import Ireland_PageObjects.Ireland_HomePage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;

public class Ireland_Homepage_Test extends Ireland_BaseClass {
	
	Ireland_HomePage ireland_HomePage;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/ie/f77");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ireland_HomePage=new Ireland_HomePage(driver); 
	}  


 	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
 		ireland_HomePage.pageTitle();
	}

	// Info and caution pop up is pending 

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 1)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void accept_All()
	{
		ireland_HomePage.accept_All();
	}

   @Test(description="The 'Book Your F77' Button is clickable and successfully navigates to the corresponding configure page.",priority=2)
	@Feature("Book your f77 button")
	@Description("The 'Book Your F77' Button is clickable and successfully navigates to the corresponding configure page.")
	public void F77Button() throws InterruptedException
	{
	   ireland_HomePage.f77Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);	
	}


	@Test(description="The 'Tech park video' play butyon is clickable and After clicking the play button, the video starts playing.",priority=3)
	@Feature("Tech park video play button")
	@Description("The 'Tech park video' play butyon is clickable and After clicking the play button, the video starts playing.")
	public void TechParkVideo() throws InterruptedException
	{
		scrollToElement(ireland_HomePage.Tech_park_video);
		ireland_HomePage.techParkVideo();
		Thread.sleep(3000);
		ireland_HomePage.techParkvideoMuteButton();
		Thread.sleep(3000);
		ireland_HomePage.techparkvideoReplayButton();
		Thread.sleep(3000);

	}

	@Test(description="The F77 superstreet 'STREET' button is clickable and successfully navigates to the corresponding configure page.",priority=4)
	@Feature("F77 superstreet 'STREET' button")
	@Description("The F77 superstreet 'STREET' button is clickable and successfully navigates to the corresponding configure page.")
	public void StreetButton() throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.Street_Button);
		ireland_HomePage.streetButton();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);	
	}



	@Test(description="The F77 Mach 2 'SPORT' button is clickable and successfully navigates to the corresponding configure page.",priority=5)
	@Feature("F77 Mach2 'SPORT' button")
	@Description("The F77 Mach2 'SPORT' button is clickable and successfully navigates to the corresponding configure page.")
	public void SportButton() throws InterruptedException
	{
		scrollToElement(ireland_HomePage.Sport_Button);
		ireland_HomePage.sportButton();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);	
	}

	@Test(description="The 'Configure Your F77' button is clickable and successfully navigates to the corresponding configure page.",priority=6)
	@Feature("'Configure Your F77' Button")
	@Description("The 'Configure Your F77' button is clickable and successfully navigates to the corresponding configure page.")
	public void ConfigureYourF77Button() throws InterruptedException
	{
		scrollToElement(ireland_HomePage.Configure_Your_F77_Button);
		ireland_HomePage.configureYourF77Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);	
	}


	@Test(description="The power text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=7)
	@Feature("Power text button")
	@Description("The power text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void PowerTextButton() throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.Configure_Your_F77_Button);
		ireland_HomePage.powerTextButton();
		Thread.sleep(3000);
	}

	@Test(description="The torque text button is clickable, and after clicking it, the relevant video and content are displayed.",priority=8)
	@Feature("Torque text button")
	@Description("The torque text button is clickable, and after clicking it, the relevant video and content are displayed.")
	public void TorqueTextButton() throws InterruptedException 
	{
		ireland_HomePage.torqueTextButton();
		Thread.sleep(3000);
	}

	@Test(description="The range text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=9)
	@Feature("Range text button")
	@Description("The range text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void RangeTextButton() throws InterruptedException 
	{

		ireland_HomePage.rangeTextButton();
		Thread.sleep(3000);
	}

	@Test(description="The top speed text button is clickable, and after clicking it, the relevant video and content are displayed.",priority=10)
	@Feature("Top speed text button")
	@Description("The top speed text button is clickable, and after clicking it, the relevant video and content are displayed.")
	public void topSpeedTextButton() throws InterruptedException 
	{
		ireland_HomePage.topSpeedTextButton();
		Thread.sleep(3000);
	} 

	@Test(description="The 'Download full specifications' text button is clickable, and after clicking it, the spec sheet popup is displayed.",priority=11)
	@Feature("Download full specifications text button")
	@Description("The 'Download full specifications' text button is clickable, and after clicking it, the spec sheet popup is displayed.")
	public void DownloadSpecSheet() throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.Download_Spec_Sheet);
		ireland_HomePage.downloadSpecSheet();
		Thread.sleep(3000);
	}

	@Test(description="The 'F77 Superstreet Specifications' text button is clickable, and after clicking it, the 'F77 Superstreet' spec sheet is downloaded.",priority=12)
	@Feature("F77 Superstreet Specifications text button")
	@Description("The 'F77 Superstreet Specifications' text button is clickable, and after clicking it, the 'F77 Superstreet' spec sheet is downloaded.")
	public void F77SuperstreetPopupArrow() throws InterruptedException 
	{
		parentToSwitch(ireland_HomePage.F77_Superstreet_Popup_Arrow);
		Thread.sleep(3000);
	}

	@Test(description="The 'F77 Mach2 Specifications' text button is clickable, and after clicking it, the 'F77 Mach2' spec sheet is downloaded.",priority=13)
	@Feature("F77 Mach2 Specifications text button")
	@Description("The 'F77 Mach2 Specifications' text button is clickable, and after clicking it, the 'F77 Mach2' spec sheet is downloaded.")
	public void F77Mach2PopupArrow() throws InterruptedException 
	{
		parentToSwitch(ireland_HomePage.F77_Mach2_Popup_Arrow);
		Thread.sleep(3000);
	}

	@Test(description="The 'Download full specifications' popup close button is clickable, and after clicking it, the popup is closed",priority=14)
	@Feature("'Download full specification' popup close button")
	@Description("The 'Download full specifications' popup close button is clickable, and after clicking it, the popup is closed")
	public void SpecSheetPopupCloseButton()throws InterruptedException 
	{
		ireland_HomePage.specSheetPopupCloseButton();
		Thread.sleep(3000);
	}
	
//	@Test(description="The 'Book a Test Ride' button is clickable, and navigates to the relevant test ride page.",priority=15)
//	@Feature("Book a test ride button")
//	@Description("The 'Book a Test Ride' button is clickable, and navigates to the relevant test ride page.")
//	public void BookTestRideButton()throws InterruptedException 
//	{
//		scrollToElement(netherlands_HomePage.Download_Spec_Sheet);
//		netherlands_HomePage.bookTestRideButton();
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//	}

	@Test(description="The 'Media reviews content' button5 is clickable, and after clicking it, the relevant image and content are displayed.",priority=15)
	@Feature("'Media reviews content' button5")
	@Description("The 'Media reviews content' button5 is clickable, and after clicking it, the relevant image and content are displayed.")
	public void MediaReviewsContentButton5()throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.Book_Test_Ride_Button);
		ireland_HomePage.mediaReviewsContentButton5();
		Thread.sleep(3000);
	}

	@Test(description="The 'Media reviews content' button4 is clickable, and after clicking it, the relevant image and content are displayed.",priority=16)
	@Feature("'Media reviews content' button4")
	@Description("The 'Media reviews content' button4 is clickable, and after clicking it, the relevant image and content are displayed.")
	public void MediaReviewsContentButton4()throws InterruptedException 
	{
		ireland_HomePage.mediaReviewsContentButton4();
		Thread.sleep(3000);
	}

	@Test(description="The 'Media reviews content' button3 is clickable, and after clicking it, the relevant image and content are displayed.",priority=17)
	@Feature("'Media reviews content' button3")
	@Description("The 'Media reviews content' button3 is clickable, and after clicking it, the relevant image and content are displayed.")
	public void MediaReviewsContentButton3()throws InterruptedException 
	{
		ireland_HomePage.mediaReviewsContentButton3();
		Thread.sleep(3000);
	}

	@Test(description="The 'Media reviews content' button2 is clickable, and after clicking it, the relevant image and content are displayed.",priority=18)
	@Feature("'Media reviews content' button2")
	@Description("The 'Media reviews content' button2 is clickable, and after clicking it, the relevant image and content are displayed.")
	public void MediaReviewsContentButton2()throws InterruptedException 
	{
		ireland_HomePage.mediaReviewsContentButton2();
		Thread.sleep(3000);
	}

	@Test(description="The 'Media reviews content' button1 is clickable, and after clicking it, the relevant image and content are displayed.",priority=19)
	@Feature("'Media reviews content' button1")
	@Description("The 'Media reviews content' button1 is clickable, and after clicking it, the relevant image and content are displayed.")
	public void MediaReviewsContentButton1()throws InterruptedException 
	{
		ireland_HomePage.mediaReviewsContentButton1();
		Thread.sleep(3000);
	}

	@Test(description="The 'View F77 Videos' text button is clickable, and after clicking it, the page scrolls up to the F77 YouTube videos.",priority=20)
	@Feature("'View F77 Videos' text button")
	@Description("The 'View F77 Videos' text button is clickable, and after clicking it, the page scrolls up to the F77 YouTube videos.")
	public void ViewF77VideosTextButton() throws InterruptedException
	{
		scrollToElement(ireland_HomePage.View_F77_Videos_Text_Button);
		ireland_HomePage.viewF77VideosTextButton();
		Thread.sleep(3000);
	}
	
	@Test(description=".",priority=21)
	@Feature("")
	@Description(".")
	public void Expanding_Globally_Turkey() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,5000)");
		scrollToElement(ireland_HomePage.Expanding_Globally_Turkey);
		Thread.sleep(4000);
		waitForElementToBeVisible(ireland_HomePage.Expanding_Globally_Turkey);
		Thread.sleep(3000);
		waitForElementToBeClickable(ireland_HomePage.Expanding_Globally_Turkey);
		ireland_HomePage.expanding_Globally_Turkey();
		Thread.sleep(3000);
	}

	@Test(description=".",priority=22)
	@Feature("")
	@Description(".")
	public void expanding_Globally_India() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_HomePage.Expanding_Globally_India);
		waitForElementToBeClickable(ireland_HomePage.Expanding_Globally_India);
		ireland_HomePage.expanding_Globally_India();
		Thread.sleep(3000);
		waitForElementToBeClickable(ireland_HomePage.Expanding_Globally_Farword_Arrow_Button);
		ireland_HomePage.expanding_Globally_Farword_Arrow_Button();
		Thread.sleep(3000);
		waitForElementToBeClickable(ireland_HomePage.Expanding_Globally_Backword_Arrow_Button);
		ireland_HomePage.expanding_Globally_Backword_Arrow_Button();
		Thread.sleep(3000);
	}

	@Test(description=".",priority=23)
	@Feature("")
	@Description(".")
	public void Expanding_Globally_Europe() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_HomePage.Expanding_Globally_Europe);
		waitForElementToBeClickable(ireland_HomePage.Expanding_Globally_Europe);
		ireland_HomePage.expanding_Globally_Europe();
		Thread.sleep(3000);
		waitForElementToBeClickable(ireland_HomePage.Expanding_Globally_Farword_Arrow_Button);
		ireland_HomePage.expanding_Globally_Farword_Arrow_Button();
		Thread.sleep(3000);
		waitForElementToBeClickable(ireland_HomePage.Expanding_Globally_Farword_Arrow_Button);
		ireland_HomePage.expanding_Globally_Backword_Arrow_Button();
		Thread.sleep(3000);
	}

	@Test(description=".",priority=24)
	@Feature("")
	@Description(".")
	public void Expanding_Globally_Nepal() throws InterruptedException
	{
		waitForElementToBeVisible(ireland_HomePage.Expanding_Globally_Nepal);
		waitForElementToBeClickable(ireland_HomePage.Expanding_Globally_Nepal);
		ireland_HomePage.expanding_Globally_Nepal();
		Thread.sleep(3000);
	}

	@Test(description="When we hover the mouse over the Delta Watch icon, the text 'Delta Watch' Text is displayed.",priority=25)
	@Feature("Delta watch icon")
	@Description("When we hover the mouse over the Delta Watch icon, the text 'Delta Watch' Text is displayed.")
	public void DeltaWatch()throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.Learn_More_Button);

		waitForElementToBeVisible(ireland_HomePage.Learn_More_Button);
		waitForElementToBeClickable(ireland_HomePage.Learn_More_Button);
		Thread.sleep(3000);
		ireland_HomePage.deltaWatch();
		Thread.sleep(4000);
	}

	@Test(description="When we hover the mouse over the New console themes icon, the text 'New Console Themes' Text  is displayed.",priority=26)
	@Feature("New console themes icon")
	@Description("When we hover the mouse over the New console themes icon, the text 'New Console Themes' Text is displayed.")
	public void NewConsoleThemes()throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.New_Console_Themes);
		Thread.sleep(3000);
		ireland_HomePage.newConsoleThemes();
		Thread.sleep(4000);
	}

	@Test(description="When we hover the mouse over the Anti collision warning system icon, the text 'Anti-Collision Warning System' Text is displayed.",priority=27)
	@Feature("Anti collision warning system icon")
	@Description("When we hover the mouse over the Anti collision warning system icon, the text 'Anti-Collision Warning System' Text is displayed.")
	public void AntiCollisionWarningSystem()throws InterruptedException 
	{
		ireland_HomePage.antiCollisionWarningSystem();
		Thread.sleep(3000);
	}

	@Test(description="When we hover the mouse over the Remote lockdown icon, the text 'Remote Lockdown' Text is displayed.",priority=28)
	@Feature("Remote lockdown icon")
	@Description("When we hover the mouse over the Remote lockdown icon, the text 'Remote Lockdown' Text is displayed.")
	public void RemoteLockdown()throws InterruptedException 
	{
		ireland_HomePage.remoteLockdown();
		Thread.sleep(3000);
	}

	@Test(description="When we hover the mouse over the Crash alert icon, the text 'Crash Alert' Text is displayed.",priority=29)
	@Feature("Crash alert icon")
	@Description("When we hover the mouse over the Crash alert icon, the text 'Crash Alert' Text is displayed.")
	public void CrashAlert()throws InterruptedException 
	{
		ireland_HomePage.crashAlert();
		Thread.sleep(3000);
	}

	@Test(description="When we hover the mouse over the Lowtyre pressure alerts icon, the text 'Low Tyre Pressure Alerts' Text is displayed.",priority=30)
	@Feature("Lowtyre pressure alerts icon")
	@Description("When we hover the mouse over the Lowtyre pressure alerts icon, the text 'Low Tyre Pressure Alerts' Text is displayed.")
	public void LowTyrePressureAlerts()throws InterruptedException 
	{
		ireland_HomePage.lowTyrePressureAlerts();
		Thread.sleep(3000);
	}

	@Test(description="The 'Learn more' Button is clickable and successfully navigates to the corresponding smarttech page.",priority=31)
	@Feature("'Learn more' Button")
	@Description("The 'Learn more' Button is clickable and successfully navigates to the corresponding smarttech page.")
	public void LearnMoreButton()throws InterruptedException 
	{
		//scrollToElement(homePage.Learn_More_Button);
		ireland_HomePage.learnMoreButton();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="The 'Sound of the Future' play button is clickable, and after clicking it, the sound becomes audible along with the relevant video.",priority=32)
	@Feature("Sound of the future play button")
	@Description("The 'Sound of the Future' play button is clickable, and after clicking it, the sound becomes audible along with the relevant video.")
	public void soundOfTheFuture()throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.Sound_Of_The_Future);
		Thread.sleep(3000);
		ireland_HomePage.soundOfTheFuture();
		Thread.sleep(3000);
		ireland_HomePage.soundOfTheFutureMuteButton();
		Thread.sleep(3000);
		ireland_HomePage.soundOfTheFutureReplayButton();
		Thread.sleep(3000);

	}

//	@Test(description="When you click on the 'Sharp and charismatic' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.",priority=33)
//	@Feature("'Sharp and charismatic' video")
//	@Description("When you click on the 'Sharp and charismatic' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.")
//	public void SharpAndCharismatic()throws InterruptedException 
//	{
//		scrollToElement(netherlands_HomePage.Sharp_And_Charismatic);
//		netherlands_HomePage.sharpAndCharismatic();
//		Thread.sleep(3000);
//		//for(int i=2; i<=2; i++) {
//		netherlands_HomePage.sharpAndCharismaticMuteButton();
//		Thread.sleep(3000);
//		//}
//	}

	@Test(description="When you click on the 'Passion and adrenaline' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.",priority=33)
	@Feature("'Passion and adrenaline' video")
	@Description("When you click on the 'Passion and adrenaline' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.")
	public void PassionAndAdrenaline()throws InterruptedException 
	{
		ireland_HomePage.passionAndAdrenaline();
		Thread.sleep(3000);
		//for(int i=2; i<=2; i++) {
		ireland_HomePage.passionAndAdrenalineMuteButton();
		Thread.sleep(3000);
		//	}
	}

	@Test(description="When you click on the 'Covert and enigmatic' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.",priority=34)
	@Feature("'Covert and enigmatic' video")
	@Description("When you click on the 'Covert and enigmatic' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.")
	public void CovertAndEnigmatic()throws InterruptedException 
	{
		ireland_HomePage.covertAndEnigmatic();
		Thread.sleep(4000);
		//for(int i=2; i<=2; i++) {
		ireland_HomePage.covertAndEnigmaticMuteButton();
		Thread.sleep(4000);
		//}
	}


	@Test(description="The 'Advanced 5 Levels of Safety' 1st video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=35)
	@Feature("Advanced 5levels of safety 1st video play button")
	@Description("The 'Advanced 5 Levels of Safety' 1st video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void  Advanced5LevelsOfSafety1stVideo()throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.Advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button);
		ireland_HomePage.advanced5LevelsOfSafety1stVideo();
		Thread.sleep(3000);
		ireland_HomePage.advanced5LevelsOfSafetyVideosForwordArrowButton();
		Thread.sleep(3000);

	}

	@Test(description="The 'Advanced 5 Levels of Safety' 2nd video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=36)
	@Feature("Advanced 5levels of safety 2nd video play button")
	@Description("The 'Advanced 5 Levels of Safety' 2nd video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety2ndVideo()throws InterruptedException 
	{
		ireland_HomePage.advanced5LevelsOfSafety2ndVideo();
		Thread.sleep(3000);
		ireland_HomePage.advanced5LevelsOfSafetyVideosForwordArrowButton();
		Thread.sleep(3000);
	}

	@Test(description="The 'Advanced 5 Levels of Safety' 3rd video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=37)
	@Feature("Advanced 5levels of safety 3rd video play button")
	@Description("The 'Advanced 5 Levels of Safety' 3rd video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety3rdVideo()throws InterruptedException 
	{
		ireland_HomePage.advanced5LevelsOfSafety3rdVideo();
		Thread.sleep(3000);
		ireland_HomePage.advanced5LevelsOfSafetyVideosForwordArrowButton();
		Thread.sleep(3000);

	}

	@Test(description="The 'Advanced 5 Levels of Safety' 4th video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=38)
	@Feature("Advanced 5levels of safety 4th video play button")
	@Description("The 'Advanced 5 Levels of Safety' 4th video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety4rdVideo()throws InterruptedException 
	{
		ireland_HomePage.advanced5LevelsOfSafety4rdVideo();
		Thread.sleep(3000);
		ireland_HomePage.advanced5LevelsOfSafetyVideosBackwordArrowButton();
		Thread.sleep(3000);
		
	}

	@Test(description="The Traction Control text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=39)
	@Feature("'Traction Control text' button")
	@Description("The Traction Control text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void TakeChargeVideoPlayButton()throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.Take_Charge_Backword_Arrow_Button);
		ireland_HomePage.takeChargeVideoPlayButton();
		Thread.sleep(3000);
		ireland_HomePage.takeChargeForwordArrowButton();
		Thread.sleep(3000);
		ireland_HomePage.takeChargeBackwordArrowButton();
		Thread.sleep(3000);
	}

	@Test(description="The Traction Control text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=40)
	@Feature("'Traction Control text' button")
	@Description("The Traction Control text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void TractionControl()throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.Traction_Control);
		ireland_HomePage.tractionControl();
		Thread.sleep(3000);

	}

	@Test(description="The 'Dynamic Regen' text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=41)
	@Feature("'Dynamic Regen'text button")
	@Description("The 'Dynamic Regen' text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void DynamicRegen()throws InterruptedException 
	{
		ireland_HomePage.dynamicRegen();
		Thread.sleep(3000);
	}

	@Test(description="The 'Delta Watch' Feature text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=42)
	@Feature("'Delta Watch Feature' text button ")
	@Description("The 'Delta Watch' Feature text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void DeltaWatchFeature()throws InterruptedException 
	{
		ireland_HomePage.deltaWatchFeature();
		Thread.sleep(3000);

	}

	@Test(description="The 'Hill Hold' text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=43)
	@Feature("'Hill Hold' text button")
	@Description("The 'Hill Hold' text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void HillHold()throws InterruptedException 
	{
		ireland_HomePage.hillHold();
		Thread.sleep(3000);

	}

	@Test(description="The 'Park Assist' text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=44)
	@Feature("'Park Assist' text button")
	@Description("The 'Park Assist' text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void ParkAssist()throws InterruptedException 
	{
		ireland_HomePage.parkAssist();
		Thread.sleep(3000);

	}

	@Test(description="The 'LearnMore' Text Button is clickable and successfully navigates to the corresponding smarttech page.",priority=45)
	@Feature("'LearnMore' Text Button")
	@Description("The 'LearnMore' Text Button is clickable and successfully navigates to the corresponding smarttech page.")
	public void LearnMore()throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.Traction_Control);
		ireland_HomePage.learnMore();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority=46)
	@Feature("")
	@Description()
	public void F77VideosForworAndBackwordButtons()throws InterruptedException 
	{
		scrollToElement(ireland_HomePage.F77_Videos_Forword_Button);
		ireland_HomePage.f77VideosForwordButton();
		Thread.sleep(3000);
		ireland_HomePage.f77VideosBackwordButton();
		Thread.sleep(3000);
	}
}	



