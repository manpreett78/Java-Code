package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleLinkCount2 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		List<WebElement> ll = driver.findElements(By.tagName("a"));
		Thread.sleep(2000);
		int count = 0;
		for(int i=0; i<ll.size();i++)
		{
			WebElement e1 = ll.get(i);
			System.out.println(e1.getText());
			
			count =+ i;
			System.out.println(count);
			
		}
	}

}
