package com.stv.factory.factorypages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class LoginPage extends FactoryPage {

  @FindBy(id = "username")
  private WebElement usernameField;

  @FindBy(id = "password")
  private WebElement passwordField;

  @FindBy(id = "doLogin")
  private WebElement loginButton;

  @FindBys({
      @FindBy(className = "card-body"),
      @FindBy(css = "div.alert-danger")
  })
  private WebElement errorAlert;

  public LoginPage(WebDriver driver) {
    super(driver);
  }

  public boolean isOpened() {
    return waits.isVisible(loginButton);
  }

  public AdminRoomsPage loginAs(String username, String password) {
    submitCredentials(username, password);
    return new AdminRoomsPage(driver);
  }

  public LoginPage loginExpectingError(String username, String password) {
    submitCredentials(username, password);
    return this;
  }

  public String getErrorMessage() {
    return textOf(errorAlert);
  }

  private void submitCredentials(String username, String password) {
    type(usernameField, username);
    type(passwordField, password);
    click(loginButton);
  }
}
