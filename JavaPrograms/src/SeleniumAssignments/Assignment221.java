//" Write a programe for getWindowHandles method"
package SeleniumAssignments;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment221 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement e1 = driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("Toys" + Keys.ENTER);
		
		WebElement e2 = driver.findElement(By.xpath("(//a[@class='a-link-normal s-line-clamp-4 s-link-style a-text-normal']/h2/span)[1]"));
		e2.click();
		
		Set<String> pcid = driver.getWindowHandles();
		System.out.println(pcid);
		
		Iterator<String> p = pcid.iterator();
		String pid = p.next();
		String cid = p.next();
		
		driver.switchTo().window(cid);
		
		WebElement e3 = driver.findElement(By.id("add-to-cart-button"));
		e3.click();
	}

}
