package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.config.ConfigReader;
import com.framework.pages.LoginPage;
import com.framework.pages.SecureAreaPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "Valid credentials land on the secure area")
    public void validLoginShowsSecureArea() {
        SecureAreaPage secure = new LoginPage(driver)
                .open()
                .loginAs(ConfigReader.get("valid.username"), ConfigReader.get("valid.password"));

        Assert.assertTrue(secure.getCurrentUrl().endsWith("/secure"), "Should be redirected to /secure");
        Assert.assertEquals(secure.getHeaderText(), "Secure Area");
        Assert.assertTrue(secure.getFlashMessage().contains("You logged into a secure area!"));
    }

    @Test(description = "Logging out returns to the login page")
    public void logoutReturnsToLogin() {
        SecureAreaPage secure = new LoginPage(driver)
                .open()
                .loginAs(ConfigReader.get("valid.username"), ConfigReader.get("valid.password"));

        Assert.assertTrue(secure.isLogoutVisible());
        LoginPage login = secure.logout();

        Assert.assertTrue(login.getCurrentUrl().endsWith("/login"));
        Assert.assertTrue(login.getFlashMessage().contains("You logged out of the secure area!"));
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                {"wronguser", "SuperSecretPassword!", "Your username is invalid!"},
                {"tomsmith", "wrongpassword", "Your password is invalid!"},
                {"", "", "Your username is invalid!"}
        };
    }

    @Test(dataProvider = "invalidCredentials", description = "Invalid credentials show an error")
    public void invalidLoginShowsError(String username, String password, String expectedMessage) {
        LoginPage login = new LoginPage(driver)
                .open()
                .submitCredentials(username, password);

        Assert.assertTrue(login.getFlashMessage().contains(expectedMessage),
                "Unexpected flash message: " + login.getFlashMessage());
        Assert.assertTrue(login.getCurrentUrl().endsWith("/login"));
    }
}
