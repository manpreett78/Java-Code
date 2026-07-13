package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AbsolutePathAmazon {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://www.amazon.in/business/register/org/landing?ref_=ab_reg_signin_unifiedauth");
		Thread.sleep(3000);
		WebElement e1 = driver.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/div/div/div/div/form/fieldset/input"));
		e1.sendKeys("manpreett@gmail.com");
		
	}

}
