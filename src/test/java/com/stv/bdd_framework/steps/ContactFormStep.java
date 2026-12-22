package com.stv.bdd_framework.steps;

import com.stv.factory.factorypages.MainFactoryPage;
import com.stv.framework.core.drivers.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class ContactFormStep {

  private MainFactoryPage mainPage() {
    return new MainFactoryPage(DriverManager.getDriver());
  }

  @When("the user scrolls down to the {string} form")
  public void userScrollsToContactForm(String heading) {
    MainFactoryPage page = mainPage().scrollToContactForm();
    Assert.assertEquals(page.getContactHeadingText().toLowerCase(), heading.toLowerCase(),
        "Contact form heading is wrong");
  }

  @Then("all contact form fields are empty")
  public void allContactFieldsAreEmpty() {
    Assert.assertTrue(mainPage().areContactFieldsEmpty(), "Contact form fields are not empty");
  }

  @When("the user enters {string} as the contact name")
  public void userEntersContactName(String name) {
    mainPage().enterContactName(name);
  }

  @When("the user submits the contact form")
  public void userSubmitsContactForm() {
    mainPage().submitContact();
  }

  @Then("{int} contact form errors are shown")
  public void contactFormErrorsAreShown(int expectedCount) {
    List<String> errors = mainPage().getContactErrors();
    Assert.assertTrue(errors.stream().noneMatch(e -> e.equalsIgnoreCase(error)),
        "Error '" + error + "' should not be shown: " + errors);
  }

  @Then("the contact form error {string} is not shown")
  public void contactFormErrorIsNotShown(String error) {
    List<String> errors = mainPage().getContactErrors();
    Assert.assertTrue(errors.stream().noneMatch(e -> e.equalsIgnoreCase(error)),
        "Error '" + error + "' should not be shown: " + errors);
  }
}
