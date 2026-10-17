package com.spire.presentation.packages;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class sprfnea extends MouseAdapter {
   public final sprglea spr_u2031_;

   @Override
   public void mouseClicked(MouseEvent mouseevent) {
      if (mouseevent.isPopupTrigger()) {
         this.spr_u2031_.getComponentPopupMenu().show(this.spr_u2031_, mouseevent.getX(), mouseevent.getY());
      }
   }

   public sprfnea(sprglea sprglea) {
      this.spr_u2031_ = sprglea;
   }
}
