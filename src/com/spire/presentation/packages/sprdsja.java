package com.spire.presentation.packages;

import java.awt.Composite;
import java.awt.CompositeContext;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;

public class sprdsja implements Composite {
   private boolean spr_u2031_ = true;

   public sprdsja() {
      this.spr_u2031_ = true;
   }

   public sprdsja(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public CompositeContext createContext(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
      return new sprjmja(this, colormodel, colormodel1, null);
   }

   static boolean spr_u258C__u2339__uFEFF__u2014_(sprdsja owner) {
      return owner.spr_u2031_;
   }
}
