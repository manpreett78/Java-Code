//Write a script automate webelement using findElements.
package SeleniumAssignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment233 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("Google"));
		
		WebElement e1 = wait.until(ExpectedConditions.elementToBeClickable((By.cssSelector("#APjFqb"))));
		e1.sendKeys("India Country");
		
		
		List<WebElement> ll = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@role='presentation']/div/div/ul/li")));
		int count = ll.size();
		System.out.println(count);
		for(int i=0; i<=count; i++)
		{
			WebElement e2 = ll.get(i);
			String text = e2.getText();
			if (text.equalsIgnoreCase("india country map"))
			{
				e2.click();
				break;
			}
			
		}
	}

}
