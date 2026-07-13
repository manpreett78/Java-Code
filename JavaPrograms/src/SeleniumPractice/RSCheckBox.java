package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RSCheckBox {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		
		ChromeDriver driver = new ChromeDriver(Options);
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		Thread.sleep(4000);
		
		WebElement e1 = driver.findElement(By.xpath("//div[@id ='checkbox-example']/fieldset/label[3]/input"));
		e1.click();
	}

}
