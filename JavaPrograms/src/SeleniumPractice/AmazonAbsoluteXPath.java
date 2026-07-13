package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonAbsoluteXPath {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/business/register/org/landing?ref_=ab_reg_signin_unifiedauth");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement e1 = driver.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/div[1]/div[1]/div[1]/div/form/fieldset/input"));
		e1.sendKeys("manpreett@gmail.com");
	}

}




///html/body/div[3]/div/div[2]/div/div[1]/div[1]/div[1]/div/form/fieldset/input