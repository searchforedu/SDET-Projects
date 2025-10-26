package com.assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownHandling10_0424330 {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromiumdriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.techlistic.com/2020/01/jmeter-tutorial-to-carry-out.html");
		
		WebElement mouseHover = driver.findElement(By.xpath("(//a[@href ='https://www.techlistic.com/p/selenium-tutorials.html'])[3]"));
		
		Actions action = new Actions(driver);
		
		action.moveToElement(mouseHover).build().perform();
		Thread.sleep(4000);
		
		//WebElement bddpython = driver.findElement(By.xpath("(//a[@href ='https://www.techlistic.com/p/bdd-tutorial-with-python-behave.html'])[2]"));
		//bddpython.click();
		List<WebElement> DynamicDropDown = driver.findElements(By.tagName("A"));
		for(WebElement element : DynamicDropDown) {
			if(element.getText().contains("BDD")) {
			element.click();
			break;
			}
			
		}
		
	}

}
