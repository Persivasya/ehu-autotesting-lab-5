package com.stv.factory.factorypages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class AdminRoomsPage extends FactoryPage {

  private static final String PATH = "/admin/rooms";

  @FindBys({
      @FindBy(tagName = "nav"),
      @FindBy(xpath = ".//button[normalize-space()='Logout']")
  })
  private WebElement logoutButton;

  @FindBy(id = "createRoom")
  private WebElement createRoomButton;

  public AdminRoomsPage(WebDriver driver) {
    super(driver);
  }

  public boolean isOpened() {
    return waits.urlContains(PATH) && waits.isVisible(createRoomButton);
  }

  public boolean isClosed() {
    return waits.until(d -> !d.getCurrentUrl().contains(PATH));
  }

  public boolean isLogoutAvailable() {
    return waits.isVisible(logoutButton);
  }

  public LoginPage logout() {
    click(logoutButton);
    return new LoginPage(driver);
  }
}
