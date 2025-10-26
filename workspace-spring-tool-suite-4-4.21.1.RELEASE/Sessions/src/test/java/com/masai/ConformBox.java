package com.masai;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

 public class ConformBox {
	     public static void main(String[] args) throws InterruptedException {
		
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();
		 
		 driver.get("https://www.hyrtutorials.com/p/alertsdemo.html#google_vignette");
		 
		 driver.findElement(By.id("confirmBox")).click();
		 Alert a2 = driver.switchTo().alert();
		 
		 Thread.sleep(3000);
		 //al.accept();
		 a2.dismiss();
		 
	}


}
