package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabledEx {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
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
			System.out.println("Cant perform action since elemnt is not displayed and enabled");
		}
	}

}
