//"Write a Script  to automate https://grotechminds.com/registeration-form/
// note:-Dont automate gender,state,checkbox and Register"

package SeleniumAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment231 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/registeration-form/");
		driver.manage().window().maximize();
		String title = driver.getTitle();
		System.out.println(title);
		
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement e1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")));
		e1.sendKeys("Manpreet");
		
		WebElement e2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("lastName")));
		e2.sendKeys("Singh");
		
		WebElement e3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
		e3.sendKeys("manpreett@gmail.com");
		
		WebElement e4 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("phone")));
		e4.sendKeys("8974563871");
		
		WebElement gender = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='gender']")));
		
		Select s1 = new Select(gender);
		s1.selectByIndex(0);
		
		WebElement st = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@name='state")));
		Select s2 = new Select(st);
		s2.selectByIndex(4);
		WebElement e5 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("aadhaar")));
		e5.sendKeys("1234 1234 1234");
		
		WebElement e6 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("pan")));
		e6.sendKeys("BEWLY9922N");
	}

}
