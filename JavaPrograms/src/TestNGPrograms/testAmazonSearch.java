package TestNGPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(ListenerLogic.class)
public class testAmazonSearch extends BaseTest {
	
	@Test(retryAnalyzer = RetryLogic.class)
	public void AmazonSearch() throws InterruptedException
	{
		WebElement e1 = driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("toys" + Keys.ENTER);
		Thread.sleep(3000);
	}

}
