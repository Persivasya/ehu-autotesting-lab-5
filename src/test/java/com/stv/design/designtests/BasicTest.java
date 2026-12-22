package com.stv.design.designtests;

import com.stv.framework.core.config.TestConfig;
import com.stv.framework.core.drivers.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BasicTest {

  protected WebDriver driver;

  @BeforeMethod(alwaysRun = true)
  public void openApplication() {
    driver = DriverManager.getDriver();
    driver.get(TestConfig.baseUrl());
  }

  @AfterMethod(alwaysRun = true)
  public void closeBrowser() {
    DriverManager.quitDriver();
  }
}
