package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Day_1Assignment {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
        driver.get("https://www.facebook.com/");
        /*
        driver.findElement(By.className("_6luy")).sendKeys("Hse78953");
        driver.findElement(By.className("_9npi")).sendKeys("Hariiom142");
        
        //driver.findElement(By.className("_51sy")).click();
        
        driver.findElement(By.linkText("Forgotten password?")).click();
        
        driver.findElement(By.id("identify_email")).sendKeys("Saket44@gmail.com");
        
        driver.findElement(By.id("did_submit")).click();
        driver.findElement(By.className("_42ft")).click();
        */
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("#email")).sendKeys("Hariom"); // through id
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("123");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[name='login']")).click();
		
		
        }

}
