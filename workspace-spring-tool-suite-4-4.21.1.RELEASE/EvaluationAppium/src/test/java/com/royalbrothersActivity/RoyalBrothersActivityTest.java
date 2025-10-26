package com.royalbrothersActivity;

import java.net.MalformedURLException;
import java.util.concurrent.TimeUnit;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.royalbrothers.CapabilityClassForRoyalBrothers;

import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;

public class RoyalBrothersActivityTest extends CapabilityClassForRoyalBrothers{
	
		AndroidDriver<AndroidElement> driver;
		
		@BeforeTest
		public void bt() throws MalformedURLException {
			
		 driver = capabilties();
		 driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		 
		}
		@Test
		public void ClickOnSkip() throws InterruptedException {
			System.out.println("App is opend");
			//driver.findElement(MobileBy.xpath("//*[@text ='SKIP']")).click(); 
			//text
			//Select City
			//Thread.sleep(10000);
			//driver.findElements(MobileBy.xpath("//*[text = 'Select City']")).get(4).click();
			Thread.sleep(10000);
			driver.findElement(MobileBy.className("android.widget.ImageView")).click();
			Thread.sleep(2000);
			driver.findElement(MobileBy.xpath("//*[@text = '7 DAYS']")).click();
			Thread.sleep(2000);
			//textBOOK NOW
			
			driver.findElement(MobileBy.xpath("//*[@text = 'BOOK NOW']")).click();
			Thread.sleep(2000);
			
			//driver.findElement(MobileBy.xpath("//*[@text = 'Date']")).sendKeys("");
			//Thread.sleep(2000);
			//driver.findElement(MobileBy.in)
			
			
		}

}
