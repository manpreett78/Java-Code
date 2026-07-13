package TestNGPrograms;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest extends ListenerLogic {
	
	@BeforeMethod
	public void launchBrowser() throws InterruptedException
	{
		System.out.println("Running Before Method");
		Reporter.log("Before Method Running");
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	@AfterMethod
	public void quitBrowser() throws InterruptedException
	{
		System.out.println("Running After Method");
		Reporter.log("After Method Running");
		driver.quit();
		Thread.sleep(2000);
	}
	
	

}
