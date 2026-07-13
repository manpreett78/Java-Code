package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FlipkartAutosuggestion {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://www.flipkart.com");
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.xpath("//span[@role='button']"));
		e1.click();
		
		WebElement e2 = driver.findElement(By.name("q"));
		e2.sendKeys("shoes");
		Thread.sleep(5000);
		
		List<WebElement> list = driver.findElements(By.xpath("//form/ul/li"));
		int count = list.size();
		System.out.println(count);
		list.get(count-1).click();
		
	}

}



//form/ul/li