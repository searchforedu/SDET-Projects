package com.opencart_Runner_class_Cucmber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions

(
features = {"C:\\Users\\kumar\\Documents\\workspace-spring-tool-suite-4-4.21.1.RELEASE\\Opencart_Project_revision_class_By_Siva_Sir\\src\\test\\resources\\opencart_User_Registration_by_BDD\\registration.feature"},
glue = ("com.opencart_Step_Defination_Or_TestcaseBDD")
)

public class TestRunner extends AbstractTestNGCucumberTests{

}
