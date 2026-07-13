package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleAutoSuggestionDuplicate {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement search = driver.findElement(By.className("gLFyf"));
		search.sendKeys("India Country");
		Thread.sleep(3000);
		
		List<WebElement> list = driver.findElements(By.xpath("//div[@class='OBMEnb']/ul/li"));
		int count = list.size();
		System.out.println(count);
		list.get(count-3).click();
		
	}

}
