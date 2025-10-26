package com.masai;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UploadDemo {


	public static void main(String[] args) throws InterruptedException {
		
         WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 driver.get("https://demo.guru99.com/test/upload/");
		 Thread.sleep(2000);
		 driver.findElement(By.id("uploadfile_0")).sendKeys("C:\\Users\\kumar\\OneDrive\\Pictures\\Screenshots\\Screenshot (1).png");
		 Thread.sleep(2000);
		 driver.findElement(By.id("terms")).click();
	     Thread.sleep(2000);
	     driver.findElement(By.id("submitbutton")).click();
	}
}
