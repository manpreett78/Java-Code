//Write a script for isDisplayed,isEnabled,isSelected method .
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment237 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("file:///D:/learningHTML1.html");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.id("1"));
		
		if(e1.isDisplayed() && e1.isEnabled())
		{
			e1.sendKeys("Manpreet");
		}
		else
		{
			System.out.println("The webelement is either not displayed or not enabled");
		}
		
		WebElement e2 = driver.findElement(By.id("123"));
		
		if(e2.isSelected())
		{
			System.out.println("The option is already selected");
		}
		else
		{
			e2.click();
		}
	}

}
