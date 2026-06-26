package utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerLogic implements ITestListener
{
	public static WebDriver driver;

	public void onTestSuccess(ITestResult result) 
	{
		ITestListener.super.onTestSuccess(result);
		TakesScreenshot ts=	(TakesScreenshot) driver;
		File source=	ts.getScreenshotAs(OutputType.FILE);
		File destination=	new File("E:\\MKTProject\\AB66_E2E\\test-output\\Screenshot\\Pass\\TestCase"+result.getName()+".png");
		try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void onTestFailure(ITestResult result) {
		ITestListener.super.onTestFailure(result);
		ITestListener.super.onTestSuccess(result);
		TakesScreenshot ts=	(TakesScreenshot) driver;
		File source=	ts.getScreenshotAs(OutputType.FILE);
		File destination=	new File("E:\\MKTProject\\AB66_E2E\\test-output\\Screenshot\\Fail\\TestCase2"+result.getName()+".png");
		try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}


}
