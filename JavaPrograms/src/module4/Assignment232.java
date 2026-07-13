//Write a script to automate give url https://grotechminds.com/payments/
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment232 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/payments/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement card = driver.findElement(By.cssSelector("#cardNumber"));
		card.sendKeys("3801876578699000");
		Thread.sleep(3000);
		
		WebElement expiry = driver.findElement(By.cssSelector("#expiryDate"));
		expiry.sendKeys("12/2030");
		Thread.sleep(3000);
		
		WebElement cvv = driver.findElement(By.cssSelector("#cvv"));
		cvv.sendKeys("300");
		Thread.sleep(3000);
		
		WebElement type = driver.findElement(By.xpath("//select[@id='cardType']"));
		Select s1 = new Select(type);
		s1.selectByVisibleText("Mastercard");
		Thread.sleep(3000);
		
		WebElement amt = driver.findElement(By.cssSelector("#amount"));
		amt.sendKeys("30000");
		Thread.sleep(3000);
		
		WebElement curr = driver.findElement(By.cssSelector("#currency"));
		curr.sendKeys("INR");
		Thread.sleep(3000);
		
		WebElement savecard = driver.findElement(By.cssSelector("#saveCard"));
		savecard.click();
		Thread.sleep(3000);
		WebElement sub = driver.findElement(By.xpath("//input[@type='submit']"));
		sub.click();
	}

}
