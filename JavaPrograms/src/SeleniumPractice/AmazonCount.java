package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonCount {
	public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.in");
	driver.manage().window().maximize();
	Thread.sleep(3000);
	
	List<WebElement> ll = driver.findElements(By.tagName("a"));
	Thread.sleep(3000);
	
	for (int i =0; i<ll.size();i++)
	{
		WebElement e1 = ll.get(i);
		System.out.println(e1.getText());
	}
	
	

}
}
