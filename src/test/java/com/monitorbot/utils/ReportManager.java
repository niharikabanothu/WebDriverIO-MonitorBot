package com.monitorbot.utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportManager {
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    public static void initReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
        spark.config().setReportName("WebDriverIO-MonitorBot Report");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    public static ExtentTest createTest(String name) {
        ExtentTest test = extent.createTest(name);
        testThread.set(test);
        return test;
    }

    public static ExtentTest getTest() { return testThread.get(); }
    public static void flushReport()   { if (extent != null) extent.flush(); }
}
