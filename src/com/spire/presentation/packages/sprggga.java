package com.spire.presentation.packages;

import java.awt.CompositeContext;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;

public abstract class sprggga implements CompositeContext {
   public ColorModel spr_u2020_;
   public RenderingHints spr_u2026_;
   public boolean spr_u203C_;
   public ColorModel spr_u201D_;
   public final int spr_u2031_ = 25;

   public sprggga(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
      this.spr_u2020_ = colormodel;
      this.spr_u201D_ = colormodel1;
      this.spr_u2026_ = renderinghints;
      if (renderinghints != null) {
         Object object;
         if ((object = renderinghints.get(sprgsfa.spr_u201D_)) != null && object instanceof Boolean) {
            this.spr_u203C_ = (Boolean)object;
         } else {
            this.spr_u203C_ = false;
         }
      } else {
         this.spr_u203C_ = false;
      }
   }

   @Override
   public void dispose() {
   }
}
