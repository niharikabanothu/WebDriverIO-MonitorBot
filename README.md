# WebDriverIO-MonitorBot

Cross-browser test automation framework using **Java**, **WebDriverIO**, **RestAssured**, and **Maven** with a built-in monitoring dashboard tracking pass rate, response latency, and failure trends.

## Setup

```bash
mvn clean install -DskipTests
```

## Run Tests

```bash
# All tests
mvn test

# Specific browser
mvn test -Dbrowser=firefox

# Headless
mvn test -Dheadless=true
```

## Reports

After a run, open `reports/ExtentReport.html` in your browser.

## Project Structure

```
WebDriverIO-MonitorBot/
├── src/test/java/com/monitorbot/
│   ├── tests/
│   │   ├── BaseTest.java
│   │   ├── LoginTest.java       # UI tests - positive/negative/boundary
│   │   ├── ApiTest.java         # REST API tests with 95%+ assertion coverage
│   │   └── DashboardTest.java   # Monitor dashboard unit tests
│   ├── pages/
│   │   ├── BasePage.java
│   │   ├── LoginPage.java
│   │   └── DashboardPage.java
│   ├── api/
│   │   └── ApiClient.java       # RestAssured wrapper
│   ├── dashboard/
│   │   └── MonitorDashboard.java # Pass rate, latency, failure tracking
│   └── utils/
│       ├── DriverManager.java
│       ├── ReportManager.java
│       └── ConfigReader.java
├── src/test/resources/
│   └── config.properties
├── testng.xml
└── pom.xml
```

## CI/CD

GitHub Actions runs tests on Chrome and Firefox on every push and PR.
