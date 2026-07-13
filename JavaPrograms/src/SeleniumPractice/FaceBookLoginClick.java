package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FaceBookLoginClick {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized"); 
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://www.facebook.com/login");
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.id("_R_1h6kqsqppb6amH1_"));
		e1.sendKeys("manpreett@rediffmail.com");
		Thread.sleep(3000);
		WebElement e2 = driver.findElement(By.id("_R_1hmkqsqppb6amH1_"));
		e2.sendKeys("Sairam123!@#");
		Thread.sleep(3000);
		
		WebElement e3 = driver.findElement(By.xpath("//span[text()='Log in']"));
		e3.click();
	}

}
