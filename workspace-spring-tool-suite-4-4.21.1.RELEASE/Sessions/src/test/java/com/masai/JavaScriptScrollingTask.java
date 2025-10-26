package com.masai;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JavaScriptScrollingTask {

	
		public static void main(String[] args) {
			 WebDriverManager.chromedriver().setup();
			 WebDriver driver = new ChromeDriver();
			
			 driver.manage().window().maximize();
			 JavascriptExecutor exeptiononscrolling = (JavascriptExecutor)driver;
			 
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			 driver.get("https://testautomationpractice.blogspot.com/");
			 
			 
			 driver.switchTo().frame(0);
			 
			 WebElement radiobuttonClick = driver.findElement(By.id("RESULT_RadioButton-1_0"));
			 
			 WebElement gender = driver.findElement(By.id("q2_label"));
			 exeptiononscrolling.executeScript("arguments[0].scrollIntoView();", gender);
				
			 exeptiononscrolling.executeScript("arguments[0].click();", radiobuttonClick);
	}

}
