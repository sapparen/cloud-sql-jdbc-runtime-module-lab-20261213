package com.sapparen.lab;

public final class RuntimeProbe {
  public static final String VERSION = "1.0.0";

  private RuntimeProbe() {}

  public static void touch() {
    System.out.println("CONTROLLED_MODULE_VERSION=" + VERSION);
  }
}
