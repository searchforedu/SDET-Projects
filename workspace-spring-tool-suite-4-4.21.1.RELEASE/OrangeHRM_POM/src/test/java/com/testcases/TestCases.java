package com.testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.page.Login;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {

	   WebDriver driver;
	   Login login;
	@BeforeMethod
	public void setup() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    Thread.sleep(2000);
	    login = new Login(driver);
	}
	@Test
	public void test1() throws InterruptedException {
		login.input_username();
		Thread.sleep(2000);
		login.input_password();
		Thread.sleep(2000);
		login.Submit();
		Thread.sleep(2000);
		
	}
	@AfterTest
	public void tearDown() {
		driver.close();
	}
}
