package com.stv.framework.core.utils;

import com.stv.framework.core.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Function;

public final class Waits {

  private final WebDriverWait wait;

  public Waits(WebDriver driver) {
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.explicitWaitSeconds()));
  }

  public WebElement visible(WebElement element) {
    return wait.until(ExpectedConditions.visibilityOf(element));
  }

  public WebElement visible(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  public WebElement clickable(WebElement element) {
    return wait.until(ExpectedConditions.elementToBeClickable(element));
  }

  public WebElement clickable(By locator) {
    return wait.until(ExpectedConditions.elementToBeClickable(locator));
  }

  public <T> T until(Function<WebDriver, T> condition) {
    return wait.until(condition);
  }

  public boolean urlContains(String fragment) {
    return wait.until(ExpectedConditions.urlContains(fragment));
  }

  public boolean isVisible(WebElement element) {
    try {
      visible(element);
      return true;
    } catch (org.openqa.selenium.TimeoutException e) {
      return false;
    }
  }
}
