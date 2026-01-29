package com.training.demo.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

    features = "src/test/resources/features",

    glue = {"com.training.demo.steps", "com.training.demo.hooks"},

    plugin = {

        "pretty",

        "html:target/cucumber/cucumber.html",

        "json:target/cucumber/cucumber.json",

        "rerun:target/rerun.txt"

    },

    monochrome = true,

    tags = "@smoke or @negative or @rerun_demo" // Default: passing scenarios for normal training

)

public class RunCucumberTest extends AbstractTestNGCucumberTests {

}
 