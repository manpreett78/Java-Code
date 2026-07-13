package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class GoogleAutoSuggestion1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://www.google.com");
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.id("APjFqb"));
		e1.sendKeys("India Country");
		Thread.sleep(6000);
		
		List<WebElement> l1 = driver.findElements(By.xpath("//ul[@role='listbox']/li"));
		int count = l1.size();
		System.out.println(count);
		
		for (int i =1; i<=count; i++)
		{
			String s = l1.get(i).getText();
			System.out.println(s);
			
			if(s.equalsIgnoreCase("India Country Map"))
			{
				l1.get(i).click();
				break;
			}
		}
	}

}
