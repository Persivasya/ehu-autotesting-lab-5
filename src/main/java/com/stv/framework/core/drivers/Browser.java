package com.stv.framework.core.drivers;

import java.util.Locale;

public enum Browser {
  CHROME,
  FIREFOX,
  EDGE;

  public static Browser fromString(String name) {
    try {
      return valueOf(name.trim().toUpperCase(Locale.ROOT));
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Unsupported browser: " + name, e);
    }
  }
}
