package com.training.demo.hooks;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.training.demo.driver.DriverFactory;
import com.training.demo.reports.ExtentLogger;
import com.training.demo.reports.ExtentManager;
import com.training.demo.reports.ExtentTestContext;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	@Before
	public void beforeScenario(Scenario scenario) {
		// Initializes the browser using ThreadLocal for parallel execution
		DriverFactory.initDriver();
		// Creates a new entry in the Extent Report for the current scenario
		ExtentTestContext.createTest(scenario.getName());
		ExtentLogger.info("Scenario started: " + scenario.getName());
	}

	@After
	public void afterScenario(Scenario scenario) {
		try {
			if (scenario.isFailed()) {
				// Captures a Base64 screenshot if the test fails
				String b64 = DriverFactory.getScreenshotBase64();
				ExtentLogger.fail("Scenario FAILED");
				if (b64 != null) {
					// Attaches the screenshot directly to the failure log in the report
					ExtentTestContext.getTest().fail("Screenshot on failure",
							MediaEntityBuilder.createScreenCaptureFromBase64String(b64).build());
				}
			} else {
				ExtentLogger.pass("Scenario PASSED");
			}
		} finally {
			// Ensures the browser is closed and the ThreadLocal memory is cleared
			DriverFactory.quitDriver();
			ExtentTestContext.remove();
		}
	}

	@AfterAll
	public static void afterAll() {
		// Finalizes the entire report and saves it to the disk
		ExtentManager.getExtent().flush();
		System.out.println("\n Extent report generated at: " + ExtentManager.getReportPath());
	}
}