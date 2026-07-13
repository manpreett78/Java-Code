//"Write a Script  to automate https://grotechminds.com/registeration-form/ using id,name ,tagname,linkText,partialLinktext locater
//note:-Dont automate gender,state,checkbox and Register"
package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment231 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/registeration-form/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement e1 = driver.findElement(By.id("firstName"));
		e1.sendKeys("Manpreet");
		WebElement e2 = driver.findElement(By.id("lastName"));
		e2.sendKeys("Talwar");
		WebElement e3 = driver.findElement(By.name("email"));
		e3.sendKeys("manpreett@gmail.com");
		WebElement e4 = driver.findElement(By.name("phone"));
		e4.sendKeys("9822888904");
		WebElement e5 = driver.findElement(By.id("aadhaar"));
		e5.sendKeys("764184659823");
		WebElement e6 = driver.findElement(By.id("pan"));
		e6.sendKeys("ADCET9922N");
			
	}

}
