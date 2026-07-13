package SeleniumPractice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EBayClass {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement search = driver.findElement(By.xpath("//input[@role='combobox']"));
		search.sendKeys("Shoes" + Keys.ENTER);
		Thread.sleep(3000);
		String s = driver.getWindowHandle();
		System.out.println(s);
		Thread.sleep(3000);
		
		
		WebElement cart = driver.findElement(By.xpath("(//a[@class='s-card__link'])[3]"));
		cart.click();
		Thread.sleep(8000);
		
		Set<String> pcid = driver.getWindowHandles();
		
		
		for (String window : pcid)
		{
			if (!window.equals(s))
			{
				driver.switchTo().window(window);
				break;
			}
		}
		WebElement item = driver.findElement(By.id("atcBtn_btn_1"));
		item.click();
		Thread.sleep(3000);
		
		WebElement chkout = driver.findElement(By.xpath("//span[text()='Checkout 1 item']"));
		chkout.click();
		
		//Sir i am not able to click "continue on google" as when i click the the checkout button it asks for captcha, rest the scenario is done
		
		
	}

}
