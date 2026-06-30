package smokeSuite.AB66_E2E;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ListenerLogic;
@Listeners(ListenerLogic.class)
public class TC06_SearchingMultipleProductWithoutLogin extends BaseTest
{
	@Test(dataProvider="testDataForSearch")
	public void searchingMultiProduct(String productname) throws InterruptedException
	{
		Reporter.log("Browser is Launched Successfully");
		HomePage homepage=new HomePage(driver);
		homepage.searchingProductWithoutSignIN(productname);
		
		 SearchResultPage searchresultpage=new SearchResultPage(driver);
		 searchresultpage.clickingOn1stproduct(driver);
		 Reporter.log("Cliking on the 1st product");
		
	}

}
