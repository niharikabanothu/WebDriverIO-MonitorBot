package com.monitorbot.dashboard;

import java.time.LocalDateTime;
import java.util.*;

public class MonitorDashboard {
    private int totalRuns = 0, totalPassed = 0, totalFailed = 0;
    private final List<Long> latencies   = new ArrayList<>();
    private final List<String> failureLog = new ArrayList<>();

    public void recordResult(boolean passed, long latencyMs) {
        totalRuns++;
        if (passed) totalPassed++; else totalFailed++;
        latencies.add(latencyMs);
    }

    public void logFailure(String testName, String reason) {
        failureLog.add(String.format("[%s] FAILED: %s — %s", LocalDateTime.now(), testName, reason));
    }

    public double getPassRate()   { return totalRuns == 0 ? 0 : (totalPassed * 100.0) / totalRuns; }
    public double getAvgLatency() { return latencies.stream().mapToLong(Long::longValue).average().orElse(0); }

    public void printSummary() {
        System.out.println("====== Monitor Dashboard ======");
        System.out.printf("Total Runs  : %d%n", totalRuns);
        System.out.printf("Pass Rate   : %.1f%%%n", getPassRate());
        System.out.printf("Avg Latency : %.1f ms%n", getAvgLatency());
        System.out.printf("Failures    : %d%n", totalFailed);
        failureLog.forEach(System.out::println);
        System.out.println("================================");
    }
}
