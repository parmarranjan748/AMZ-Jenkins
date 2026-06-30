package utility;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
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
     
     @DataProvider()
 	public Object testDataForSearch() {
 		Object[][] data = new Object[10][1];
 		data[0][0] = "shoe";
 		data[1][0] = "mobile";
 		data[2][0] = "laptop";
 		data[3][0] = "TV";
 		data[4][0] = "bluetooth";
 		data[5][0] = "slipper";
 		data[6][0] = "toys";
 		data[7][0] = "bycile";
 		data[8][0] = "camera";
 		data[9][0] = "jeans";
 		return data;
 		
 	}
}
