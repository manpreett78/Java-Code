package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class RSLogin {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions op = new ChromeOptions();
		op.addArguments("start-maximized");
		
		ChromeDriver driver = new ChromeDriver(op);
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		Thread.sleep(3000);
		
		WebElement user = driver.findElement(By.id("username"));
		user.sendKeys("rahulshettyacademy");
		Thread.sleep(3000);
		
		WebElement pass = driver.findElement(By.id("password"));
		pass.sendKeys("Learning@830$3mK2");
		Thread.sleep(3000);
		
		WebElement check = driver.findElement(By.xpath("//div[@class='form-check-inline']/label[2]/span[@class='checkmark']"));
		check.click();
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.xpath("//select[@class='form-control']"));
		e1.click();
		Select s1 = new Select(e1);
		s1.selectByVisibleText("Teacher");
		Thread.sleep(3000);
		
		WebElement e2 = driver.findElement(By.xpath("//input[@id='terms']"));
		e2.click();
		Thread.sleep(3000);
		
		WebElement e3 = driver.findElement(By.cssSelector("#signInBtn"));
		e3.click();
				
	}

}
