package com.masai;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseHover {
	public static void main(String[] args) throws InterruptedException {
		
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();

		 driver.get("https://www.ebay.com/");
		 
		 WebElement electronicsMouseHover = driver.findElement(By.linkText("Electronics"));
		 Thread.sleep(2000);
		 
		 Actions act = new Actions(driver);
			
		act.moveToElement(electronicsMouseHover).build().perform();
		Thread.sleep(2000);
	}
}
