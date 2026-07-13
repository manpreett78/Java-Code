package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RahulShettyAutoSuggestion1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.id("autocomplete"));
		e1.sendKeys("In");
		Thread.sleep(8000);
		
		List<WebElement> list = driver.findElements(By.xpath("//ul[@id='ui-id-1']/li"));
		int count = list.size();
		System.out.println(count);
		
		for(int i=0; i<count; i++)
		{
			String text = list.get(i).getText();
			System.out.println(i + "--->["+ text +"]");
			
			if(text.equalsIgnoreCase("Singapore"))
			{
				list.get(i).click();
				break;
			}
		}
	}

}
