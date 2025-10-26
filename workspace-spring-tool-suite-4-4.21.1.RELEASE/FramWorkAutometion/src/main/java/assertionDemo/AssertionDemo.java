package assertionDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AssertionDemo {
   
	@Test
	public void OpenBrowser() {
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//String expected_title = "Practice Page";
	    //String actual_title = "Practice Page";
		//---------------------------------------------------------------
		//Hard assertion
		
		//Assert.assertEquals(expected_title, actual_title);
		//driver.findElement(By.id("checkBoxOption1")).click();
//--------------------------------------------------------------------
		//Hard assertion
		/*
		String expected_title = "Practice Pag";
	    String actual_title = "Practice Page";
	
		Assert.assertEquals(expected_title, actual_title);
		driver.findElement(By.id("checkBoxOption1")).click();
	    
//---------------------------------------------------------------
		// soft assertio
		/*
		String expected_title = "Practice Page";
		String actual_title = "Practice Page";
		SoftAssert ass = new SoftAssert();
		//ass.assertEquals(expected_title, actual_title);
		//driver.findElement(By.id("checkBoxOption1")).click();
//-------------------------------------------------------------------------------
		
		ass.assertEquals(expected_title, actual_title);
		driver.findElement(By.id("checkBoxOption1")).click();
		ass.assertAll();*/
//----------------------------------------------------------------------------------		
		/*
		String expected_title = "Practice Pag";
		String actual_title = "Practice Page";
		SoftAssert ass = new SoftAssert();
		ass.assertEquals(expected_title, actual_title);
		driver.findElement(By.id("checkBoxOption1")).click();
		*/
//--------------------------------------------------------------------------------------
		String expected_title = "Practice Pag";
		String actual_title = "Practice Page";
		SoftAssert ass = new SoftAssert();
		ass.assertEquals(expected_title, actual_title);
	    WebElement check = driver.findElement(By.id("checkBoxOption1"));
		check.click();
		ass.assertTrue(check.isSelected());
		System.out.println(check.isSelected());
		
		ass.assertTrue(check.isDisplayed());
		System.out.println(check.isDisplayed());
		
		ass.assertTrue(check.isEnabled());
		System.out.println(check.isDisplayed());
		
		
		ass.assertAll();
		
		driver.close();
	}
}
