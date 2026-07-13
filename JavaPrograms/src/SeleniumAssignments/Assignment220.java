//Write a programe for fetching currentURL by using selenium 
package SeleniumAssignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment220 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		String title=driver.getTitle();
		String url = driver.getCurrentUrl();
		
		System.out.println(title);
		System.out.println(url);
	}

}
