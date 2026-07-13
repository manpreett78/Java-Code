package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isEnabledClick1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///D:/learningHTML1.html");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement e1 = driver.findElement(By.xpath("(/html/body/input)[1]"));
		
		e1.sendKeys("Manpreet");
		
		WebElement e2 = driver.findElement(By.xpath("(/html/body/form[2]/input)[1]"));
		e2.click();
		
		WebElement e3 = driver.findElement(By.xpath("/html/body/a"));
		e3.click();
	}

}
