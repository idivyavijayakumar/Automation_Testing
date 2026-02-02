package popUps;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConformationPopUp {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", "C:\\Users\\divya\\eclipse-workspace\\Testing\\Driver\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/documentation/webdriver/interactions/alerts/");
		driver.findElement(By.linkText("See a sample confirm")).click();

		Alert alert = driver.switchTo().alert();
		// Store the alert text in a variable and verify it
		String text = alert.getText();
		System.out.println(text);

		// Press the OK button
		alert.dismiss();
	}

}
