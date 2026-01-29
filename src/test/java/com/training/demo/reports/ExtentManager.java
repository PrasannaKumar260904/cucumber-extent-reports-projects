package com.training.demo.reports;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentManager {

    private ExtentManager() {}

    private static ExtentReports extent;

    private static String reportPath;

    public synchronized static ExtentReports getExtent() {

        if (extent == null) {

            String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            reportPath = "target/extent/ExtentReport_" + ts + ".html";

            new File("target/extent").mkdirs();

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

            spark.config().setDocumentTitle("Cucumber + TestNG Automation");

            spark.config().setReportName("Execution Report");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("OS", System.getProperty("os.name"));

            extent.setSystemInfo("Java", System.getProperty("java.version"));

        }

        return extent;

    }

    public static String getReportPath() {

        return reportPath;

    }

}
 