//WAP to enter the email id here with absolute X apth
//Amazon Business
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment238 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/business/register/org/landing?ref_=ab_reg_signin_unifiedauth");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div/div/div/div/div/form/fieldset/input"));
		e1.sendKeys("manpreett@gmail.com" + Keys.ENTER);
	}

}
