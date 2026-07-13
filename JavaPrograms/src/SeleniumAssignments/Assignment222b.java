package SeleniumAssignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Assignment222b {
	public static void main(String[] args) {
		
		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("start-maximized");
		
		WebDriver driver = new ChromeDriver(Options);
		driver.get("https://www.google.com");
	}

}
