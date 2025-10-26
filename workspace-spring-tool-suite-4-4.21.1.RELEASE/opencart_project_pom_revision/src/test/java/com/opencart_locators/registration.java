package com.opencart_locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class registration {
WebDriver driver;
	
	public registration(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath ="//span[text()='My Account']")
	private WebElement clickOnMyaccount;
	@FindBy(linkText = "Register")
	private WebElement navigateToRegister;
	@FindBy(id = "input-firstname")
	private WebElement firstname;
	@FindBy(id = "input-lastname")
	private WebElement lastName;
	@FindBy(id ="input-email")
	private WebElement email;
	@FindBy(id = "input-password")
	private WebElement password;
	@FindBy(id = "input-newsletter-yes")
	private WebElement newsletter_yes;
    @FindBy(id = "input-newsletter-no")
    private WebElement newsletterSubscription_No;
    @FindBy(xpath = "//input[@class='form-check-input'])[3]")
    private WebElement privacyAndSecurity;
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submit;

	public void myaccount() {
		this.clickOnMyaccount.click();
	}
	public void clickOnRegister() {
		this.navigateToRegister.click();
	}
	public void inputFirstName() {
		this.firstname.sendKeys("Harry");
	}
	public void inputLastname() {
		this.lastName.sendKeys("poter");
	}
	public void imputEmail() {
		this.email.sendKeys("harry1423@gmail.com");
	}
	public void inputPassword() {
		this.password.sendKeys("Harry143#");
	}
	public void Click_newsLetter_Yes() {
		this.newsletter_yes.click();
	}
	public void ClickOn_Newsletter_Subscription_No() {
		this.newsletterSubscription_No.click();
	}
	public void Check_PrivacyAndSecurity() {
		this.privacyAndSecurity.click();
	}
	public void Click_On_Submit() {
		this.submit.click();
	}
}


