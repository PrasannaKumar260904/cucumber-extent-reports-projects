package com.training.demo.reports;

public final class ExtentLogger {

    private ExtentLogger() {}

    public static void info(String msg) {

        if (ExtentTestContext.getTest() != null) {

            ExtentTestContext.getTest().info(msg);

        }

    }

    public static void pass(String msg) {

        if (ExtentTestContext.getTest() != null) {

            ExtentTestContext.getTest().pass(msg);

        }

    }

    public static void fail(String msg) {

        if (ExtentTestContext.getTest() != null) {

            ExtentTestContext.getTest().fail(msg);

        }

    }

}
 