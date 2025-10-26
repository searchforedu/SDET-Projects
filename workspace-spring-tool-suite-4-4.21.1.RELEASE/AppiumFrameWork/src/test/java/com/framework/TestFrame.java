package com.framework;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.Frame.Capabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;

public class TestFrame extends Capabilities {
	AndroidDriver<AndroidElement> driver;

	@BeforeTest
	public void beforetest() throws IOException, InterruptedException {
		
		service = startServer();
		driver = capabilties(deviceName, platformName, appPackege, appActivity);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}
	@Test
	public void test1() {
		System.out.println("Api demo Opened");
		service.stop();
	}
}
