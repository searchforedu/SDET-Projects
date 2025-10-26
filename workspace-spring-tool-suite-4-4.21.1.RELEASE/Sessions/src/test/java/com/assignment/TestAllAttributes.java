package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestAllAttributes {

	
		public static void main(String[] args) throws InterruptedException {
			
			 WebDriverManager.chromedriver().setup();
			 WebDriver driver = new ChromeDriver();
			 
			 driver.get("https://testautomationpractice.blogspot.com/");
			 driver.manage().window().maximize();
			 
			 driver.findElement(By.id("name")).sendKeys("Hariom");
			 driver.findElement(By.id("email")).sendKeys("hariomkumar845424@gmail.com");
			 driver.findElement(By.id("phone")).sendKeys("8789324724");
			 driver.findElement(By.id("textarea")).sendKeys("East champaran, Bihar");
			 
			 WebElement clickBox = driver.findElement(By.xpath("(//input[@id='male'])[1]"));
			 clickBox.click();
			 
			 
			 

	}

}
