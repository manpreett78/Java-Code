package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RSPractice {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Op = new ChromeOptions();
		Op.addArguments("start-maximized");
		
		ChromeDriver driver = new ChromeDriver(Op);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		Thread.sleep(3000);
		
		driver.findElement(By.id("inputUsername")).sendKeys("Manpreet Singh");
		Thread.sleep(3000);
		driver.findElement(By.name("inputPassword")).sendKeys("Admin123");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@class='checkbox-container']/span[1]/input")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@class='checkbox-container']/span[2]/input")).click();
		
		driver.findElement(By.xpath("//button[@class='submit signInBtn']")).click();
	}

}
