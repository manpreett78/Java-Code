package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RSWebsite {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://rahulshettyacademy.com/");
		Thread.sleep(3000);
		
		List<WebElement> list = driver.findElements(By.tagName("a"));
		int count =list.size();
		System.out.println(count);
		
		for(int i=0; i<count; i++)
		{
			WebElement e1 = list.get(i);
			String text = e1.getText();
			String url = e1.getDomAttribute("href");
			System.out.println(i +"---->[" + text +"]");
			System.out.println(url);
		}
	}

}
