package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class QuikrRegister {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.olx.in");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		WebElement e1 = driver.findElement(By.xpath("//div[@class='g3FFb _28xB_']/div[2]/child::*"));
		e1.click();
		Thread.sleep(3000);
		List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
		System.out.println("Iframes found: " + iframes.size());
		Thread.sleep(3000);
		driver.switchTo().frame(1).getPageSource();
		
	}

}
