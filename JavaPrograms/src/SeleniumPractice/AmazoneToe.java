package SeleniumPractice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AmazoneToe {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement signin = driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));
		Actions a1 = new Actions(driver);
		a1.moveToElement(signin).perform();
		Thread.sleep(3000);
		
		WebElement clicksignin = driver.findElement(By.xpath("//a[@data-nav-role='signin']/div"));
		clicksignin.click();
		Thread.sleep(3000);
		
		WebElement number = driver.findElement(By.cssSelector("input#ap_email_login"));
		number.sendKeys("9822888904");
		Thread.sleep(3000);
		
		WebElement cont = driver.findElement(By.xpath("//span[@class='a-button-inner']/input"));
		cont.click();
		Thread.sleep(3000);
		
		WebElement pass = driver.findElement(By.cssSelector("input#ap_password"));
		pass.sendKeys("mannu123!@#" + Keys.ENTER);
		Thread.sleep(3000);
		
		WebElement search = driver.findElement(By.cssSelector("input#twotabsearchtextbox"));
		search.sendKeys("shoes" + Keys.ENTER);
		Thread.sleep(3000);
		
		WebElement select = driver.findElement(By.xpath("(//a[@class='a-link-normal s-line-clamp-2 puis-line-clamp-3-for-col-4-and-8 s-link-style a-text-normal'])[1]"));
		select.click();
		Thread.sleep(3000);
		
		Set<String> pcid = driver.getWindowHandles();
		System.out.println(pcid);
		
		Iterator<String> it = pcid.iterator();
		String pid =it.next();
		String cid = it.next();
		
		driver.switchTo().window(cid);
		
		WebElement cart = driver.findElement(By.cssSelector("input#add-to-cart-button"));
		cart.click();
		Thread.sleep(3000);
		
		WebElement checkout = driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));
		checkout.click();
		Thread.sleep(3000);
		
		WebElement payment = driver.findElement(By.xpath("(//div[@class='a-fixed-left-grid-col a-col-left']/div/label/input)[1]"));
		payment.click();
		Thread.sleep(3000);
		
		WebElement method = driver.findElement(By.xpath("(//span[@class='a-button-inner']/input)[1]"));
		method.click();
		Thread.sleep(10000);
		
		WebElement pay = driver.findElement(By.xpath("(//form[@id='spc-form']/span/span/span/input)[1]"));
		pay.click();
		
		
	}

}
