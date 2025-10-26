package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(
		features = {"C:\\Users\\kumar\\Documents\\workspace-spring-tool-suite-4-4.21.1.RELEASE\\CucumberTestNG_LiveClass_Facebook_Login\\src\\test\\resources\\FacebookLogin\\login.feature"},
		glue = ("com.stepdefinition")
		)

public class Runner extends AbstractTestNGCucumberTests {

}
