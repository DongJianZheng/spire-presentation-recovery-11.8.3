package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Composite;
import java.awt.CompositeContext;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;

public final class sprfmfa implements Composite {
   private int spr_u2031_;

   public sprfmfa(Color color) {
      this.spr_u2031_ = color.getRGB();
   }

   @Override
   public CompositeContext createContext(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
      return new sprjzfa(this.spr_u2031_, colormodel, colormodel1, renderinghints);
   }
}
