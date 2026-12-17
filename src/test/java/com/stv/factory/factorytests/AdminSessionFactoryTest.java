package com.stv.factory.factorytests;

import com.stv.factory.factorypages.AdminRoomsPage;
import com.stv.factory.factorypages.LoginPage;
import com.stv.framework.core.config.TestConfig;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminSessionFactoryTest extends BasicFactoryTest {

  private static final String ADMIN_ROOMS_PATH = "/admin/rooms";

  @Test(description = "Admin logs in and then logs out of the admin panel")
  public void adminCanLogInAndLogOut() {
    Assert.assertTrue(mainPage.isOpened(), "Main page was not opened");

    LoginPage loginPage = mainPage.openAdminLogin();
    Assert.assertTrue(loginPage.isOpened(), "Login page was not opened");

    AdminRoomsPage adminPage = loginPage.loginAs(
        TestConfig.get("admin.username", "admin"),
        TestConfig.get("admin.password", "password"));
    Assert.assertTrue(adminPage.isOpened(), "Admin rooms page was not opened");
    Assert.assertTrue(adminPage.isLogoutAvailable(), "Logout button is not available");

    adminPage.logout();
    Assert.assertTrue(adminPage.isClosed(), "Admin rooms page is still opened");

    driver.get(TestConfig.baseUrl().replaceAll("/$", "") + ADMIN_ROOMS_PATH);
    Assert.assertTrue(new LoginPage(driver).isOpened(), "Login form is not shown for a logged out user");
  }
}
