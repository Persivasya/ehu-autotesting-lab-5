package com.stv.factory.factorytests;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class MainFactoryTest extends BasicFactoryTest {

  private static final String CONTACT_HEADING = "Send Us a Message";

  private void openContactFormAndCheckItIsEmpty() {
    Assert.assertTrue(mainPage.isOpened(), "Main page was not opened");

    mainPage.scrollToContactForm();
    Assert.assertEquals(mainPage.getContactHeadingText().toLowerCase(),
        CONTACT_HEADING.toLowerCase(), "Contact form heading is wrong");

    Assert.assertTrue(mainPage.areContactFieldsEmpty(), "Contact form fields are not empty");
  }

  @Test(description = "Submitting an empty contact form shows 8 validation errors")
  public void emptyContactFormShowsEightErrors() {
    openContactFormAndCheckItIsEmpty();

    List<String> errors = mainPage.submitContact().waitForContactErrors();

    Assert.assertEquals(errors.size(), 8, "Unexpected validation errors: " + errors);
  }

  @Test(description = "Submitting the contact form with only a name shows 7 validation errors")
  public void contactFormWithNameOnlyShowsSevenErrors() {
    openContactFormAndCheckItIsEmpty();

    List<String> errors = mainPage
        .enterContactName("John Tester")
        .submitContact()
        .waitForContactErrors();

    Assert.assertEquals(errors.size(), 7, "Unexpected validation errors: " + errors);
    Assert.assertTrue(errors.stream().noneMatch(e -> e.equalsIgnoreCase("Subject may not be blank")),
        "Error 'Subject may not be blank' should not be shown: " + errors);
  }
}
