package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathAxesLastFromFirst {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement e1 = driver.findElement(By.id("APjFqb"));
		e1.sendKeys("India Country");
		Thread.sleep(5000);
		
		WebElement e2 = driver.findElement(By.xpath("((//ul[@role='listbox']/li)[1]/following-sibling::li)[9]"));
		e2.click();
	}

}
