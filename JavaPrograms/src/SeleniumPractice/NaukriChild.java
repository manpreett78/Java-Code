package SeleniumPractice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NaukriChild {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.naukri.com/registration/createAccount?");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement e1 = driver.findElement(By.xpath("//button[@name ='google-register']/span[2]"));
		e1.click();
		Thread.sleep(3000);
		Set<String> pcid = driver.getWindowHandles();
		System.out.println(pcid);
		Iterator<String> it = pcid.iterator();
		String pid =it.next();
		String cid = it.next();
		driver.switchTo().window(cid);
		WebElement e2 = driver.findElement(By.cssSelector("input#identifierId"));
		e2.sendKeys("manpreett@abc.com");
		Thread.sleep(3000); 
		
		WebElement e3 = driver.findElement(By.cssSelector("div#identifierNext"));
		e3.click();
	}

}
