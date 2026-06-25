package com.monitorbot.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    private final By passRateWidget    = By.id("pass-rate");
    private final By latencyWidget     = By.id("avg-latency");
    private final By failureTrendChart = By.id("failure-trend");
    private final By totalRunsLabel    = By.id("total-runs");

    public DashboardPage(WebDriver driver) { super(driver); }

    public String getPassRate()     { return getText(passRateWidget); }
    public String getAvgLatency()   { return getText(latencyWidget); }
    public boolean isChartVisible() { return isVisible(failureTrendChart); }
    public String getTotalRuns()    { return getText(totalRunsLabel); }
}
