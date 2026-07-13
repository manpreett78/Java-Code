package TestNGPrograms;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class testAmazonsearchCross extends BaseTestCross {
	
	@Test
	public void AmazonSearchCross() throws InterruptedException
	{
		WebElement e1 = driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("toys" + Keys.ENTER);
		Thread.sleep(5000);
	}

}
