package com.framework;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.desired_capabilities.APP_Desired_Capabilities;

import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;

public class Test_Cases_OR_Scenarios extends APP_Desired_Capabilities  {
 
	AndroidDriver<AndroidElement> driver;
	
	@BeforeTest
	public void BeforeTest() throws IOException, InterruptedException {
		service = startServer();
		driver = capabilties(deviceName, platformName, appPackege, appActivity);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	}
	@Test
	public void testcase_1() throws InterruptedException {
		System.out.println("Hii i am your amulator");
		driver.findElement(MobileBy.AccessibilityId("Accessibility")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		service.stop();
	}
	
}
