package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class quikrredo {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.quikr.com");
		driver.manage().window().maximize();
		Thread.sleep(8000);
		
		WebElement e1 = driver.findElement(By.xpath("//div[@class='wpn_modal_actionButtonsContainer']/button[1]"));
		e1.click();
		Thread.sleep(3000);
		
		WebElement e2 = driver.findElement(By.xpath("//div[@class='header-right']/descendant::label[@class='user-name']"));
		e2.click();
		Thread.sleep(3000);
		
		WebElement e3 = driver.findElement(By.xpath("//div[@class='nls_formControl']/child::input"));
		e3.sendKeys("9345688932");
		Thread.sleep(3000);
		
		WebElement e4 = driver.findElement(By.xpath("//button[@class='nls_primaryButton']"));
		e4.click();
	}

}
