package com.stv.factory.factorypages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

public class MainFactoryPage extends FactoryPage {

  private static final String CONFIRMATION_PREFIX = "Thanks for getting in touch";

  @FindBy(css = "section.hero h1")
  private WebElement heroHeading;

  @FindBys({
      @FindBy(id = "navbarNav"),
      @FindBy(css = "a[href='/admin']")
  })
  private WebElement adminNavLink;

  @FindBys({
      @FindBy(id = "rooms"),
      @FindBy(className = "room-card"),
      @FindBy(className = "card-title")
  })
  private List<WebElement> roomTitles;

  @FindBy(id = "name")
  private WebElement contactName;

  @FindBy(id = "email")
  private WebElement contactEmail;

  @FindBy(id = "phone")
  private WebElement contactPhone;

  @FindBy(id = "subject")
  private WebElement contactSubject;

  @FindBy(id = "description")
  private WebElement contactMessage;

  @FindBys({
      @FindBy(id = "contact"),
      @FindBy(css = "button.btn-primary")
  })
  private WebElement contactSubmitButton;

  @FindBys({
      @FindBy(id = "contact"),
      @FindBy(tagName = "h3")
  })
  private WebElement contactHeading;

  @FindBys({
      @FindBy(id = "contact"),
      @FindBy(className = "alert-danger")
  })
  private List<WebElement> contactErrors;

  public MainFactoryPage(WebDriver driver) {
    super(driver);
  }

  public boolean isOpened() {
    return waits.visible(heroHeading).isDisplayed();
  }

  public MainFactoryPage scrollToContactForm() {
    scrollIntoView(waits.visible(contactHeading));
    return this;
  }

  public String getContactHeadingText() {
    return textOf(contactHeading);
  }

  public boolean areContactFieldsEmpty() {
    return List.of(contactName, contactEmail, contactPhone, contactSubject, contactMessage)
        .stream()
        .map(waits::visible)
        .allMatch(field -> field.getAttribute("value").isEmpty());
  }

  public MainFactoryPage enterContactName(String name) {
    type(contactName, name);
    return this;
  }

  public MainFactoryPage submitContact() {
    click(contactSubmitButton);
    return this;
  }

  public List<String> waitForContactErrors() {
    waits.until(d -> !contactErrors.isEmpty() && !contactErrors.get(0).getText().isBlank());
    return getContactErrors();
  }

  public String getHeroHeadingText() {
    return textOf(heroHeading);
  }

  public List<String> getRoomNames() {
    waits.until(d -> !roomTitles.isEmpty());
    return roomTitles.stream().map(WebElement::getText).map(String::trim).toList();
  }

  public LoginPage openAdminLogin() {
    click(adminNavLink);
    return new LoginPage(driver);
  }

  public MainFactoryPage submitContactForm(String name, String email, String phone,
      String subject, String message) {
    type(contactName, name);
    type(contactEmail, email);
    type(contactPhone, phone);
    type(contactSubject, subject);
    type(contactMessage, message);
    click(contactSubmitButton);
    return this;
  }

  public String getContactConfirmationText() {
    return waits.until(d -> {
      String text = contactHeading.getText().trim();
      return text.startsWith(CONFIRMATION_PREFIX) ? text : null;
    });
  }

  public List<String> getContactErrors() {
    return contactErrors.stream()
        .map(WebElement::getText)
        .flatMap(String::lines)
        .map(String::trim)
        .filter(line -> !line.isEmpty())
        .toList();
  }
}
