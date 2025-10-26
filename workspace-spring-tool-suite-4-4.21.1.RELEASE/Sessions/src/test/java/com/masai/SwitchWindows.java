package com.masai;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SwitchWindows {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	   
	
	      driver.get("https://the-internet.herokuapp.com/login");
	
	      driver.findElement(By.linkText("Elemental Selenium")).click();
	     
	     String parentid = driver.getWindowHandle();
	    
	     Set<String> allids = driver.getWindowHandles();
	    
	     String expected_title= "Home | Elemental Selenium";
	     
	     for (String id : allids)
	     {
	    	 driver.switchTo().window(id);
	    
	     if(driver.getTitle().equals(expected_title))
	     {
	    	break;
	     }
	    
	     }
		    Thread.sleep(3000);
	     
	     driver.findElement(By.linkText("Tips")).click();
	     Thread.sleep(3000);
	     driver.switchTo().window(parentid);
	     Thread.sleep(3000);
	     driver.findElement(By.id("username")).sendKeys("Hero");
	     Thread.sleep(3000);
	     driver.findElement(By.id("password")).sendKeys("Hero@123");
	     

	     
		

	}

}
