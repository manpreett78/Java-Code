package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SBIClass {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://retail.sbi.bank.in/retail/login.htm");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement e1 = driver.findElement(By.xpath("//a[@class='login_button'][1]"));
		e1.click();
		WebElement e2 = driver.findElement(By.id("username"));
		e2.sendKeys("Manpreet");
		WebElement e3 = driver.findElement(By.name("password"));
		e3.sendKeys("Manpreet");
		
	}

}
