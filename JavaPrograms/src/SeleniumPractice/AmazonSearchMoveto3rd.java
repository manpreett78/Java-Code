package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearchMoveto3rd {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.Amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement search = driver.findElement(By.cssSelector("input#twotabsearchtextbox"));
		search.sendKeys("toys");
		Thread.sleep(3000);
		
		WebElement searchgo = driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		searchgo.click();
		
		List<WebElement> list = driver.findElements(By.xpath("//a[@class='a-link-normal s-line-clamp-4 s-link-style a-text-normal']"));
		int count = list.size();
		System.out.println(count);
		

		for(int i=0; i<1; i++)
		{
			list.get(i).click();
			Thread.sleep(5000);
			
			driver.navigate().back();
			Thread.sleep(3000);
			
		}
		
	}

}
