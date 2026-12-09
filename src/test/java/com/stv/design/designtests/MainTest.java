package com.stv.design.designtests;

import com.stv.design.designpages.MainPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MainTest extends BasicTest {

  @Test(description = "Home page shows the hotel welcome heading and the booking section")
  public void homePageIsDisplayed() {
    MainPage mainPage = new MainPage(driver);

    Assert.assertEquals(mainPage.getHeroHeadingText(), "Welcome to Shady Meadows B&B");
    Assert.assertTrue(mainPage.isBookingSectionDisplayed(), "Booking section is not displayed");
  }

  @Test(description = "Home page lists the available rooms")
  public void roomsAreListed() {
    MainPage mainPage = new MainPage(driver);

    Assert.assertFalse(mainPage.getRoomNames().isEmpty(), "No rooms are listed on the home page");
  }
}
