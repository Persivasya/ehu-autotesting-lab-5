package com.stv.factory.factorytests;

import com.stv.factory.factorypages.MainFactoryPage;
import com.stv.framework.core.config.TestConfig;
import com.stv.framework.core.drivers.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BasicFactoryTest {

  protected WebDriver driver;
  protected MainFactoryPage mainPage;

  @BeforeMethod(alwaysRun = true)
  public void openApplication() {
    driver = DriverManager.getDriver();
    driver.get(TestConfig.baseUrl());
    mainPage = new MainFactoryPage(driver);
  }

  @AfterMethod(alwaysRun = true)
  public void closeBrowser() {
    DriverManager.quitDriver();
  }
}
