package com.parallelTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Day5AfternoonDataDriven {

	WebDriver driver;

	@BeforeTest
	public void browsersetup() {
		WebDriverManager.chromedriver().setup();
	    driver = new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://www.facebook.com/");
	    driver.manage().window().maximize();

		
	}
	@Test
	public void login() throws EncryptedDocumentException, IOException, InterruptedException {
		
		FileInputStream file = new FileInputStream("D:\\Autometion\\FacebookData1.xlsx");
		
	   Workbook workbook = WorkbookFactory.create(file);
	   String username1 = workbook.getSheet("Sheet1").getRow(3).getCell(0).getStringCellValue();
	   String password1 = workbook.getSheet("Sheet1").getRow(3).getCell(1).getStringCellValue();
	   
	   driver.findElement(By.id("email")).sendKeys(username1);
	   Thread.sleep(2000);
	   driver.findElement(By.id("pass")).sendKeys(password1);
	   Thread.sleep(2000);
	   driver.findElement(By.name("login")).click();
	   Thread.sleep(2000);
		
		
		
	}
	@AfterTest
	public void tearDown() throws InterruptedException {
		Thread.sleep(2000);
		driver.close();
		
	}
	
}
