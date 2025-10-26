package TestNGself;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UsingTestNGInFirefox {
	WebDriver driver;
	
	@BeforeTest
	public void setup() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		
		 driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://the-internet.herokuapp.com/login");
		Thread.sleep(2000);
	}
	@Test
	public void username() throws InterruptedException
	{
		driver.findElement(By.id("username")).sendKeys("Hariom1432");
		Thread.sleep(2000);
		
	}
	@Test(dependsOnMethods="username")
	public void password() throws InterruptedException {
		driver.findElement(By.id("password")).sendKeys("Hariom1432@");
		Thread.sleep(2000);
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
//		Thread.sleep(2000);
	}
	@AfterTest
	public void teardown()
	{
		driver.close();
	}
}


