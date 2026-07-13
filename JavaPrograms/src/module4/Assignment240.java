//Write a script to automate "https://www.amazon.in") using Relative xpath 
package module4;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment240 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement search = driver.findElement(By.xpath("//input[@role='searchbox']"));
		search.sendKeys("Shoes" + Keys.ENTER);
		Thread.sleep(3000);
		
		WebElement item = driver.findElement(By.xpath("(//div[@class='a-section a-spacing-none a-spacing-top-small s-title-instructions-style']/a/h2)[1]"));
		item.click();
		Thread.sleep(3000);
		
		Set<String> pcid = driver.getWindowHandles();
		System.out.println(pcid);
		
		Iterator<String> p =pcid.iterator();
		String pid = p.next();
		String cid = p.next();
		
		driver.switchTo().window(cid);
		Thread.sleep(3000);
		
		WebElement add = driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
		add.click();
		Thread.sleep(3000);
		
		WebElement proceed = driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));
		proceed.click();
	}
	

}
