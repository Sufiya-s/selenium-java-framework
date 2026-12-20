package com.framework.pages;

import com.framework.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Shared behaviour for every page object: explicit waits, click, type, read text.
 */
public abstract class BasePage {

    protected final Logger log = LogManager.getLogger(getClass());
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Finds the element and clicks it in one retried step, so a page refresh in between cannot break it. */
    protected void click(By locator) {
        log.info("Clicking {}", locator);
        wait.ignoring(StaleElementReferenceException.class, ElementClickInterceptedException.class)
                .until((ExpectedCondition<Boolean>) d -> {
                    WebElement element = ExpectedConditions.elementToBeClickable(locator).apply(d);
                    if (element == null) {
                        return false;
                    }
                    element.click();
                    return true;
                });
    }

    /** Finds the field, clears it and types in one retried step. */
    protected void type(By locator, String text) {
        log.info("Typing into {}", locator);
        wait.ignoring(StaleElementReferenceException.class)
                .until((ExpectedCondition<Boolean>) d -> {
                    WebElement element = d.findElement(locator);
                    if (!element.isDisplayed()) {
                        return false;
                    }
                    element.clear();
                    element.sendKeys(text);
                    return true;
                });
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
