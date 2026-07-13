//Write a programe to launch browser and navigate this url ("https://www.google.com") using 'get' method
package module4;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Assignment217 {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		EdgeDriver driver1 = new EdgeDriver();
		FirefoxDriver driver2 = new FirefoxDriver();
		
		driver.get("https://www.google.com");
		 driver1.get("https://www.google.com");
		driver2.get("https://www.google.com");
	}

}
