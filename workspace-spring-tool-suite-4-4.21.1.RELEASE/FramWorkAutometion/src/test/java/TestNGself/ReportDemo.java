package TestNGself;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ReportDemo {

	WebDriver driver;
	ExtentTest test;
	ExtentReports er;
	
	@BeforeClass
	public void Report() {
		er = new ExtentReports(System.getProperty("user.dir")+"/Report.html");
		test = er.startTest("Rahul Shetty Test");
	}
	
	
	@BeforeTest
	public void OpentheBrowser() {
		WebDriverManager.chromedriver().setup();
		
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		test.log(LogStatus.PASS, "URL is correct");
		
	}
	
	@Test
	public void radiobutton() throws InterruptedException {
		driver.findElement(By.id("checkBoxOption1")).click();	
	      Thread.sleep(4000);
			test.log(LogStatus.PASS, "Radio button is Working good");

	}
	@Test
	public void checkbox() {
		driver.findElement(By.xpath("//input[@value='radio1']")).click();
		
	}
	
	@AfterTest
	public void TearDown() {
		driver.close();
		
	}
	@AfterClass
	public void reportFush() {
		er.endTest(test);
		er.flush();
	}
	
	
}
