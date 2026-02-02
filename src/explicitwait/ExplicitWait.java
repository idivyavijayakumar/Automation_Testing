package explicitwait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\divya\\eclipse-workspace\\Testing\\Driver\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();


		driver.get("https://www.shoppersstack.com/products_page/23");
		//
//						 driver.findElement(By.id("Check Delivery"));
		//
						// To declare Explicit wait
						 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));		//
						wait.until(ExpectedConditions.elementToBeClickable(By.id("Check Delivery"))); // condition
		//
						driver.findElement(By.id("Check Delivery")).click(); // click

		
	}

}
