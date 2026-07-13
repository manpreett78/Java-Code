package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAxesBrandsAmazon {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/s?k=shoe&crid=J5PNUYS2NII1&sprefix=sh%2Caps%2C260&ref=nb_sb_noss_2");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.xpath("//div[@id='brandsRefinements']/descendant::span[text()='ASIAN']/preceding-sibling::div/label/i"));
		e1.click();
		
	}

}
