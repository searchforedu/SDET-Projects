package com.objectRealated;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchOnGoogle {
       WebDriver driver;
       
	public SearchOnGoogle(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}
	By searchbox = By.xpath("//textarea[@class='gLFyf']");
	
	public void searchGoogle(String searchinput) {
		// TODO Auto-generated method stub
		driver.findElement(searchbox).sendKeys(searchinput);
	}
}
