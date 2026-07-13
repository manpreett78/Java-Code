//Write a script to automate give url https://grotechminds.com/payments/
package SeleniumAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment232 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/payments/");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement card = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#cardNumber")));
		card.sendKeys("4710 0000 6198 3415");
		
		WebElement expdt = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#expiryDate")));
		expdt.sendKeys("12/2026");
		
		WebElement cv = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#cvv")));
		cv.sendKeys("341");
		
		WebElement type = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//select[@id='cardType']")));
		
		Select s1 = new Select(type);
		s1.selectByVisibleText("Mastercard");
		
		WebElement amt = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#amount")));
		amt.sendKeys("2000");
		
		WebElement chk1 = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#saveCard")));
		chk1.click();
		
		WebElement sub = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='submit']")));
		sub.click();
		
	}

}
