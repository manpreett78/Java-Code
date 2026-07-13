//Write a script  to fetch all linktext of webpage.use url:-https://www.google.in
package module4;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment234 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		List<WebElement> list = driver.findElements(By.tagName("a"));
		
		for(int i=0; i<list.size(); i++)
		{
			WebElement e1 = list.get(i);
			String text = e1.getText();
			System.out.println(text);
		}
		
		
	}

}
