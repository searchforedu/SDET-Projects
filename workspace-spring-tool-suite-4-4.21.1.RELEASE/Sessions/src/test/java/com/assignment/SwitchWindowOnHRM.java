package com.assignment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SwitchWindowOnHRM {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		  WebElement userName = driver.findElement(By.name("username"));
	      userName.sendKeys("Admin");
	      Thread.sleep(2000);
	   
		   WebElement password = driver.findElement(By.name("password"));
		   password.sendKeys("admin123");
		   Thread.sleep(2000);
		   driver.findElement(By.xpath("//button[@type='submit']")).click();
		   Thread.sleep(2000);
		   
		   driver.findElement(By.xpath("//img[@alt='client brand banner']")).click();
		   Thread.sleep(2000);
		   String ParentId = driver.getWindowHandle();
		   Set<String> allids = driver.getWindowHandles();
		   
		   String expected_title= "Human Resources Management Software | OrangeHRM";
		   
		   for (String id : allids) {
			   {
			    	 driver.switchTo().window(id);
			    
			     if(driver.getTitle().equals(expected_title))
			     {
			    	break;
			     }
			    
			     }
			   driver.findElement(By.linkText("Solutions")).click();
			   
			   
			   Thread.sleep(2000);
			   
			   
		}
		   
		   driver.quit();
	}

}
