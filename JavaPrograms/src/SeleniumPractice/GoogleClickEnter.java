package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class GoogleClickEnter {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://www.google.com");
		Thread.sleep(3000);
		WebElement searchbox = driver.findElement(By.xpath("//textarea[@role='combobox']"));
		searchbox.sendKeys("India country" + Keys.ENTER);
	}

}
