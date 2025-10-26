package com.masai;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertBox {

	
		public static void main(String[] args) throws InterruptedException {
			
			 WebDriverManager.chromedriver().setup();
			 WebDriver driver = new ChromeDriver();
			
			 driver.manage().window().maximize();
			 
			 driver.get("https://www.hyrtutorials.com/p/alertsdemo.html#google_vignette");
			 
			 driver.findElement(By.id("alertBox")).click();
			 Alert al = driver.switchTo().alert();
			 al.accept();

	}

}
