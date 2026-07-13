package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class GroTechRegis {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://grotechminds.com/registeration-form/");
		Thread.sleep(3000);
		WebElement fname = driver.findElement(By.cssSelector("#firstName"));
		fname.sendKeys("Manpreet");
		Thread.sleep(3000);
		
		WebElement lname = driver.findElement(By.cssSelector("#lastName"));
		lname.sendKeys("Singh");
		Thread.sleep(3000);
		
		WebElement mail = driver.findElement(By.id("email"));
		mail.sendKeys("manpreett@abc.com");
		Thread.sleep(3000);
		
		WebElement phone = driver.findElement(By.cssSelector("#phone"));
		phone.sendKeys("9822888905");
		Thread.sleep(5000);
		
		WebElement gender = driver.findElement(By.xpath("//select[@id='gender']"));
		//gender.click();
		Thread.sleep(5000);
		Select s1 = new Select(gender);
		s1.selectByIndex(3);
		
		WebElement state = driver.findElement(By.xpath("//select[@id='state']"));
		Thread.sleep(3000);
		Select s2 = new Select(state);
		s2.selectByIndex(3);
		Thread.sleep(3000);
		
		WebElement aad = driver.findElement(By.cssSelector("#aadhaar"));
		aad.sendKeys("908175819258");
		Thread.sleep(3000);
		
		WebElement pan = driver.findElement(By.cssSelector("#pan"));
		pan.sendKeys("ADWYP9922N");
		Thread.sleep(3000);
		
		WebElement chkbox = driver.findElement(By.xpath("//input[@id='c_bs_1']"));
		chkbox.click();
		Thread.sleep(3000);
		
		WebElement regbutton = driver.findElement(By.xpath("//button[@name='Submit']"));
		regbutton.click();
		Thread.sleep(3000);
		
		driver.switchTo().alert().accept();
	}

}
