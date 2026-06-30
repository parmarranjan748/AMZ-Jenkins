package smokeSuite.AB66_E2E;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BuyProduct {
	
	private WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	
	@FindBy(xpath="//span[@class='celwidget']/descendant::div[@class='sc-without-multicart']") private WebElement proceedToBuy;
	@FindBy(xpath="//span[text()='Order Total:']") private WebElement secureCheckOutText;
	@FindBy(xpath="//div[@id='checkout-paymentOptionPanel']/descendant::span[text()='EMI'][2]/parent::div/parent::div/parent::div/parent::div/descendant::label/input")private WebElement EMIOptionSelect;
	@FindBy(xpath="//div[@id='checkout-paymentOptionPanel']/descendant::span[text()='Select EMI options']/parent::span/parent::span") private WebElement selectemiOption;
	
	public BuyProduct() 
	{
		PageFactory.initElements(driver,this);
	}

	public void buyToProceed()
	{
		proceedToBuy.click();
	}
	
	public String  checkOutSecure()
	{
		String actualBeviour= secureCheckOutText.getText();
		return actualBeviour;
	}
	
	
	public void paymentOption()
	{
		EMIOptionSelect.click();
	}
	
	public void EMIOptionSelect()
	{
		selectemiOption.click();
	}
}
