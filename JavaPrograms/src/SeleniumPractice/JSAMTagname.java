package SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class JSAMTagname 
{
        public static void main(String[] args) throws InterruptedException 
        {
                ChromeDriver driver=new ChromeDriver();        
                driver.get("file:///D:/learningHTML1.html");
                driver.manage().window().maximize();
                WebElement e1=        driver.findElement(By.tagName("a"));
                e1.click();
                
        
        }
}