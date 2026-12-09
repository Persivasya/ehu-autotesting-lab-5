package com.stv.framework.core.drivers;

import com.stv.framework.core.config.TestConfig;
import org.openqa.selenium.WebDriver;

public final class DriverManager {

  private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

  private DriverManager() {
  }

  public static WebDriver getDriver() {
    WebDriver driver = DRIVER.get();
    if (driver == null) {
      driver = DriverFactory.create(Browser.fromString(TestConfig.browser()), TestConfig.headless());
      DRIVER.set(driver);
    }
    return driver;
  }

  public static void quitDriver() {
    WebDriver driver = DRIVER.get();
    if (driver != null) {
      try {
        driver.quit();
      } finally {
        DRIVER.remove();
      }
    }
  }
}
