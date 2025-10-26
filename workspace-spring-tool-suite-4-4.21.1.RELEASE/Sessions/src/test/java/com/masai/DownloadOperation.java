package com.masai;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DownloadOperation {

	
		public static void main(String[] args) throws InterruptedException {
			 WebDriverManager.chromedriver().setup();
			 WebDriver driver = new ChromeDriver();
			
			 driver.manage().window().maximize();
			 JavascriptExecutor exeptiononscrolling = (JavascriptExecutor)driver;
			 
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			 
			 driver.get("https://demo.automationtesting.in/FileDownload.html#google_vignette");
			 
			 
			 
			 
			 WebElement download = driver.findElement(By.linkText("Download"));
			 
			 
			 exeptiononscrolling.executeScript("arguments[0].scrollIntoView();", download);
				
			 driver.findElement(By.linkText("Download")).click();
			 Thread.sleep(2000);
			 driver.findElement(By.id("textbox")).sendKeys("Masai school");
			 Thread.sleep(2000);
			 driver.findElement(By.id("createTxt")).click();
			 Thread.sleep(2000);
			 driver.findElement(By.id("link-to-download")).click();
	}

}
