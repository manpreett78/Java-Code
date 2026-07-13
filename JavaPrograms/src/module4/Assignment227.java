//"navigate this url ""https://www.facebook.com/login by using name loacter automate the fields "
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment227 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement e1 = driver.findElement(By.name("email"));
		e1.sendKeys("Manpreett@gmail.com");
		WebElement e2 = driver.findElement(By.name("pass"));
		e2.sendKeys("P@ssw0rd" + Keys.ENTER);
		
	}

}
