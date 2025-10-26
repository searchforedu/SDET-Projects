package com.masai;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Day_2 {

	public static void main(String[] args) throws InterruptedException {
		
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		 
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 
		 
		 
		//driver.findElement(By.xpath("//label[@for='radio1']")).click();
         WebElement checkbox = driver.findElement(By.id("checkBoxOption1"));
         checkbox.click();
         
         Thread.sleep(2000);
         WebElement checkbox1 = driver.findElement(By.id("checkBoxOption2"));
         checkbox1.click();
         
	}

}
