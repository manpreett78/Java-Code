package TestNGPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTestBMS {
	WebDriver driver;
	@BeforeMethod
	public void launchBrowser() throws InterruptedException
	{
		System.out.println("Running Before Method");
		//ChromeOptions Options = new ChromeOptions();
		//.addArguments("incognito");
		//Options.addArguments("headless");
				
		driver = new ChromeDriver();
		driver.get("https://in.bookmyshow.com/explore/home");
		driver.manage().window().maximize();
		Thread.sleep(3000);

}
	
	/*@AfterMethod
	public void quitBrowser() throws InterruptedException
	{
		driver.quit();
		Thread.sleep(3000);
	}*/
}
