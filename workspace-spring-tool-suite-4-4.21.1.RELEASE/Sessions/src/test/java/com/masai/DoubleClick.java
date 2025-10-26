package com.masai;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();

		 driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		 
		 WebElement DoubleClick = driver.findElement(By.xpath("//*[.='Double-Click Me To See Alert']"));
		 Thread.sleep(2000);
		 
		 Actions act = new Actions(driver);
			
		act.doubleClick(DoubleClick).build().perform();
		Thread.sleep(2000);
	

	}

}
