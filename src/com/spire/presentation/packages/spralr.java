package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.transition.TransitionType;
import com.spire.presentation.drawing.transition.WheelSlideTransition;
import java.awt.image.BufferedImage;

public class spralr extends sprorr {
   @Override
   public void spr_u2501__u2541_/* $VF was: spr━╁ */(sprjjr sprjjr, BufferedImage bufferedimage, sprmrz sprmrz, int[] aint) {
      this.spr_u222B__u2541_/* $VF was: spr∫╁ */(sprjjr, bufferedimage, sprmrz, aint);
   }

   @Override
   public void spr_u233B__u2541_/* $VF was: spr⌻╁ */() {
      if (this.spr_u2031_ != TransitionType.WHEEL) {
         throw new IllegalArgumentException();
      }

      WheelSlideTransition wheelslidetransition = (WheelSlideTransition)this.spr_u201D_.spr_u2021_;
      this.spr_u2026_ = sprfkr.spr_u2022_;
   }

   public spralr(ActiveSlide activeslide) {
      super(activeslide);
      this.spr_u233B__u2541_/* $VF was: spr⌻╁ */();
   }

   @Override
   public float[] spr_u251C__u2541_/* $VF was: spr├╁ */(float f, int i) {
      float[] afloat = new float[0];
      boolean flag = true;
      return afloat;
   }
}
