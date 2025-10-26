package khanAcademyTestScenarios;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import KhanAcademyCapabilities.KhanAcademyCapablity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;

public class KhanAcademyScenario extends KhanAcademyCapablity {
	AndroidDriver<AndroidElement> driver;

	@BeforeTest
	public void beforetest() throws IOException, InterruptedException {
		
		service = startServer();
		driver = capabilties(deviceName, platformName, appPackege, appActivity);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}
	@Test
	public void test1() throws InterruptedException {
		Thread.sleep(10000);
		System.out.println("Khan Academy Opended");
		service.stop();
	}
}
