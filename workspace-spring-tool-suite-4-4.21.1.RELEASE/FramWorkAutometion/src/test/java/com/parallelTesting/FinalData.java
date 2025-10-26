package com.parallelTesting;

import java.io.IOException;


import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FinalData {
	WebDriver driver;
@BeforeMethod(alwaysRun= true)
public void setup() throws InterruptedException {
	
	WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("https://www.facebook.com/");
    Thread.sleep(4000);
	
  }
@DataProvider(name ="getdata")
public Object [][] getdata() throws EncryptedDocumentException, IOException {
	//In this method, we have to call generateFromExcelshhet()and we will store it in a variable
	// So lets create  an Object  to access non static method
	
	DataFetch df = new DataFetch();
	Object[][] data = df.getdatafromExcelsheet();
	return data;
  }
@Test(dataProvider = "getdata")
public void login(String uname, String pass) throws InterruptedException 
   {
	WebElement username = driver.findElement(By.id("email"));
	WebElement password = driver.findElement(By.id("pass"));
	
	username.sendKeys(uname);
	Thread.sleep(4000);
	password.sendKeys(pass);
	Thread.sleep(4000);
	
	
  }
@AfterMethod(alwaysRun=true)
public void teardown() {
	driver.close();
	
}


}	

