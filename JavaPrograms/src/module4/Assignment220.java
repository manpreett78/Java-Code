//Write a programe for fetching currentURL by using selenium 
package module4;

import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment220 {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.Amazon.com");
		driver.manage().window().maximize();
		String title = driver.getTitle();
		System.out.println(title);
		String url = driver.getCurrentUrl();
		System.out.println(url);
	}

}
