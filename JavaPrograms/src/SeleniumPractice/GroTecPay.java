package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GroTecPay {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/payments/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement CNo = driver.findElement(By.id("cardNumber"));
		CNo.sendKeys("3021 7574 3681 9521");
		
		WebElement exdate = driver.findElement(By.id("expiryDate"));
		exdate.sendKeys("12/2012");
		
		WebElement CVNo = driver.findElement(By.id("cvv"));
		CVNo.sendKeys("007");
		
		WebElement amt = driver.findElement(By.id("amount"));
		amt.sendKeys("2500");
		
		WebElement Curr = driver.findElement(By.id("currency"));
		Curr.sendKeys("INR");
		
		WebElement CId = driver.findElement(By.id("saveCard"));
		CId.click();
		Thread.sleep(3000);
		WebElement Sub = driver.findElement(By.xpath("//input[@value='Make Payment']"));
		Sub.click();
		
	}

}
