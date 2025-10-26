package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class XpathRelated {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/login");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='username' and @type = 'text']")).sendKeys("Shree");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='password' and @name='password']")).sendKeys("Hari@");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='radius']")).click();

	}

}
