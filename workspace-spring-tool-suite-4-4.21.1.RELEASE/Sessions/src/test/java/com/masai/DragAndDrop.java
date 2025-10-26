package com.masai;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDrop {

	/**
	 * @param args
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws InterruptedException {
		
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();
		 
		 driver.get("https://v1.training-support.net/selenium/drag-drop");
		 
		 WebElement ball = driver.findElement(By.id("draggable"));
		 
		 WebElement target = driver.findElement(By.id("droppable"));
		 WebElement target2 = driver.findElement(By.id("dropzone2"));
          
		 Actions act = new Actions(driver); 
		  
		 act.dragAndDrop(ball, target).build().perform();
		 act.dragAndDrop(ball, target2).build().perform();
		 Thread.sleep(4000);
		 driver.close();
	}

}
