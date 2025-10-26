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

public class Day5DetaDriven {

	
	WebDriver driver;
    @BeforeTest(alwaysRun = true)	
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
    }
	@Test
	public void login() throws EncryptedDocumentException, IOException, InterruptedException {
		// to fetch the data from excel
		// Step 1 -  use Fileinputstream to access excel file and give a path
		
		FileInputStream file = new FileInputStream("D:\\Autometion\\FacebookData.xlsx");
		
		//Step2 - use workbookfactory(comming from apache Poi
		Workbook workbook = WorkbookFactory.create(file);
		String username1 = workbook.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		String password1 = workbook.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		
		//since we are done with reading of date, now let us send this into web element
		
		driver.findElement(By.id("email")).sendKeys(username1);
		Thread.sleep(2000);
		driver.findElement(By.id("pass")).sendKeys(password1);
		Thread.sleep(2000);

		driver.findElement(By.name("login")).click();
		Thread.sleep(2000);
		
	}
	@AfterTest(alwaysRun=true)
	public void teardown() {
		driver.close();
		
	}
}
