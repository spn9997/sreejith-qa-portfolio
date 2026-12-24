package com.sreejith.qa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/** TestNG runner for the Cucumber suite. Run with: mvn test */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.sreejith.qa.steps",
        plugin = {"pretty", "html:target/cucumber-report.html", "json:target/cucumber.json"},
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
