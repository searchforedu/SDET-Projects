package com.assignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ConformBoxOperations {
	public static void main(String[] args) throws InterruptedException {
		
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();
		 
		 driver.get("https://testautomationpractice.blogspot.com/");
		 
		 driver.findElement(By.xpath("//button[@onclick='myFunctionConfirm()']")).click();
		 Thread.sleep(2000);
		 Alert al = driver.switchTo().alert();
		// al.accept();
		 al.dismiss();

}
}
