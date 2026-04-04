package com.vlsolutions.demo.vljtable;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public final class Main {

  private Main() {
  }

  public static void main(String[] args) {
    try {
      UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    } catch (Exception ignore) {
      // Demo startup should remain resilient across platforms.
    }

    SwingUtilities.invokeLater(() -> {
      VLJTableDemoFrame frame = new VLJTableDemoFrame();
      frame.setVisible(true);
    });
  }
}
