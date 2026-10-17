package com.spire.presentation.packages;

import java.awt.Composite;
import java.awt.CompositeContext;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;

public class sprwaga implements Composite {
   private sprdxfa spr_u2031_;

   public sprwaga(sprdxfa sprdxfa) {
      this.spr_u2031_ = sprdxfa;
   }

   @Override
   public CompositeContext createContext(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
      return new spriyfa(this, colormodel, colormodel1, null);
   }

   static sprdxfa spr_u2582__u2046__uFEFF__u2014_(sprwaga owner) {
      return owner.spr_u2031_;
   }
}
