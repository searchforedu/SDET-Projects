package com.masai;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class OrangeHRMLogin {

	public static void main(String[] args) throws InterruptedException {
		
         WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  //Thread.sleep(5000);
		  WebElement userName = driver.findElement(By.name("username"));
	      userName.sendKeys("Admin");
	      //Thread.sleep(5000);
		  WebElement password = driver.findElement(By.name("password"));
		  password.sendKeys("admin123");
		 
		 
		 driver.findElement(By.xpath("//button[@type='submit']")).click();
		 

	}

}
