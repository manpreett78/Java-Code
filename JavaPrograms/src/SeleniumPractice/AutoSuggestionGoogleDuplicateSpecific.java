package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestionGoogleDuplicateSpecific {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.id("APjFqb"));
		e1.sendKeys("India Country");
		Thread.sleep(3000);
		
		List<WebElement> list = driver.findElements(By.xpath("//div[@class='OBMEnb']/ul/li"));
		int count = list.size();
		
		for (int i=0; i<count; i++)
		{
			String text = list.get(i).getText();
			System.out.println(text);
			
			if (text.equalsIgnoreCase("india country map"))
			{
				list.get(i).click();
				break;
			}
		}
	}

}
