package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page object for the post-login page at /secure
 */
public class SecureAreaPage extends BasePage {

    private static final By HEADER = By.cssSelector("h2");
    private static final By FLASH_MESSAGE = By.id("flash");
    private static final By LOGOUT_BUTTON = By.cssSelector("a.button.secondary");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderText() {
        return getText(HEADER);
    }

    public String getFlashMessage() {
        return getText(FLASH_MESSAGE);
    }

    public boolean isLogoutVisible() {
        return isDisplayed(LOGOUT_BUTTON);
    }

    public LoginPage logout() {
        click(LOGOUT_BUTTON);
        return new LoginPage(driver);
    }
}
