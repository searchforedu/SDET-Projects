package runner1;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions
(
	features = {"C:\\Users\\kumar\\Documents\\workspace-spring-tool-suite-4-4.21.1.RELEASE\\BDDCucumber\\src\\test\\resources\\Form1\\Form1.feature"},
     glue = ("stepdefinition1")
)

public class RunnerClass{
 
}
