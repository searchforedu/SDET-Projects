package com.masai;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SingleFramdemo {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();
		 
		 driver.get("https://demo.automationtesting.in/Frames.html");
		 
		 driver.switchTo().frame(0);
		 
		 driver.findElement(By.xpath("//input[@type='text']"));
		 
		 //driver.switchTo()args.

	}

}
