package com.Smitchcare;

	import java.net.MalformedURLException;
	import java.util.concurrent.TimeUnit;

import org.openqa.selenium.interactions.SendKeysAction;
import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;

	
	import com.smitchcare.SmitchCareCompativility;

	import io.appium.java_client.MobileBy;
	import io.appium.java_client.android.AndroidDriver;
	import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

	public class SmitchScenario  extends SmitchCareCompativility {
		AndroidDriver<AndroidElement> driver;
		
		@BeforeTest
		public void bt() throws MalformedURLException {
			
		 driver = capabilties();
		 driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		 
		}
		@Test(enabled = true, priority = 0)
		public void test1() throws InterruptedException {
			System.out.println("Smitch care aap opened");
		}
		@Test(enabled = true, priority = 1)
		public void login() throws InterruptedException {
			driver.findElement(MobileBy.id("com.mysmitch.care:id/txtLogin")).click();
			driver.findElement(MobileBy.id("com.mysmitch.care:id/start_button")).click();
			driver.findElement(MobileBy.id("com.mysmitch.care:id/edt_name")).sendKeys("Hariom");
			Thread.sleep(2000);
			driver.pressKey(new KeyEvent(AndroidKey.ENTER));
			Thread.sleep(2000);
			driver.findElement(MobileBy.id("com.mysmitch.care:id/btnContinue")).click();
			//com.mysmitch.care:id/btnContinue
			//	
			//com.mysmitch.care:id/tvMale
			driver.findElement(MobileBy.id("com.mysmitch.care:id/tvMale")).click();
			
			driver.findElement(MobileBy.id("com.mysmitch.care:id/btnNext")).click();
		}
}
