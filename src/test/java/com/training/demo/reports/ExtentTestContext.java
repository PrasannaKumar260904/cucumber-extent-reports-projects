package com.training.demo.reports;

import com.aventstack.extentreports.ExtentTest;

public final class ExtentTestContext {
	private ExtentTestContext() {
	}

	private static final ThreadLocal<ExtentTest> TL_TEST = new ThreadLocal<>();

	public static void createTest(String scenarioName) {
		TL_TEST.set(ExtentManager.getExtent().createTest(scenarioName));
	}

	public static ExtentTest getTest() {
		return TL_TEST.get();
	}

	public static void remove() {
		TL_TEST.remove();
	}
}