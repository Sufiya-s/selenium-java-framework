package com.framework.pages;

import com.framework.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page object for https://the-internet.herokuapp.com/login
 */
public class LoginPage extends BasePage {

    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BUTTON = By.cssSelector("button[type='submit']");
    private static final By FLASH_MESSAGE = By.id("flash");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        log.info("Opening login page");
        driver.get(ConfigReader.get("base.url") + "/login");
        waitForVisible(LOGIN_BUTTON);
        return this;
    }

    public SecureAreaPage loginAs(String username, String password) {
        submitCredentials(username, password);
        return new SecureAreaPage(driver);
    }

    /** Submits credentials and stays on the login page (use for negative tests). */
    public LoginPage submitCredentials(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOGIN_BUTTON);
        return this;
    }

    public String getFlashMessage() {
        return getText(FLASH_MESSAGE);
    }
}
