//WAP to print each URL of all the Links in the given page of a website (google)
package SeleniumAssignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment236 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("Google"));
		
		List<WebElement> ll = driver.findElements(By.tagName("a"));
		int count = ll.size();
		
		for (int i =0; i<count; i++)
		{
			WebElement e1 = ll.get(i);
			String text = e1.getText();
			String url = e1.getDomAttribute("href");
			System.out.println(text);
			System.out.println(url);
		}
		
	}

}
