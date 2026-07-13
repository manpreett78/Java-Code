package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Netflix {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.netflix.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.xpath("//a[@class='e136yimv2 default-ltr-iqcdef-cache-1f3p1x0']"));
		e1.click();
		Thread.sleep(3000);
		WebElement e2 = driver.findElement(By.id(":R5akql6l9allbaldajkm:"));
		e2.sendKeys("manpreett@gmail.com" +Keys.ENTER);
		Thread.sleep(3000);
		
		WebElement e3 = driver.findElement(By.name("challengeOtp"));
		e3.sendKeys("3188");
		
		
	}

}
