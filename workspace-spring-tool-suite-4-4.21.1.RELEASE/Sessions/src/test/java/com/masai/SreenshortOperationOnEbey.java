package com.masai;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SreenshortOperationOnEbey {
	     public static void main(String[] args) throws InterruptedException, IOException {
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://www.ebay.com/sellercenter/selling/how-to-sell");
		 
		 
		 JavascriptExecutor screenshotOnEbeyOperation = (JavascriptExecutor)driver;
		 
		 WebElement ebey3Step = driver.findElement(By.linkText("3 Steps to sell"));
		 
		 screenshotOnEbeyOperation.executeScript("arguments[0].scrollIntoView();", ebey3Step);
	     //Taking screenshot
		 //1. cast driver into take screenshot Interface
		 TakesScreenshot ts = (TakesScreenshot)driver;
		 
	      // Step 2. call getScreenshotAs() and take a screenshot and a store in file   
	     File src = ts.getScreenshotAs(OutputType.FILE);
	     
	       // Step 3. create a file in your local machine
	       
	     File desktop = new File("D:\\Autometion\\Masai.png");
	       // copy file from src to desktop
	     FileUtils.copyFile(src, desktop);
	   }
	     
}
