package module4;

import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;

public class DriverMethods1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		String title = driver.getTitle();
		System.out.println(title);
		
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		String parentID = driver.getWindowHandle();
		System.out.println(parentID);
		
		Set<String> pcid = driver.getWindowHandles();
		System.out.println(pcid);
	}

}
