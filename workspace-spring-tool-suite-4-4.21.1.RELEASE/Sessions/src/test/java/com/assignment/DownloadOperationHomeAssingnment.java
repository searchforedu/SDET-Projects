package com.assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DownloadOperationHomeAssingnment {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get("https://demo.automationtesting.in/FileDownload.html#google_vignette");
		
		JavascriptExecutor exceptiononscrolling = (JavascriptExecutor)driver;
		
		
		WebElement finder = driver.findElement(By.xpath("//div[. = 'Generated PDF File to Download']"));
		 
		
		exceptiononscrolling.executeScript("arguments[0].scrollIntoView();", finder);
		Thread.sleep(2000);
		driver.findElement(By.id("pdfbox")).sendKeys("Masai School");
		Thread.sleep(2000);
		driver.findElement(By.id("createPdf")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Download")).click();
		Thread.sleep(2000);
		driver.close();
	}

}
