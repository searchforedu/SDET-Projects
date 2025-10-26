package com.hybrideapps;

import java.net.MalformedURLException;
import java.util.concurrent.TimeUnit;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.HybrideAppCapabilities.HybrideAppCapabilities;

import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;

public class HybrideApps extends HybrideAppCapabilities {
	AndroidDriver<AndroidElement> driver;
	
	@BeforeTest
	public void bt() throws MalformedURLException {
		
	 driver = capabilties();
	 driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	 
	}
	@Test(enabled = false)
	public void test1() throws InterruptedException {
		System.out.println("GeneralStore open");
	}
	@Test(enabled = true,priority = 0)
	public void SelectCountryOption() throws InterruptedException {
		driver.findElement(MobileBy.id("com.androidsample.generalstore:id/spinnerCountry")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.AndroidUIAutomator("UiSelector().text(\"Algeria\")")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.id("com.androidsample.generalstore:id/nameField")).sendKeys("Harry");
		Thread.sleep(2000);
		driver.findElement(MobileBy.id("com.androidsample.generalstore:id/radioMale")).click();
		Thread.sleep(2000);
		driver.findElement(MobileBy.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		Thread.sleep(2000);
	}
	/*
	@Test(enabled = true,priority = 1)
	public void SelectCountry() throws InterruptedException {
		driver.findElement(MobileBy.AndroidUIAutomator("UiSelector().text(\"Algeria\")")).click();
		Thread.sleep(2000);
	}
	@Test(enabled = true, priority = 2)
	public void EnterName() throws InterruptedException {
		driver.findElement(MobileBy.id("com.androidsample.generalstore:id/nameField")).sendKeys("Harry");
		Thread.sleep(2000);
	}
	@Test(enabled = true, priority = 3)
	public void Gender() throws InterruptedException {
		driver.findElement(MobileBy.id("com.androidsample.generalstore:id/radioMale")).click();
		Thread.sleep(2000);
	}
	@Test(enabled = true, priority = 4)
		public void LetsShop() throws InterruptedException {
			driver.findElement(MobileBy.id("com.androidsample.generalstore:id/btnLetsShop")).click();
			Thread.sleep(2000);
	}*/
	
	@Test(enabled = true,priority = 1)
	public void AddToCart() throws InterruptedException {
		driver.findElements(MobileBy.xpath("//*[@text ='ADD TO CART']")).get(0).click();
		//driver.findElements(MobileBy.AndroidUIAutomator("UiSelector().text(\"ADD TO CART\")")).get(0).click();
		Thread.sleep(2000);
		driver.findElements(MobileBy.AndroidUIAutomator("UiSelector().text(\"ADD TO CART\")")).get(0).click();
		Thread.sleep(2000);
		driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Converse All Star\"))").click();
		//driver.findElements(MobileBy.xpath("//*[@text ='ADD TO CART']")).get(1).click();
		driver.findElement(MobileBy.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		
		String price1 = driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"$160.97\"))").getText();
        //System.out.println("Air Jordan 4 Retro price : "+price1);
        String product1 = price1.substring(1);
        System.out.println("Air Jordan 4 Retro price : "+product1);

        String price2 = driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"$120.0\"))").getText();
        //System.out.println("Air Jordan 1 Mid SE price : "+price2);
        String product2 = price2.substring(1);
        System.out.println("Air Jordan 1 Mid SE price : "+product2);

        String price3 = driver.findElementByAndroidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"$ 280.97\"))").getText();
        //System.out.println("Total price of the products : "+price3);
        String totalProductPrice = price3.substring(1);
        System.out.println("Total price of the products : "+totalProductPrice);
        
        Double firstProduct = Double.parseDouble(product1);
        Double secondProduct = Double.parseDouble(product2);
        Double total = Double.parseDouble(totalProductPrice);
        
        Double num = firstProduct + secondProduct;
         if(num.equals(total)) {
        	 System.out.println("Cost Matched");
         }else {
        	 System.out.println("Cost Not Mached");
         }
         driver.findElement(MobileBy.xpath("//*[@text ='Send me e-mails on discounts related to selected products in future']")).click();

 		 driver.findElement(MobileBy.id("com.androidsample.generalstore:id/btnProceed")).click();

	}
	

}
