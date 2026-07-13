package TestNGPrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class testAmazonSearchAndClickCross extends BaseTestCross {
	
	@Test
	public void searchAndClickCross() throws InterruptedException
	{
		WebElement e1 = driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("toys " + Keys.ENTER);
		Thread.sleep(5000);

		List<WebElement> list = driver.findElements(By.xpath("//a[@class='a-link-normal s-line-clamp-4 s-link-style a-text-normal']"));
		list.get(0).click();
}
}

