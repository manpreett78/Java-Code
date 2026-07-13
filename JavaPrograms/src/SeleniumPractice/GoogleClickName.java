package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class GoogleClickName {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://www.google.com");
		Thread.sleep(3000);
		WebElement searchbox = driver.findElement(By.name("q"));
		searchbox.sendKeys("India country");
	}

}
