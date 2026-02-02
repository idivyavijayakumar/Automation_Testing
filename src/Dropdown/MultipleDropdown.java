package Dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class MultipleDropdown {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver", "C:\\Users\\divya\\eclipse-workspace\\Testing\\Driver\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/dropdowns");

		// Identify listbox
		WebElement heroes = driver.findElement(By.id("superheros"));
		Select myHeroes = new Select(heroes);

		boolean multiple = myHeroes.isMultiple();
		System.out.println(multiple);

		myHeroes.selectByIndex(9);
		myHeroes.selectByIndex(10);
		myHeroes.selectByIndex(11);


		myHeroes.selectByValue("bt");

		System.out.println("First selected option is : " 
		        + myHeroes.getFirstSelectedOption().getText());

		List<WebElement> allSelectedOptions = myHeroes.getOptions();
		for (WebElement Hero : allSelectedOptions) {
        	System.out.println(Hero.getText());
		}
//		List<WebElement> allSelectedOptions1 = myHeroes.getOptions();
//
//		for (int i = 0; i < 3; i++) {
//		    myHeroes.selectByIndex(i);
//		}

        	
		Thread.sleep(3000);
		myHeroes.deselectAll();

		driver.quit();


	}


}
