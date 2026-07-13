package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AmazonAutoSuggestion1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://www.amazon.in");
		Thread.sleep(3000);
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("Shoes");
		Thread.sleep(5000);
		
		List<WebElement> list = driver.findElements(By.xpath("//div[@role='rowgroup']/div/div"));
		int count = list.size();
		System.out.println(count);
		Thread.sleep(4000);
		
		for(int i=0; i<count; i++)
		{
			String text = list.get(i).getText();
			System.out.println(i + " --> [" + text + "]");
			
			if (text.equalsIgnoreCase("shoes for woman"))
			{
				list.get(i).click();
				break;
			}
		}
	}

}
