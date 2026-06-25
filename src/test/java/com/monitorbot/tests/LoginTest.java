package com.monitorbot.tests;

import com.monitorbot.pages.LoginPage;
import com.monitorbot.utils.*;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTest extends BaseTest {

    @Test(description = "Valid login - positive scenario")
    public void testValidLogin() {
        long start = System.currentTimeMillis();
        ReportManager.createTest("Valid Login");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.open();
        loginPage.login("valid_user", "ValidPass123!");
        boolean passed = loginPage.isLoggedIn();
        dashboard.recordResult(passed, System.currentTimeMillis() - start);
        Assert.assertTrue(passed, "User should be logged in");
        ReportManager.getTest().pass("Login successful");
    }

    @Test(description = "Invalid credentials - negative scenario")
    public void testInvalidLogin() {
        long start = System.currentTimeMillis();
        ReportManager.createTest("Invalid Login");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.open();
        loginPage.login("wrong_user", "wrongpass");
        boolean passed = !loginPage.isLoggedIn();
        dashboard.recordResult(passed, System.currentTimeMillis() - start);
        Assert.assertFalse(loginPage.isLoggedIn(), "User should not be logged in");
        ReportManager.getTest().pass("Error shown correctly");
    }

    @Test(description = "Empty credentials - boundary scenario")
    public void testEmptyCredentials() {
        long start = System.currentTimeMillis();
        ReportManager.createTest("Empty Credentials");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.open();
        loginPage.login("", "");
        boolean passed = !loginPage.isLoggedIn();
        dashboard.recordResult(passed, System.currentTimeMillis() - start);
        Assert.assertFalse(loginPage.isLoggedIn());
        ReportManager.getTest().pass("Empty credentials rejected");
    }

    @Test(description = "Valid user empty password - edge case")
    public void testValidUserEmptyPassword() {
        long start = System.currentTimeMillis();
        ReportManager.createTest("Valid User Empty Password");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.open();
        loginPage.login("valid_user", "");
        boolean passed = !loginPage.isLoggedIn();
        dashboard.recordResult(passed, System.currentTimeMillis() - start);
        Assert.assertFalse(loginPage.isLoggedIn());
        ReportManager.getTest().pass("Empty password rejected");
    }
}
