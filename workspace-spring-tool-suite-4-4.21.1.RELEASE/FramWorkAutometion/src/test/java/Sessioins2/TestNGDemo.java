package Sessioins2;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNGDemo {
	
		WebDriver driver;
		@BeforeTest
	    public void setup() throws InterruptedException {
	    	
	    	WebDriverManager.chromedriver().setup();
	    	driver = new ChromeDriver();
	    	
	    	driver.manage().window().maximize();
	    	
			driver.get("https://the-internet.herokuapp.com/login");
			Thread.sleep(2000);
	   }
	    @Test
		public void username() throws InterruptedException {
	    	Thread.sleep(2000);
			driver.findElement(By.id("username")).sendKeys("Hariom@4123");
			
			
			
		}
	    @Test(dependsOnMethods="username")
		public void password() throws InterruptedException {
			driver.findElement(By.id("password")).sendKeys("Hari1432@");
			Thread.sleep(2000);
			//driver.findElement(By.xpath("//button[@type='submit']")).click();
			//Thread.sleep(2000);
		}
		@AfterTest
		public void teardown() throws InterruptedException {
			
			driver.close();
		}
		
		
	}


