//Write a programe for maximize the window
package module4;

import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment222 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.quit();
	}

}
