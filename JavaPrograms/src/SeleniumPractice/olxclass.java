package SeleniumPractice;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class olxclass {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.geolocation", 2);
		
		options.setExperimentalOption("prefs", prefs);
		
		ChromeDriver driver = new ChromeDriver(options);
		driver.get("https://www.olx.in");
		driver.manage().window().maximize();
		Thread.sleep(12000);
		
		WebElement login = driver.findElement(By.xpath("//div[@class='g3FFb _28xB_']/div[2]/button/child::*[1]"));
		login.click();
		Thread.sleep(14000);
		WebElement phone = driver.findElement(By.xpath("//div[@class='_3B-7x']/div[2]/button/descendant::span"));
		phone.click();
		Thread.sleep(12000);
		
		WebElement num = driver.findElement(By.xpath("//input[@id='phone']"));
		num.sendKeys("9876512345");
		Thread.sleep(12000);
		
		WebElement next = driver.findElement(By.xpath("//button[@type='submit']/span"));
		next.click();
		//html/body/div[2]/div/div/div/div[2]/button/span
	}

}
