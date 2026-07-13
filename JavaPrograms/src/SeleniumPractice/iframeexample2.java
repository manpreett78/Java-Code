package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframeexample2 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/");
		driver.manage().window().maximize();
		Thread.sleep(10000);
		
		WebElement e1 = driver.findElement(By.id("chat-bot-launcher-button"));
		e1.click();
		Thread.sleep(3000);
		
		WebElement e2 = driver.findElement(By.id("chat-bot-iframe"));
		driver.switchTo().frame(e2);
		Thread.sleep(3000);
		
		WebElement e3 = driver.findElement(By.id("textInput"));
		e3.sendKeys("Ramu" +Keys.ENTER);
		Thread.sleep(3000);
		
		driver.switchTo().defaultContent();
		
		WebElement e4 = driver.findElement(By.xpath("(//ul[@id='menu-1-10edec5']/li)[2]"));
		e4.click();
		
		
	}

}
