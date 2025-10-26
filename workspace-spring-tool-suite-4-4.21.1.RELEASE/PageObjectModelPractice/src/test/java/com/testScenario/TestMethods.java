package com.testScenario;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;


import com.objectRealated.SearchOnGoogle;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestMethods {
	
	WebDriver driver;
     @BeforeTest
     public void befroreTest() throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	
	driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://www.google.com/");
	Thread.sleep(2000);
	
}
     
     @Test
     public void searchOption() {
    	 SearchOnGoogle page = new SearchOnGoogle(driver);
    	 page.searchGoogle("amazon");
    	 
     }
     @AfterTest
     public void afterTest() {
    	 driver.close();
     }
}
