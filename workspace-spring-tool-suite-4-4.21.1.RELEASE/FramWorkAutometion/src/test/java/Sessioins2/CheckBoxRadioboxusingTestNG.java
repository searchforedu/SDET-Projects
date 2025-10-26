package Sessioins2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckBoxRadioboxusingTestNG {
	WebDriver driver;
	
	@BeforeTest
	public void setup() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
    	driver = new ChromeDriver();
    	
    	 driver.manage().window().maximize();
    	
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 Thread.sleep(2000);
	}
	@Test(priority=0)
	public void checkbox() {
		WebElement checkbox = driver.findElement(By.id("checkBoxOption1"));
        checkbox.click();
		
	}
	@Test(priority=1)
	public void multiplecheckbox() throws InterruptedException {
		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
		 //for(int i=0; i<checkboxes.size(); i++) {
		 //checkboxes.get(i).click();
		 //}
		 
		 for( WebElement check : checkboxes) {
		 check.click();
		 }
		 
		// Thread.sleep(2000);
	    // for( WebElement check : checkboxes) {
			// check.click();
			// }
		
	}
	@Test
	public void radiobutton() {
		driver.findElement(By.name("radioButton")).click();
		
	}
	@Test
	public void multipleradiiobutton() throws InterruptedException {
		
		List<WebElement> RadioBrtton = driver.findElements(By.name("radioButton"));
		 Thread.sleep(2000);
         for(WebElement tick : RadioBrtton ) {
       	  tick.click();
         }
		
	}
}
