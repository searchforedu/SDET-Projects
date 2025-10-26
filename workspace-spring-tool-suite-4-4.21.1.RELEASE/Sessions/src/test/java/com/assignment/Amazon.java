package com.assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amazon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		//driver.findElement(By.id("username")).sendKeys("Hariom@4123");
		//driver.findElement(By.id("password")).sendKeys("Hari1432@");
		//driver.findElement(By.className("fa-sign-in")).click();
		
		driver.findElement(By.id("nav-link-accountList-nav-line-1")).click();
		//driver.findElement(By.partialLinkText("Elemental")).click();

	}

}
