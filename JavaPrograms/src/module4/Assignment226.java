//"Write a programe to lunch the browser and locate the webelement using name "
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment226 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();        
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
        WebElement e1= driver.findElement(By.name("q"));
        e1.sendKeys("India Country");
        
	}

}
