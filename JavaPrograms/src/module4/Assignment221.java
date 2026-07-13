//" Write a programe for getWindowHandle and getWindowHandles method"
package module4;

import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment221 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		String title = driver.getTitle();
		System.out.println(title);
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		String winhdl =driver.getWindowHandle();
		System.out.println(winhdl);
		
		Set <String> pcid =driver.getWindowHandles();
		System.out.println(pcid);
	}

}
