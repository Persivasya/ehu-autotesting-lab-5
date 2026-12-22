package com.stv.framework.core.drivers;

import com.stv.framework.core.config.TestConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

final class DriverFactory {

  private static final String WINDOW_SIZE = "1920,1080";

  private DriverFactory() {
  }

  static WebDriver create(Browser browser, boolean headless) {
    WebDriver driver = switch (browser) {
      case CHROME -> new ChromeDriver(chromeOptions(headless));
      case FIREFOX -> new FirefoxDriver(firefoxOptions(headless));
      case EDGE -> new EdgeDriver(edgeOptions(headless));
    };
    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfig.pageLoadTimeoutSeconds()));
    if (!headless) {
      driver.manage().window().maximize();
    }
    return driver;
  }

  private static ChromeOptions chromeOptions(boolean headless) {
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--window-size=" + WINDOW_SIZE, "--disable-notifications", "--no-sandbox",
        "--disable-dev-shm-usage");
    if (headless) {
      options.addArguments("--headless=new");
    }
    return options;
  }

  private static FirefoxOptions firefoxOptions(boolean headless) {
    FirefoxOptions options = new FirefoxOptions();
    options.addArguments("--width=1920", "--height=1080");
    if (headless) {
      options.addArguments("-headless");
    }
    return options;
  }

  private static EdgeOptions edgeOptions(boolean headless) {
    EdgeOptions options = new EdgeOptions();
    options.addArguments("--window-size=" + WINDOW_SIZE, "--disable-notifications");
    if (headless) {
      options.addArguments("--headless=new");
    }
    return options;
  }
}
