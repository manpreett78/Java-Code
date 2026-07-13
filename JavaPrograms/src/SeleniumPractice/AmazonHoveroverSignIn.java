package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AmazonHoveroverSignIn {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement signin = driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));
		
		Actions a1 = new Actions(driver);
		a1.moveToElement(signin).perform();
		
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.xpath("(//span[text()='Sign in'])[1]"));
		e1.click();
				
	}

}
