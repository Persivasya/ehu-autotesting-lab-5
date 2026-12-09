package com.stv.framework.core.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

public final class TestConfig {

  private static final String CONFIG_FILE = "config.properties";
  private static final Properties PROPERTIES = load();

  private TestConfig() {
  }

  private static Properties load() {
    Properties properties = new Properties();
    try (InputStream in = TestConfig.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
      if (in != null) {
        properties.load(in);
      }
    } catch (IOException e) {
      throw new UncheckedIOException("Cannot read " + CONFIG_FILE, e);
    }
    return properties;
  }

  public static String get(String key, String defaultValue) {
    return System.getProperty(key, PROPERTIES.getProperty(key, defaultValue));
  }

  public static String baseUrl() {
    return get("base.url", "https://automationintesting.online/");
  }

  public static String browser() {
    return get("browser", "chrome");
  }

  public static boolean headless() {
    return Boolean.parseBoolean(get("headless", "true"));
  }

  public static long explicitWaitSeconds() {
    return Long.parseLong(get("wait.explicit.seconds", "10"));
  }

  public static long pageLoadTimeoutSeconds() {
    return Long.parseLong(get("wait.pageload.seconds", "30"));
  }
}
