package com.test_Cases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.pageObject.Page_Object;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test_Cases {

	Page_Object page_object;
	WebDriver driver;
	@BeforeMethod
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://magento.softwaretestingboard.com/");
		driver.manage().window().maximize();
		page_object = new Page_Object(driver);
	}
	
	@Test
	public void testCase_1() throws InterruptedException {
		System.out.print("App opened");
		page_object.SearchField().sendKeys("Hello" );
		Thread.sleep(2000);
		page_object.SearchBtn();
		Thread.sleep(2000);
	}
	
	
	@AfterTest
	public void teardown() {
		driver.close();
	}
}
