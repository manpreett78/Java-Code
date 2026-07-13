//navigate this url "https://www.facebook.com/login by using the name locator automate the fields
package SeleniumAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment227 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement user = driver.findElement(By.cssSelector("#_R_1h6kqsqppb6amH1_"));
		user.sendKeys("manpreett@rediffmail.com");
		
		WebElement pass = driver.findElement(By.cssSelector("#_R_1hmkqsqppb6amH1_"));
		pass.sendKeys("Admin123");
		
		WebElement login = driver.findElement(By.xpath("//span[text()='Log in']"));
		login.click();
		
		
	}

}
