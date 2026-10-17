package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.transition.TransitionType;
import java.awt.image.BufferedImage;

public class spripr extends sprorr {
   public spripr(ActiveSlide activeslide) {
      super(activeslide);
      this.spr_u233B__u2541_/* $VF was: spr⌻╁ */();
   }

   @Override
   public float[] spr_u251C__u2541_/* $VF was: spr├╁ */(float f, int i) {
      float[] afloat = new float[0];
      boolean flag = true;
      return afloat;
   }

   @Override
   public void spr_u2501__u2541_/* $VF was: spr━╁ */(sprjjr sprjjr, BufferedImage bufferedimage, sprmrz sprmrz, int[] aint) {
      this.spr_u222B__u2541_/* $VF was: spr∫╁ */(sprjjr, bufferedimage, sprmrz, aint);
   }

   @Override
   public void spr_u233B__u2541_/* $VF was: spr⌻╁ */() {
      if (this.spr_u2031_ != TransitionType.DISSOLVE) {
         throw new IllegalArgumentException();
      }

      this.spr_u2026_ = sprfkr.spr_u00B6_;
   }
}
