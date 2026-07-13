//Write a script  to fetch all linktext of webpage.use url:-https://www.google.in
package SeleniumAssignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment234 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("Google"));
		
		List<WebElement> ll = driver.findElements(By.tagName("a"));
		int count = ll.size();
		System.out.println(count);
		
		int ctl = 0;
		for (int i = 0; i<count; i++)
		{
			WebElement e1 = ll.get(i);
			System.out.println(e1.getText());
			
			ctl+= 1;
			System.out.println(ctl);
		}
		
	}

}
