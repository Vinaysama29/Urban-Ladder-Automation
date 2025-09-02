package com.urbanladder.TestRunner;

import org.testng.annotations.AfterSuite;

import com.urbanladder.utils.AllureOpener;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
 
@CucumberOptions(
    features = { "src/test/resources/features"  // Path to your .feature files
    },
   glue = { "com.urbanladder.stepdefinitions", "com.urbanladder.Hooks" }, // Package with step definitions
		   plugin = {
			        "pretty",
			        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
			        "html:target/cucumber-reports.html",
			        "json:target/cucumber.json",
			        "rerun:target/failed_scenarios.txt"
			    },
    monochrome = false
)
public class TestRunner extends AbstractTestNGCucumberTests {
	@AfterSuite
	public void afterSuite()
	{
		AllureOpener.openAllureReport();
	}
}