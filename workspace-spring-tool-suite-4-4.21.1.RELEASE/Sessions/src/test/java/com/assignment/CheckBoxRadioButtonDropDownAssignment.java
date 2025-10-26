package com.assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckBoxRadioButtonDropDownAssignment {

		
		public static void main(String[] args) throws InterruptedException {
			
			 WebDriverManager.chromedriver().setup();
			 WebDriver driver = new ChromeDriver();
			 
			 driver.get("https://testautomationpractice.blogspot.com/");
			 driver.manage().window().maximize();
			 
			 WebElement clickBox = driver.findElement(By.xpath("(//input[@id='male'])[1]"));
			 clickBox.click();
			 
			 Thread.sleep(2000);
			 driver.findElement(By.id("female")).click();
			 //for Day
			 /*
			 //driver.findElement(By.id("sunday")).click(); // it is also working 
			WebElement sunday = driver.findElement(By.id("sunday"));
			sunday.click();
			
			//driver.findElement(By.id("monday")).click();
			WebElement monday = driver.findElement(By.id("monday"));
			monday.click();
			 
			//driver.findElement(By.id("tuesday")).click();
			WebElement tuesday = driver.findElement(By.id("tuesday"));
			tuesday.click();
			
			//driver.findElement(By.id("wednesday")).click();
			WebElement wednwsday = driver.findElement(By.id("wednesday"));
			wednwsday.click();
			
			//driver.findElement(By.id("thursday")).click();
			WebElement thursday = driver.findElement(By.id("thursday"));
			thursday.click();
			
			//driver.findElement(By.id("friday")).click();
			WebElement friday = driver.findElement(By.id("friday"));
			friday.click();
			
			//driver.findElement(By.id("saturday")).click();
			WebElement saturday = driver.findElement(By.id("saturday"));
			saturday.click();
			*/
			 
			 List<WebElement> checkBox = driver.findElements(By.className("form-check-input"));
			 
			 for(WebElement checked : checkBox ) {
			 checked.click();
			 }
			 
			 Thread.sleep(2000);
			 for(WebElement checked : checkBox ) {
			 checked.click();
			 }
			  
			 
	}

}
