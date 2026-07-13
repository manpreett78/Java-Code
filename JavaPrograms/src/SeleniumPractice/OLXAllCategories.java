package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OLXAllCategories {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.olx.in");
		//driver.manage().window().maximize();
		Thread.sleep(6000);
		
		WebElement e1 = driver.findElement(By.xpath("//span[text()='All Categories']"));
		e1.click();
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
		WebElement job = driver.findElement(By.xpath("(//div[@class='P9UDC yFQ0R']/a)[7]"));
		job.click();
		Thread.sleep(5000);
		
		WebElement jobcat = driver.findElement(By.xpath("//ul[@class='_2Vng7']/li/descendant::span[text()='IT Engineer & Developer']"));
		jobcat.click();

}
}
