package utility;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest extends ListenerLogic{
     @Parameters("browser")
     
     @BeforeMethod
     public void launchOfBrowser(String nameOfBrowser) throws InterruptedException
     {
              if(nameOfBrowser.equals("chrome")) 
              {
           driver=new ChromeDriver();
              }
              if(nameOfBrowser.equals("firefox")) 
              {
                      driver=new FirefoxDriver();
              }
              if(nameOfBrowser.equals("edge")) 
              {
                      driver=new EdgeDriver();
              }         
             driver.get("https://www.amazon.in");
             driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
             driver.manage().window().maximize();

             
     }
     @AfterMethod
     public void quitOfBrowser() throws InterruptedException
     {
             Thread.sleep(2000);
            driver.quit();
     }
}
