package SeleniumPractice;


	
	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class CleartripClassReturnex {

	    public static void main(String[] args) throws InterruptedException {

	        ChromeDriver driver = new ChromeDriver();

	        driver.get("https://www.cleartrip.com");
	        driver.manage().window().maximize();

	        Thread.sleep(5000);

	        // Close Login Popup
	        WebElement close = driver.findElement(
	                By.xpath("//div[@data-testid='loginPopup']/div/div[2]/*/*"));
	        close.click();

	        Thread.sleep(3000);

	        // Select Round Trip
	        WebElement roundTrip = driver.findElement(By.id("roundtrip"));
	        roundTrip.click();

	        Thread.sleep(2000);

	        // From City
	        WebElement from = driver.findElement(
	                By.xpath("//input[contains(@placeholder,'Where from')]"));
	        from.sendKeys("BLR");

	        Thread.sleep(3000);

	        List<WebElement> fromList = driver.findElements(
	                By.xpath("//div[@role='listbox']//li"));

	        for (WebElement city : fromList) {

	            String text = city.getText();
	            System.out.println(text);

	            if (text.contains("Bengaluru")) {
	                city.click();
	                break;
	            }
	        }

	        Thread.sleep(3000);

	        // To City
	        WebElement to = driver.findElement(
	                By.xpath("//input[contains(@placeholder,'Where to')]"));
	        to.sendKeys("DEL");

	        Thread.sleep(3000);

	        List<WebElement> toList = driver.findElements(
	                By.xpath("//div[@role='listbox']//li"));

	        for (WebElement city : toList) {

	            String text = city.getText();
	            System.out.println(text);

	            if (text.contains("New Delhi")) {
	                city.click();
	                break;
	            }
	        }

	        Thread.sleep(3000);

	        // Open Calendar
	        WebElement calendar = driver.findElement(
	                By.xpath("//div[contains(@class,'homeCalender')]"));
	        calendar.click();

	        Thread.sleep(3000);

	        // Next Month Arrow
	        WebElement nextArrow = driver.findElement(
	                By.xpath("//div[contains(@class,'DayPicker-NavButton--next')]"));
	        nextArrow.click();

	        Thread.sleep(3000);

	        // Departure Date - 21 July 2026
	        List<WebElement> dates = driver.findElements(
	                By.xpath("//div[contains(@class,'Day-grid')]"));

	        for (WebElement date : dates) {

	            String value = date.getAttribute("aria-label");

	            if (value != null && value.contains("21 July 2026")) {

	                System.out.println("Departure Date Selected");
	                date.click();
	                break;
	            }
	        }

	        Thread.sleep(3000);

	        // Return Date - 28 July 2026
	        dates = driver.findElements(
	                By.xpath("//div[contains(@class,'Day-grid')]"));

	        for (WebElement date : dates) {

	            String value = date.getAttribute("aria-label");

	            if (value != null && value.contains("28 July 2026")) {

	                System.out.println("Return Date Selected");
	                date.click();
	                break;
	            }
	        }

	        Thread.sleep(3000);

	        // Search Flights
	        WebElement searchButton = driver.findElement(
	                By.xpath("//button[contains(.,'Search flights')]"));
	        searchButton.click();

	        Thread.sleep(10000);

	        driver.quit();
	    }
	}