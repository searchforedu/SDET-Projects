package com.opencart_locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class login {
	WebDriver driver;
	
	public login(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath ="//span[text()='My Account']")
	private WebElement clickOnMyaccount;
	@FindBy(linkText = "Login")
	private WebElement navigateToLogin;
	@FindBy(id = "input-email")
	private WebElement input_Email;
	@FindBy(id = "input-password")
	private WebElement Input_Pass;
	@FindBy(id = "//button[@type='submit']")
	private WebElement ClickOnLogin;


	public void myaccount() {
		this.clickOnMyaccount.click();
	}
	public void clickOnRegister() {
		this.navigateToLogin.click();
	}
	public void Input_Email_ForLogin() {
		this.input_Email.sendKeys("harry1423@gmail.com");
	}
	public void Input_Pass_ForLogin() {
		this.Input_Pass.sendKeys("Harry143#");
	}
	public void Click_On_LoginBtn() {
		this.ClickOnLogin.click();
	}
}
