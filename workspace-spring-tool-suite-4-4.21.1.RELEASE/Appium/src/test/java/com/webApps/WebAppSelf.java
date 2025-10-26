package com.webApps;


	import java.net.MalformedURLException;
	import java.net.URL;
	import org.openqa.selenium.remote.DesiredCapabilities;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;
	import com.google.common.collect.ImmutableMap;
	import io.appium.java_client.android.AndroidDriver;
	import io.appium.java_client.android.AndroidElement;
	import io.appium.java_client.remote.AndroidMobileCapabilityType;
	//import io.appium.java_client.remote.AutomationName;
	import io.appium.java_client.remote.MobileCapabilityType;
	
	public class WebAppSelf {
		AndroidDriver<AndroidElement>driver;
		
		@BeforeTest
		public void capabiliity3() throws MalformedURLException{
			
		DesiredCapabilities dc = new DesiredCapabilities();
		
		dc.setCapability(MobileCapabilityType.DEVICE_NAME, "Hariom");
		dc.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
	    dc.setCapability(MobileCapabilityType.BROWSER_NAME, "Chrome");
		dc.setCapability(AndroidMobileCapabilityType.CHROMEDRIVER_EXECUTABLE, "C:\\Users\\kumar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		dc.setCapability("appium:chromeOptions", ImmutableMap.of("w3c",false));
		
		
		driver = new AndroidDriver<AndroidElement>(new URL("http://0.0.0.0:4723/wd/hub"),dc);
	}
		@Test
		public void test1() {
			driver.get("https://www.google.com");
		}
	}

