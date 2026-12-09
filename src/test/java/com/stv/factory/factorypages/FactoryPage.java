package com.stv.factory.factorypages;

import com.stv.framework.core.utils.Waits;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public abstract class FactoryPage {

  protected final WebDriver driver;
  protected final Waits waits;

  protected FactoryPage(WebDriver driver) {
    this.driver = driver;
    this.waits = new Waits(driver);
    PageFactory.initElements(driver, this);
  }

  protected void click(WebElement element) {
    scrollIntoView(waits.visible(element));
    waits.clickable(element).click();
  }

  protected void scrollIntoView(WebElement element) {
    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", element);
  }

  protected void type(WebElement element, String text) {
    WebElement field = waits.visible(element);
    field.clear();
    field.sendKeys(text);
  }

  protected String textOf(WebElement element) {
    return waits.visible(element).getText().trim();
  }

  public String getCurrentUrl() {
    return driver.getCurrentUrl();
  }
}
