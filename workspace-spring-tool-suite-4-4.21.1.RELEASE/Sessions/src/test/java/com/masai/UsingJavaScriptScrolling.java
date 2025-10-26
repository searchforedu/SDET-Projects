package com.masai;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UsingJavaScriptScrolling {

	public static void main(String[] args) throws InterruptedException {
            WebDriverManager.chromedriver().setup();
		
		   WebDriver driver = new ChromeDriver();  //MI rohit = new Players();
		
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		
		//JavsScriptExecutor -- Interface
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		Thread.sleep(5000);
		//WebElement mouse_hover = driver.findElement(By.id("mousehover"));
		
		//js.executeScript("arguments[0].scrollIntoView();", mouse_hover );

		js.executeScript("window.scrollBy(0, 1000);");
	}

}
