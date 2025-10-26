package com.pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Page_Object {

	WebDriver driver;
	
	public Page_Object(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "search")
	private WebElement searchField;
	@FindBy(xpath = "//*[@type='submit']")
	private WebElement searchBtn;
	
	
	public WebElement SearchField() {
		return searchField;
	}
	public void SearchBtn() {
		this.searchBtn.click();
	}
}
