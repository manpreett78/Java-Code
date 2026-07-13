//Write a programe to lunch the browser and navigate https://www.amazon.in url and type the value in searchbox 
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment223 {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@role='searchbox']")).sendKeys("Shoes");
		
	}

}
