package seleniumpractice;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
public class FirstExercise {

	public static void main(String[] args) throws InterruptedException, IOException {
//		step 1 :system config
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\divya\\eclipse-workspace\\Testing\\Driver\\chromedriver.exe");
		
//		step 2 :webdriver creation
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		//
		//Step1: Type casting web driver to take screenshot(ex: type of reference type casting)
//		TakesScreenshot ts = (TakesScreenshot) driver;
		// Step 2: Get screenshot with desired format
//				File tempfile = ts.getScreenshotAs(OutputType.FILE);
				
		
		File tempfile = driver.findElement(By.name("login")).getScreenshotAs(OutputType.FILE);
		
		//Step 3: Naming for screenshot
		String fileName = "TC002.png";
		
		//Step 4: Define the source folder to save the file 
		File sourcefolder = new File("./Screenshot/"+fileName);
		
		//Step 5: Use file handler to move the temp file to the source folder
		FileHandler.copy(tempfile, sourcefolder);
		
		driver.close();
		

	}

	}


