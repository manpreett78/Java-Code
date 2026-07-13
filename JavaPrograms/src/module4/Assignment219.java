//Write a programe for  gettitle method 
package module4;

import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment219 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.Amazon.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		String b1 = driver.getTitle();
		System.out.println(b1);
		if (b1.contains("Manpreet"))
		{
			driver.get("https://youtube.com");
		}
		else
		{
			driver.quit();
		}
	}

}
