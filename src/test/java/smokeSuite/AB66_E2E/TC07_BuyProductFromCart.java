package smokeSuite.AB66_E2E;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ListenerLogic;
import utility.RetryLogic;
@Listeners(ListenerLogic.class)
public class TC07_BuyProductFromCart extends BaseTest{
	@Test(retryAnalyzer=RetryLogic.class)
	public void buyProduct() throws InterruptedException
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
        
        homepage.addToCartLink();
		Reporter.log("Clicked on the cart Link");
		
		BuyProduct buy = new BuyProduct();
		buy.buyToProceed();
		buy.paymentOption();
		buy.EMIOptionSelect();
	}

}
