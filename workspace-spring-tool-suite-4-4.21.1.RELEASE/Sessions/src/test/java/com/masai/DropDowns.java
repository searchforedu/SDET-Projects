package com.masai;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDowns {

	public static void main(String[] args) throws InterruptedException {
		
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		 
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 driver.manage().window().maximize();
		 
		 WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
		 
		 //Creation of object of select class
		 Select s = new Select(dropdown);
		 
		 
	     //  Select by  Index
		 s.selectByIndex(1);
		 /*
		 Thread.sleep(3000);
		 s.selectByIndex(2);
         Thread.sleep(3000);
         s.selectByIndex(3);
         
         //Select by value
         s.selectByValue("option1");
         Thread.sleep(3000);
         s.selectByValue("option2");
         Thread.sleep(3000);
         s.selectByValue("option3");
		 */

	}

}
