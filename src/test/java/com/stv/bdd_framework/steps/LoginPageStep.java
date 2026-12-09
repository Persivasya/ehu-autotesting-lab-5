package com.stv.bdd_framework.steps;

import com.stv.factory.factorypages.AdminRoomsPage;
import com.stv.factory.factorypages.LoginPage;
import com.stv.framework.core.drivers.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginPageStep {

  private LoginPage loginPage() {
    return new LoginPage(DriverManager.getDriver());
  }

  @When("the user logs in as {string} with password {string}")
  public void userLogsIn(String username, String password) {
    loginPage().loginAs(username, password);
  }

  @When("the user tries to log in as {string} with password {string}")
  public void userTriesToLogIn(String username, String password) {
    loginPage().loginExpectingError(username, password);
  }

  @Then("the admin panel is opened")
  public void adminPanelIsOpened() {
    AdminRoomsPage adminPage = new AdminRoomsPage(DriverManager.getDriver());
    Assert.assertTrue(adminPage.isOpened(), "Admin rooms page was not opened");
  }

  @Then("the login error {string} is shown")
  public void loginErrorIsShown(String expectedError) {
    Assert.assertEquals(loginPage().getErrorMessage(), expectedError);
  }
}
