package smokeSuite.AB66_E2E;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ListenerLogic;
import utility.RetryLogic;
@Listeners(ListenerLogic.class)
public class TC3_LoginSearchingClicking1st extends BaseTest{
	@Test(retryAnalyzer=RetryLogic.class)
	public void loginClicking1st() throws InterruptedException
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
        Assert.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in","Sorry title could not be same");
      
        homepage.searchingProduct();
        Reporter.log("Searching the product");

        SearchResultPage searchresultpage=new SearchResultPage(driver);
        searchresultpage.clickingOn1stproduct(driver);
        Reporter.log("Cliking on the 1st product");
        
        Assert.assertEquals(driver.getWindowHandles().size()>1, true);
        Reporter.log("Test Case is Pass");

	}
}
