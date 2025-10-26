package com.masai;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class NestedFrameAutomention {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();
		 
		 driver.get("https://v1.training-support.net/selenium/nested-iframes");
		 
		 WebElement outsideframe = driver.findElement(By.xpath("//iframe[@src='/selenium/nested-iframe1']"));
		 
		driver.switchTo().frame(outsideframe);
		 
	   	WebElement innerframe = driver.findElement(By.xpath("//iframe[@src='/selenium/frame1]"));
		   driver.switchTo().frame(innerframe);
		      
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//button[@onclick='goBack()']")).click();
	}

}
