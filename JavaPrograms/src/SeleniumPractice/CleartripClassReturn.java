package SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CleartripClassReturn {
	
	public static void main(String[] args) throws InterruptedException 
	{
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.cleartrip.com");
	driver.manage().window().maximize();
	Thread.sleep(3000);

	WebElement close = driver.findElement(By.xpath("//div[@data-testid='loginPopup']/div/div[2]/child::*/child::*"));
	close.click();
	Thread.sleep(3000);
	
	WebElement radio = driver.findElement(By.xpath("//input[@id='roundtrip']"));
	radio.click();
	
	WebElement from = driver.findElement(By.xpath("//input[@class='w-100p fs-16 fw-500 c-neutral-900']"));
	from.sendKeys("BLR");
	
	List<WebElement> list = driver.findElements(By.xpath("//div[@role='listbox']/ul/li"));
	int count = list.size();
	System.out.println(count);
	
	for (int i=0; i<count; i++)
	{
		String text = list.get(i).getText();
		if(text.contains("Bengaluru"))
		{
			list.get(i).click();
			break;
		}
	}
	
	WebElement to = driver.findElement(By.xpath("//div[@class='field-2 flex h-13 flex-middle p-relative pr-4 w-100p ']/input"));
	to.sendKeys("DEL"); 
	
	List<WebElement> list2 = driver.findElements(By.xpath("//div[@role='listbox']/ul/li"));
	int count1 = list2.size();
	System.out.println(count1);
	
	for(int i=0; i<count1;i++)
	{
		String text1 = list2.get(i).getText();
		if(text1.contains("New Delhi"))
		{
			list2.get(i).click();
			break;
		}
	}
	
	Thread.sleep(3000);
	
	WebElement date = driver.findElement(By.xpath("(//div[@class='c-inherit flex flex-1 flex-nowrap fs-16 fw-500 card-price'])[2]"));
	date.click();
	Thread.sleep(3000);
	
	WebElement arrow = driver.findElement(By.xpath("//div[@class='DayPicker-wrapper']/div/div[2]/child::*/child::*"));
	arrow.click();
	Thread.sleep(3000);
	
	List<WebElement> list3 = driver.findElements(By.xpath("//div[@class='Day-grid flex flex-middle flex-column flex-top']		"));
	int count3 = list3.size();
	System.out.println(count3);
	
	for (int i=0; i<count3; i++)
	{
		String texta =list3.get(i).getText();
		System.out.println(texta);
		if(texta.contains("7421"))
		{
			list3.get(i).click();
			break;
		}
	}
	
	WebElement ret = driver.findElement(By.xpath("(//div[@class='Day-grid flex flex-middle flex-column flex-top'])[50]		"));
	ret.click();
			
	//(By.xpath("//div[@class='flex flex-middle p-relative homeCalender']/div[3]"));
	ret.click();
	Thread.sleep(3000);
	
	//WebElement arrow1 = driver.findElement(By.xpath("//div[@class='DayPicker-wrapper']/div/div[2]/child::*/child::*"));
	//arrow1.click();
	//Thread.sleep(3000);
	
	WebElement date1 = driver.findElement(By.xpath("(//div[@class='Day-grid flex flex-middle flex-column flex-top'])[50]"));
	date1.click();
	}
		}
	
	


