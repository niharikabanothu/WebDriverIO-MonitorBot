package com.monitorbot.tests;

import com.monitorbot.dashboard.MonitorDashboard;
import com.monitorbot.utils.*;
import org.testng.annotations.*;

public class BaseTest {
    protected static final MonitorDashboard dashboard = new MonitorDashboard();

    @BeforeSuite
    public void initSuite() {
        ReportManager.initReport();
    }

    @BeforeMethod
    public void setUp() {
        DriverManager.initDriver(ConfigReader.getBrowser(), ConfigReader.isHeadless());
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @AfterSuite
    public void tearDownSuite() {
        dashboard.printSummary();
        ReportManager.flushReport();
    }
}
