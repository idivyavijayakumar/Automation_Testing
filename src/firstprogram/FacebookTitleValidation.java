package firstprogram;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class FacebookTitleValidation {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\divya\\eclipse-workspace\\Testing\\Driver\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);

		String expectedTitle = "Facebook – log in or sign up";
		String actualTitle = driver.getTitle();
		System.out.println("The actual title is: " + actualTitle);

		if (actualTitle.equals(expectedTitle)) {

			System.out.println("PASS - Title matched");

		} else {

			System.out.println("FAIL - Title not matched");
			
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			String fileName = "Title.png";

			File destination = new File("./Screenshot/" + fileName);
			FileHandler.copy(source, destination);
		}

		driver.close();

	}

}
