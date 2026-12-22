package com.stv.bdd_framework.steps;

import com.stv.factory.factorypages.LoginPage;
import com.stv.factory.factorypages.MainFactoryPage;
import com.stv.framework.core.config.TestConfig;
import com.stv.framework.core.drivers.DriverManager;
import io.cucumber.java.en.Given;
import org.testng.Assert;

public class FirstPageStep {

  @Given("the user is on the home page")
  public void userIsOnHomePage() {
    DriverManager.getDriver().get(TestConfig.baseUrl());
    Assert.assertEquals(new MainFactoryPage(DriverManager.getDriver()).getHeroHeadingText(),
        "Welcome to Shady Meadows B&B");
  }

  @Given("the user opens the admin login page")
  public void userOpensAdminLoginPage() {
    LoginPage loginPage = new MainFactoryPage(DriverManager.getDriver()).openAdminLogin();
    Assert.assertTrue(loginPage.isOpened(), "Login page was not opened");
  }
}
