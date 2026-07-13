package TestNGPrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTestCross {
	WebDriver driver;
	@Parameters("browser")
	@BeforeMethod
	public void launchBrowser(String nameOfBrowser) throws InterruptedException
	{
		if(nameOfBrowser.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		
		
		if(nameOfBrowser.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}
		
		if (nameOfBrowser.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}

	@AfterMethod
	public void quitBrowser() throws InterruptedException
	{
		driver.quit();
		Thread.sleep(3000);
	}
}
