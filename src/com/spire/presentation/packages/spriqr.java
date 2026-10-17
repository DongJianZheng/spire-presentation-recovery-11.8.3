package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.transition.SplitSlideTransition;
import com.spire.presentation.drawing.transition.TransitionType;
import java.awt.image.BufferedImage;

public class spriqr extends sprorr {
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u233B__u2541_/* $VF was: spr⌻╁ */() {
      if (this.spr_u2031_ != TransitionType.SPLIT) {
         throw new IllegalArgumentException();
      }

      SplitSlideTransition splitslidetransition = (SplitSlideTransition)this.spr_u201D_.spr_u2021_;
      switch (sprfrr.spr_u2031_[splitslidetransition.getDirection().ordinal()]) {
         case 1:

            this.spr_u2026_ = sprfkr.spr_u00AE_;
            return;
         case 2:
            this.spr_u2026_ = sprfkr.spr_u2018_;
            return;
         case 3:
            this.spr_u2026_ = sprfkr.spr_u00A9_;
            return;
         case 4:
            this.spr_u2026_ = sprfkr.spr_u2020_;
            return;
         default:
            this.spr_u2026_ = sprfkr.spr_u201D_;
      }
   }

   public spriqr(ActiveSlide activeslide) {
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
}
