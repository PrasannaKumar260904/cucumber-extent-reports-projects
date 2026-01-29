package com.training.demo.runner;
 
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
 
@CucumberOptions(
        features = "@target/rerun.txt",
        glue = {"com.training.demo.steps", "com.training.demo.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-rerun-report.html",
                "json:target/cucumber-rerun-report.json"
        },
        monochrome = true,
        tags = "@rerun_demo"
)
public class RunCucumberFailedTest extends AbstractTestNGCucumberTests {
}
 