package smokeSuite.AB66_E2E;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	private WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	@FindBy(name="email")
	private	WebElement username;
	
	@FindBy(id="continue")
	private WebElement continueButton;
	
	@FindBy(name="password")
	private	WebElement password;
	
	@FindBy(id="signInSubmit")
	private WebElement signin;
	
	
	@FindBy(xpath="//div[@id='claim-collection-container']/h1")
	private WebElement textLoginPage;
	
	public void enterUsername()
	{
		wait.until(ExpectedConditions.visibilityOf(username));
		username.sendKeys("8810214601");
	}
	
	public void clickOnContinue() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(continueButton));
		continueButton.click();
	}
	public void enterPassword() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(password));
																									password.sendKeys("Maa@9014941880");
	}
	
	public void clickingOnSignin() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(signin));
		signin.click();
	}
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	//doing the next line for assertion
	public String verifyTheTextInLoginPage()
	{
		String actualBeviour=	textLoginPage.getText();
		return actualBeviour;
	}
	
}
