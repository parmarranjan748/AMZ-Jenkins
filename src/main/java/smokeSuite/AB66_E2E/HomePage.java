package smokeSuite.AB66_E2E;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage 
{
	private WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@FindBy(xpath="//span[@class='nav-line-2 ']")private	WebElement accountAndList;
	@FindBy(xpath="//a[@data-nav-ref='nav_signin']")private WebElement signin;
	@FindBy(xpath="//span[text()='Sign Out']")private WebElement signout;
	@FindBy(id="twotabsearchtextbox")private WebElement search;
	@FindBy(xpath="//a[@id='nav-cart']")private WebElement addToCartButton;
	
	public void searchingProduct() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(search));
		search.sendKeys("shoe"+Keys.ENTER);
	}
	public void signout(WebDriver driver) throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(accountAndList));
		Actions a1=new Actions(driver);
		a1.moveToElement(accountAndList).perform();	
		wait.until(ExpectedConditions.elementToBeClickable(signout));
		signout.click();
	}
	public void hoverOverOnAccountList(WebDriver driver)
	{
		wait.until(ExpectedConditions.visibilityOf(accountAndList));
		Actions a1=new Actions(driver);
		a1.moveToElement(accountAndList).perform();	
	}
	
	public void clickingOnSignin() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(signin));
		signin.click();
	}
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public void addToCartLink() 
	{
		wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
		addToCartButton.click();
	}
	
	public String searchingProductWithoutSignIN(String productname) throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(search));
		search.sendKeys(productname +Keys.ENTER);
		return productname;
	}
	
}
