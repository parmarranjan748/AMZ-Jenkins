package smokeSuite.AB66_E2E;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class addToCart {
	
	private WebDriver driver;
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));//wait
	
	@FindBy(xpath="//h2[@id='sc-active-items-header']") private WebElement addToCartText;
	@FindBy(xpath="//form[@id='activeCartViewForm']/descendant::ul/div[@role='listitem']/descendant::span[@data-feature-id='delete-active']") private List<WebElement> delteAddToCart;
	//constructor
	public addToCart(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public void deletItmeFromCart() throws InterruptedException
	{
		//wait.until(ExpectedConditions.elementIfVisible(delteAddToCart));
		for(int i=0; i<delteAddToCart.size();i++) {
			delteAddToCart.get(i).click();
		}
	}
	
	public String addToCartText()
	{
		String textCart = addToCartText.getText();
		return textCart;
	}

}
