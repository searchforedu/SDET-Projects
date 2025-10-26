package com.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
	       WebDriver driver;
	       
	public Login(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//input[@name='username']")
	private WebElement username;
	@FindBy(xpath = "//input[@type='password']")
	private WebElement  password;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement submit;
	
	
	public void input_username() {
		this.username.sendKeys("Admin");
		
	}
	public void input_password() {
		this.password.sendKeys("admin123");
		
	}
	public void Submit() {
		this.submit.click();
	}

}
