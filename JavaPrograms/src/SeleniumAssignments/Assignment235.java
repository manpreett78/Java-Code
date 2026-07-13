/*WAP to search a product and count the number  product Pharmacy application(any one )
tata1MG
apollo
medicart
etc */

package SeleniumAssignments;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment235 {
	public static void main(String[] args) throws AWTException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.1mg.com");
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.titleContains("Online Pharmacy"));
		
		WebElement e1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='flex alignCenter ']/button")));
		e1.click();
		
		WebElement city = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#location-selector")));
        city.click();
        city.sendKeys(Keys.CONTROL + "a");
        city.sendKeys(Keys.DELETE);
        city.sendKeys("Pune");
        
        WebElement suggestion = wait.until(
        	    ExpectedConditions.elementToBeClickable(
        	        By.xpath("//div[contains(text(),'Pune')]")));

        	suggestion.click();
        
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#search-medicine")));
        search.sendKeys("Pan D" + Keys.ENTER);
        
        List<WebElement> ll = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='flex SearchResultContainer__cardContainer__dgEls col-5 SearchResultContainer__noMargin__GAbbc']/a")));
        int count = ll.size();
        System.out.println("The count of the Searched Item is" + count);
	}
	

}








//div[@class='flex alignCenter ']/button