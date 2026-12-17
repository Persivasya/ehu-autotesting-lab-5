package com.stv.design.designpages;

import com.stv.framework.core.utils.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class Page {

  protected final WebDriver driver;
  protected final Waits waits;

  protected Page(WebDriver driver) {
    this.driver = driver;
    this.waits = new Waits(driver);
  }

  protected void click(By locator) {
    waits.clickable(locator).click();
  }

  protected String textOf(By locator) {
    return waits.visible(locator).getText().trim();
  }

  public String getTitle() {
    return driver.getTitle();
  }

  public String getCurrentUrl() {
    return driver.getCurrentUrl();
  }
}
