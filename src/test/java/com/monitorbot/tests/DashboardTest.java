package com.monitorbot.tests;

import com.monitorbot.dashboard.MonitorDashboard;
import com.monitorbot.utils.ReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

    @Test(description = "Dashboard pass rate calculation")
    public void testPassRateCalculation() {
        ReportManager.createTest("Pass Rate Calculation");
        MonitorDashboard d = new MonitorDashboard();
        d.recordResult(true,  120);
        d.recordResult(true,  95);
        d.recordResult(false, 300);
        d.recordResult(true,  110);
        Assert.assertEquals(d.getPassRate(), 75.0, 0.01);
        ReportManager.getTest().pass("Pass rate calculated correctly: 75%");
    }

    @Test(description = "Dashboard avg latency tracking")
    public void testAvgLatencyTracking() {
        ReportManager.createTest("Avg Latency Tracking");
        MonitorDashboard d = new MonitorDashboard();
        d.recordResult(true, 100);
        d.recordResult(true, 200);
        d.recordResult(true, 300);
        Assert.assertEquals(d.getAvgLatency(), 200.0, 0.01);
        ReportManager.getTest().pass("Average latency: 200ms");
    }

    @Test(description = "Dashboard failure logging")
    public void testFailureLogging() {
        ReportManager.createTest("Failure Logging");
        MonitorDashboard d = new MonitorDashboard();
        d.recordResult(false, 500);
        d.logFailure("testLogin", "Element not found");
        Assert.assertEquals(d.getPassRate(), 0.0, 0.01);
        ReportManager.getTest().pass("Failure logged correctly");
    }
}
