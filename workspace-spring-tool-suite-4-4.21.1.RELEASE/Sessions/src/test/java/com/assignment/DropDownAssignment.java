package com.assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownAssignment {

	public static void main(String[] args) throws InterruptedException {
		
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		 
		 driver.get("https://testautomationpractice.blogspot.com/");
		 driver.manage().window().maximize();
		 
		 WebElement clickBox = driver.findElement(By.xpath("(//input[@id='male'])[1]"));
		 clickBox.click();
		 
		 Thread.sleep(2000);
		 driver.findElement(By.id("female")).click();
		 
		 WebElement dropDown = driver.findElement(By.id("country"));
		 
		 Select s = new Select(dropDown);
		 
		 /*
		 //Select By index
		 s.selectByIndex(1);
		 Thread.sleep(2000);
		 s.selectByIndex(2);
		 Thread.sleep(2000);
		 s.selectByIndex(3);
		 Thread.sleep(2000);
		 s.selectByIndex(4);
		 Thread.sleep(2000);
		 s.selectByIndex(5);
		 Thread.sleep(2000);
		 s.selectByIndex(6);
		 Thread.sleep(2000);
		 s.selectByIndex(7);
		 Thread.sleep(2000);
		 s.selectByIndex(8);
		 Thread.sleep(2000);
		 s.selectByIndex(9);
		 Thread.sleep(2000);
		 */
		 /*
		 //Select By Value
		 s.selectByValue("usa");
		 Thread.sleep(2000);
		 s.selectByValue("canada");
		 Thread.sleep(2000);
		 s.selectByValue("uk");
		 Thread.sleep(2000);
		 s.selectByValue("germany");
		 Thread.sleep(2000);
		 s.selectByValue("france");
		 Thread.sleep(2000);
		 s.selectByValue("australia");
		 Thread.sleep(2000);
		 s.selectByValue("japan");
		 Thread.sleep(2000);
		 s.selectByValue("china");
		 Thread.sleep(2000);
		 s.selectByValue("brazil");
		 Thread.sleep(2000);
		 s.selectByValue("india");
		 */
		 
		 // Select By Visible text.
		 s.selectByVisibleText("United States");
		 Thread.sleep(2000);
		 s.selectByVisibleText("Canada");
		 Thread.sleep(2000);
		 s.selectByVisibleText("United Kingdom");
		 Thread.sleep(2000);
		 s.selectByVisibleText("Germany");
		 Thread.sleep(2000);
		 s.selectByVisibleText("France");
		 Thread.sleep(2000);
		 s.selectByVisibleText("Australia");
		 Thread.sleep(2000);
		 s.selectByVisibleText("Japan");
		 Thread.sleep(2000);
		 s.selectByVisibleText("China");
		 Thread.sleep(2000);
		 s.selectByVisibleText("Brazil");
		 Thread.sleep(2000);
		 s.selectByVisibleText("India");
		 
		 
		 
		 
	}

}
