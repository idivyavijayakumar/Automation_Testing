package Dropdown;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FacebookDropdownTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\divya\\eclipse-workspace\\Testing\\Driver\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/reg");
		
		WebElement dayDropdown = driver.findElement(By.id("day"));
        WebElement monthDropdown = driver.findElement(By.id("month"));
        WebElement yearDropdown = driver.findElement(By.id("year"));
        
        Select day = new Select(dayDropdown);
        Select month = new Select(monthDropdown);
        Select year = new Select(yearDropdown);
        
        day.selectByIndex(21);
        month.selectByValue("7");
        year.selectByVisibleText("2003");
        
        List<WebElement> allDays = day.getOptions();
        for (WebElement days : allDays) {
        	System.out.println(days.getText());
        }
	}

}