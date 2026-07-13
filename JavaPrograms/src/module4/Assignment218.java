//Write a programe to launch browser and use close and quit driver method
package module4;

import org.openqa.selenium.chrome.ChromeDriver;


public class Assignment218 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.Amazon.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.close();
		
	}

}
