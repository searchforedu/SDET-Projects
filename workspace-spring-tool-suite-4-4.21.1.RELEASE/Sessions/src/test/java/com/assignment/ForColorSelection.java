package com.assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ForColorSelection {

	public static void main(String[] args) throws InterruptedException {
		
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		 
		 driver.get("https://testautomationpractice.blogspot.com/");
		 driver.manage().window().maximize();
		 
		 WebElement clickBox = driver.findElement(By.xpath("(//input[@id='male'])[1]"));
		 clickBox.click();
		 
		 Thread.sleep(2000);
		 driver.findElement(By.id("female")).click();
		 
		 
		  WebElement selectOption = driver.findElement(By.id("colors"));
		 
		 Select s = new Select(selectOption);
		 /*
		 s.selectByIndex(0);
		 Thread.sleep(2000);
		 s.selectByIndex(1);
		 Thread.sleep(2000);
		 s.selectByIndex(2);
		 Thread.sleep(2000);
		 s.selectByIndex(3);
		 Thread.sleep(2000);
		 s.selectByIndex(4);
		 */
		 s.selectByValue("red");
		 Thread.sleep(2000);
		 s.deselectByValue("red");
		 Thread.sleep(2000);
		 s.selectByValue("blue");
		 Thread.sleep(2000);
		 s.deselectByValue("blue");
		 Thread.sleep(2000);
		 s.selectByValue("green");
		 Thread.sleep(2000);
		 s.deselectByValue("green");
		 Thread.sleep(2000);
		 s.selectByValue("yellow");
		 Thread.sleep(2000);
		 s.deselectByValue("yellow");
		 Thread.sleep(2000);
		 s.selectByValue("white");
		 
		 
	}
	
}
