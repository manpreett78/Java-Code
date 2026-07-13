package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HopScotch {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.hopscotch.in/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement account = driver.findElement(By.linkText("Account"));
		account.click();
		Thread.sleep(3000);
		
		WebElement sign = driver.findElement(By.xpath("//button[text()='Sign in']"));
		sign.click();
		Thread.sleep(3000);
	
		WebElement join = driver.findElement(By.xpath("//a[@class ='css-1tg3gbc']"));
		join.click();
		
		WebElement name = driver.findElement(By.xpath("//input[@type='text']"));
		name.sendKeys("Manpreet Singh Talwar");
		
		WebElement email = driver.findElement(By.xpath("//input[@type='email']"));
		email.sendKeys("manpreett@abc.com");
		
		WebElement number = driver.findElement(By.xpath("//input[@type='number']"));
		number.sendKeys("9822888904");
		
		WebElement submit = driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();
		
	}

}
