package com.stv.bdd_framework.steps;

import com.stv.framework.core.drivers.DriverManager;
import io.cucumber.java.After;

public class Hooks {

  @After
  public void closeBrowser() {
    DriverManager.quitDriver();
  }
}
