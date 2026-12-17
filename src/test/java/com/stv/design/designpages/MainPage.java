package com.stv.design.designpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class MainPage extends Page {

  private final By heroHeading = By.cssSelector("section.hero h1");
  private final By roomTitles = By.cssSelector("#rooms .room-card .card-title");
  private final By bookingSection = By.id("booking");

  public MainPage(WebDriver driver) {
    super(driver);
  }

  public String getHeroHeadingText() {
    return textOf(heroHeading);
  }

  public List<String> getRoomNames() {
    waits.visible(roomTitles);
    return driver.findElements(roomTitles).stream()
        .map(WebElement::getText)
        .map(String::trim)
        .toList();
  }

  public boolean isBookingSectionDisplayed() {
    return waits.visible(bookingSection).isDisplayed();
  }
}
