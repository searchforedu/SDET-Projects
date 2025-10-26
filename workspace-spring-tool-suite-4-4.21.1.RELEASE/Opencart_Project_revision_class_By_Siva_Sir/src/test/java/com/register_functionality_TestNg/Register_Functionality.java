package com.register_functionality_TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import io.github.bonigarcia.wdm.WebDriverManager;

public class Register_Functionality {
	
             WebDriver driver;
	
	@BeforeMethod
	public void BeforeMethod() throws InterruptedException {
		//WebDriverManager.chromedriver().setup();
		//driver = new ChromeDriver();
		WebDriverManager.edgedriver().setup();
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//driver.get("https://demo.opencart.com/");
		driver.get("https://demo.opencart.com/index.php?route=common/home&language=en-gb");
		Thread.sleep(60000);
		
	}
	@Test
	public void check_URL() throws InterruptedException {
		System.out.println("App is opened");
		Thread.sleep(5000);
	}
	@Test
	public void registration() throws InterruptedException {
		//driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("(//i[@class='fa-solid fa-caret-down'])[2]")).click();
		Thread.sleep(10000);
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(10000);
		driver.findElement(By.id("input-firstname")).sendKeys("Harry");
		Thread.sleep(2000);
		driver.findElement(By.id("input-lastname")).sendKeys("Poter");
		Thread.sleep(2000);
		driver.findElement(By.id("input-email")).sendKeys("harry1432@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("input-password")).sendKeys("Harry1432@");
		Thread.sleep(2000);
		
		JavascriptExecutor js = (JavascriptExecutor)driver; 
		Thread.sleep(10000);
		js.executeScript("window.scrollBy(0, 3000)");
		Thread.sleep(5000);
		
		driver.findElement(By.id("input-newsletter-yes")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("(//input[@class='form-check-input'])[3]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
	}
	@Test
	public void login() throws InterruptedException {
		//driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("(//i[@class='fa-solid fa-caret-down'])[2]")).click();
		Thread.sleep(0000);
		driver.findElement(By.linkText("Login")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("input-email")).sendKeys("harry1423@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("input-password")).sendKeys("Harry143#");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
		
	}
	@AfterTest
	public void teardown() {
		driver.close();
	}
}
