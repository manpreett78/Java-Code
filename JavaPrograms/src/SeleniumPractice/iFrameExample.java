package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iFrameExample {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/");
		driver.manage().window().maximize();
		Thread.sleep(6000);
		
		WebElement botlaunch = driver.findElement(By.id("chat-bot-launcher-button"));
		botlaunch.click();
		Thread.sleep(3000);
		
		WebElement iframeswitch = driver.findElement(By.id("chat-bot-iframe"));
		
		driver.switchTo().frame(iframeswitch);
		Thread.sleep(3000);
		
		WebElement enter = driver.findElement(By.id("textInput"));
		enter.sendKeys("Ramu" +Keys.ENTER);
	}

}
