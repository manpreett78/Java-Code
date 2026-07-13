package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleLink1Count {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		List<WebElement> ll = driver.findElements(By.tagName("a"));
		Thread.sleep(2000);
		
		WebElement e1 = ll.get(0);
		System.out.println(e1.getText());
		e1.click();
	}

}
