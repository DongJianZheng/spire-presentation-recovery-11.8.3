package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import javax.swing.Icon;

public class spraiea implements Icon {
   public final sprscea spr_u201D_;
   public final sprglea spr_u2031_;

   public spraiea(sprscea sprscea, sprglea sprglea) {
      this.spr_u201D_ = sprscea;
      this.spr_u2031_ = sprglea;
   }

   @Override
   public int getIconWidth() {
      return 16;
   }

   @Override
   public void paintIcon(Component component, Graphics graphics, int i, int j) {
      Graphics graphics1;
      (graphics1 = graphics.create()).setColor((Color)this.spr_u201D_.spr_u2031_);
      graphics1.fillRect(i, j, 16, 16);
      graphics1.dispose();
   }

   @Override
   public int getIconHeight() {
      return 16;
   }
}
