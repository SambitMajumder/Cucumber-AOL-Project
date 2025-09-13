package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "./Features", glue = "stepDefinition" ,plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}, monochrome = true, dryRun = false)
public class TestRunner extends AbstractTestNGCucumberTests {

}
