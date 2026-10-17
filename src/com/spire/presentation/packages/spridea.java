package com.spire.presentation.packages;

import java.awt.Window;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class spridea extends WindowAdapter {
   @Override
   public void windowClosed(WindowEvent windowevent) {
      Window[] awindow;
      if ((awindow = Window.getWindows()) == null || awindow.length == 0) {
         System.exit(0);
      }
   }

   public spridea(com.spire.presentation.packages.spryfea arg0) {
      this();
   }

   private spridea() {
      super();
   }
}
