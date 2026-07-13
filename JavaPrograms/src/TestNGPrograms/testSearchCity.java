package TestNGPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class testSearchCity extends BaseTestBMS {
	
	@Test
	public void searchCity() throws InterruptedException
	{
	WebElement e1 = driver.findElement(By.id("dummy"));
	e1.sendKeys("Jabalpur" + Keys.ENTER);
	Thread.sleep(5000);
	
	/*WebElement e2 = driver.findElement(By.xpath("//input[@type='text']"));
	e2.sendKeys("Cocktail 2" +Keys.ENTER);
	Thread.sleep(3000);*/

}
}
