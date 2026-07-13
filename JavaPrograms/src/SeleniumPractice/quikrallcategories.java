package SeleniumPractice;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class quikrallcategories {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.geolocation", 2);
		
		options.setExperimentalOption("prefs", prefs);
		
		ChromeDriver driver = new ChromeDriver(options);
		driver.get("https://www.quikr.com");
		driver.manage().window().maximize();
		Thread.sleep(8000);
		
		WebElement e1 = driver.findElement(By.xpath("//div[@class='wpn_modal_actionButtonsContainer']/button[1]"));
		e1.click();
		Thread.sleep(3000);
		
		WebElement allcat = driver.findElement(By.xpath("//div[@class='select-category']/a"));
		allcat.click();
		
		List<WebElement> list = driver.findElements(By.xpath("//div[@id='category-dropdown']/ul/li"));
		int count = list.size();
		System.out.println(count);
		
		for(int i=0; i<count; i++)
		{
			String text = list.get(i).getText();
			
			if(text.equals("Jobs"))
			{
				list.get(i).click();
				break;
			}
		}
		
		WebElement type = driver.findElement(By.xpath("//input[@id='query']"));
		type.sendKeys("Testing");
		Thread.sleep(3000);
		WebElement list1 = driver.findElement(By.xpath("//div[@id='searchautosuggestnew']/div/div[2]/descendant::span[text()='software testing']"));
		list1.click();
		Thread.sleep(3000);
		
		WebElement n1 = driver.findElement(By.xpath("//div[@id='ad375567340']/descendant::button"));
		n1.click();
		
		
		//int count1 = list1.size();
		//System.out.println(count1);
		
		/*for(int i=0; i<count1; i++)
		{
			String text = list1.get(i).getText();
			if(text.equals("software testing"))
			{
				list1.get(i).click();
				break;
			}
		}*/
	/*	allcat.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		allcat.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		allcat.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		allcat.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		allcat.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		allcat.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		allcat.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000); */
		
}
}