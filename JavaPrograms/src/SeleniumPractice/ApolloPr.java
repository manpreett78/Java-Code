package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ApolloPr {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.apollopharmacy.in");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		
		WebElement e1 = driver.findElement(By.cssSelector("ct-web-popup-imageonly")); // This is a css selector locator for shadow host
	
		SearchContext shadowRoot = e1.getShadowRoot();
		
		WebElement closebtn = shadowRoot.findElement(By.cssSelector("div#close"));
		closebtn.click();
		
		WebElement search = driver.findElement(By.xpath("//div[@class='SearchRoot-module-scss-module__8-EQdW__searchSelectMain']"));
		search.click();
		Thread.sleep(3000); 
		
		WebElement searchMed = driver.findElement(By.id("searchProduct"));
		searchMed.sendKeys("Crocin" + Keys.ENTER);
		Thread.sleep(5000);
		
		List<WebElement> list = driver.findElements(By.xpath("//div[@class='ProductCard-module-scss-module__hvD3IG__pcContainer']/div/div/div[1]/div/child::*/child::*"));
		int count = list.size();
		System.out.println(count);
		list.get(0).click();
		
	}

}
