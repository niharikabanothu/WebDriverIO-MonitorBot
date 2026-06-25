package com.monitorbot.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final String URL = "https://example.com/login";
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton   = By.xpath("//button[@type='submit']");
    private final By errorMessage  = By.className("error-msg");
    private final By welcomeBanner = By.className("welcome-banner");

    public LoginPage(WebDriver driver) { super(driver); }

    public void open() { driver.get(URL); }

    public void login(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
    }

    public boolean isLoggedIn() { return isVisible(welcomeBanner); }
    public String getError()    { return getText(errorMessage); }
}
