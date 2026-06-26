package smokeSuite.AB66_E2E;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ListenerLogic;
import utility.RetryLogic;
@Listeners(ListenerLogic.class)
public class TC2_LoginToAmazonAndLogout extends BaseTest{
	@Test(retryAnalyzer=RetryLogic.class)
	public void loginAndLogout() throws InterruptedException
	{
		Reporter.log("Browser is Launched Successfully");
		HomePage homepage=new HomePage(driver);
		homepage.hoverOverOnAccountList(driver);
        homepage.clickingOnSignin(); 
		
        LoginPage loginpage=new LoginPage(driver);
        loginpage.enterUsername();
        loginpage.clickOnContinue();
        loginpage.enterPassword();
        loginpage.clickingOnSignin();
        Reporter.log("Login is done Successfully");

        homepage.signout(driver);
        Reporter.log("Signout is Successful");
        Assert.assertEquals(loginpage.verifyTheTextInLoginPage(), "Sign in or create account");
        Reporter.log("Test Case is Pass");

    //    Assert.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in","Sorry title could not be same");

	}
}
