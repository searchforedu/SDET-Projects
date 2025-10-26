package com.smitchcare_Compativility;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.Properties;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.remote.AndroidMobileCapabilityType;
import io.appium.java_client.remote.AutomationName;
import io.appium.java_client.remote.MobileCapabilityType;

public class Compability_Setup {
	
	String device_name;
	String platform_name;
	String App_Package;
	String AppActivity;
	
	public void startAmulator() throws IOException, InterruptedException {
		Runtime.getRuntime().exec(System.getProperty("user.dir")+ "\\src\\main\\resources\\Harry.bat");
		Thread.sleep(10000);
	}

	public AndroidDriver<AndroidElement> setCampability(String device_name, String platform_name, String App_Package, String AppActivity) throws IOException, InterruptedException {
		
		FileReader fr = new FileReader(System.getProperty("user.dir")+ "\\src\\main\\java\\Global.properties");
		Properties property = new Properties();
		property.load(fr);
		
		device_name = property.getProperty("device_name");
		platform_name = property.getProperty("platform_name");
		App_Package = property.getProperty("App_Package");
		AppActivity = property.getProperty("AppActivity");
		
		if(device_name.equals("Harry")){
			startAmulator();
			Thread.sleep(5000);
		}
		
		
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability(MobileCapabilityType.DEVICE_NAME, "deviceName");
		dc.setCapability(MobileCapabilityType.PLATFORM_NAME,"PlatformName" );
		dc.setCapability(AndroidMobileCapabilityType.APP_PACKAGE, "");
		dc.setCapability(AndroidMobileCapabilityType.APP_ACTIVITY, "");
		dc.setCapability(MobileCapabilityType.NO_RESET, true);
		dc.setCapability(MobileCapabilityType.AUTOMATION_NAME, AutomationName.ANDROID_UIAUTOMATOR2);
		AndroidDriver<AndroidElement> driver = new AndroidDriver<AndroidElement>(new URL("http://0.0.0.0:4723/wd/hub"),dc);
		return driver;
	}
}
