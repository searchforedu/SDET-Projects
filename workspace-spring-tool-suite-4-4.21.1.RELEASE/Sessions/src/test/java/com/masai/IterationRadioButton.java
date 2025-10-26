package com.masai;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class IterationRadioButton {

	 public static void main(String[] args) throws InterruptedException {
			
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		 
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 driver.manage().window().maximize();
		 
		 List<WebElement> RadioBrtton = driver.findElements(By.name("radioButton"));
		 Thread.sleep(2000);
          for(WebElement tick : RadioBrtton ) {
        	  tick.click();
          }
	}

}
