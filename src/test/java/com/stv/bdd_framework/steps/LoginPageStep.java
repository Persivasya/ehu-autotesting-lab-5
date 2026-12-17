package com.stv.bdd_framework.steps;

import com.stv.factory.factorypages.AdminRoomsPage;
import com.stv.factory.factorypages.LoginPage;
import com.stv.framework.core.config.TestConfig;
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

  @Then("the logout button is available")
  public void logoutButtonIsAvailable() {
    Assert.assertTrue(new AdminRoomsPage(DriverManager.getDriver()).isLogoutAvailable(),
        "Logout button is not available in the admin panel");
  }

  @When("the user logs out")
  public void userLogsOut() {
    new AdminRoomsPage(DriverManager.getDriver()).logout();
  }

  @Then("the admin panel is closed")
  public void adminPanelIsClosed() {
    Assert.assertTrue(new AdminRoomsPage(DriverManager.getDriver()).isClosed(),
        "Admin rooms page is still opened after logout");
  }

  @Then("the admin rooms page cannot be opened without logging in again")
  public void adminRoomsPageRequiresLogin() {
    DriverManager.getDriver().get(TestConfig.baseUrl().replaceAll("/$", "") + "/admin/rooms");
    Assert.assertTrue(loginPage().isOpened(), "Login form is not shown for a logged out user");
  }
}
