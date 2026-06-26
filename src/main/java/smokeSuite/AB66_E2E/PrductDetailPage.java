package smokeSuite.AB66_E2E;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PrductDetailPage {
	private WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

	
	@FindBy(id="wishListMainButton")
	private	WebElement wishlist;
	
	
	@FindBy(xpath="//input[@aria-label='Continue shopping']")
	private	WebElement continueShopping;
	
	
	@FindBy(id="add-to-cart-button")
	private	WebElement ClickOnAddToCart;
	
	public void ClickOnAddToCart() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnAddToCart));
		ClickOnAddToCart.click();
	}
	public void ClickOnWihlist() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(wishlist));
		wishlist.click();
	}
	public void ClickOnContinueShopiing() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(continueShopping));
		continueShopping.click();
	}
		public PrductDetailPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

}
