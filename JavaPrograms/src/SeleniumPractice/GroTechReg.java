package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class GroTechReg {
	public static void main(String[] args) throws InterruptedException {
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://grotechminds.com/registeration-form/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement uname = driver.findElement(By.id("firstName"));
		uname.sendKeys("Manpreet");
		Thread.sleep(3000);
		WebElement lname = driver.findElement(By.id("lastName"));
		lname.sendKeys("Talwar");
		Thread.sleep(3000);
		WebElement ename = driver.findElement(By.xpath("//input[@name='email']"));
		ename.sendKeys("manpreett@gmail.com");
		Thread.sleep(3000);
		WebElement pname = driver.findElement(By.id("phone"));
		pname.sendKeys("9822888904");
		Thread.sleep(3000);
		WebElement aa = driver.findElement(By.id("aadhaar"));
		aa.sendKeys("9021 7574 9251");
		Thread.sleep(3000);
		WebElement p = driver.findElement(By.id("pan"));
		p.sendKeys("ADQPT8811M");
	}

}
