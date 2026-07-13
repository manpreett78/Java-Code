//Write a script Login to facebook with Xpath
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment239 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement name = driver.findElement(By.xpath("//input[@name='email']"));
		name.sendKeys("manpreett@gmail.com");
		Thread.sleep(3000);
		
		WebElement pas = driver.findElement(By.xpath("//input[@name='pass']"));
		pas.sendKeys("Admin123");
		Thread.sleep(3000);
		
		WebElement log = driver.findElement(By.xpath("//span[text()='Log in']"));
		log.click();
		
		
	}

}
