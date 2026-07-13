package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearchFirstClick {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement searchBox = driver.findElement(By.cssSelector("#twotabsearchtextbox"));
		searchBox.sendKeys("Shoes" + Keys.ENTER);
		Thread.sleep(3000);
		
		WebElement elementclk = driver.findElement(By.xpath("(//div[@class='a-section a-spacing-micro'])[1]"));
		elementclk.click();
		
		WebElement addToCart = driver.findElement(By.cssSelector("#add-to-cart-button"));
		addToCart.click();
		
	
	}
	

}
