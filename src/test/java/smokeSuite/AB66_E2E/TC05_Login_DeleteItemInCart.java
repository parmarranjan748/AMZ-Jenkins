package smokeSuite.AB66_E2E;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ListenerLogic;

import utility.RetryLogic;

@Listeners(ListenerLogic.class)
public class TC05_Login_DeleteItemInCart extends BaseTest

{
	@Test(retryAnalyzer=RetryLogic.class)
	public void deleteAddToCard() throws InterruptedException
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
        Reporter.log("Test Case is Pass");

		homepage.addToCartLink();
		Reporter.log("Clicked on the cart Link");
		
		addToCart cartdelete = new addToCart(driver);
		cartdelete.deletItmeFromCart();
		Assert.assertEquals(cartdelete.addToCartText(), "Shopping Cart","Sorry not matching");
		Reporter.log("Test Case pass,Item deleted from Cart");
		
	}

}
