package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FacebookLoginClickEnter {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://www.facebook.com/login");
		Thread.sleep(3000);
		
		WebElement user = driver.findElement(By.name("email"));
		user.sendKeys("manpreett@rediffmail.com");
		
		WebElement pass = driver.findElement(By.name("pass"));
		pass.sendKeys("Sairam123!@#" + Keys.ENTER);
		
	
	}

}
