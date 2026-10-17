package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.transition.SideDirectionTransition;
import com.spire.presentation.drawing.transition.TransitionType;
import java.awt.image.BufferedImage;

public class sprdnr extends sprorr {
   @Override
   public void spr_u2501__u2541_/* $VF was: spr━╁ */(sprjjr sprjjr, BufferedImage bufferedimage, sprmrz sprmrz, int[] aint) {
      this.spr_u222B__u2541_/* $VF was: spr∫╁ */(sprjjr, bufferedimage, sprmrz, aint);
   }

   @Override
   public float[] spr_u251C__u2541_/* $VF was: spr├╁ */(float f, int i) {
      float[] afloat = new float[0];
      boolean flag = true;
      return afloat;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u233B__u2541_/* $VF was: spr⌻╁ */() {
      if (this.spr_u2031_ != TransitionType.WIPE) {
         throw new IllegalArgumentException();
      }

      SideDirectionTransition sidedirectiontransition = (SideDirectionTransition)this.spr_u201D_.spr_u2021_;
      switch (sprkrr.spr_u2031_[sidedirectiontransition.getDirection().ordinal()]) {
         case 1:

            this.spr_u2026_ = sprfkr.spr_u2021_;
            return;
         case 2:
            this.spr_u2026_ = sprfkr.spr_u2019_;
            return;
         case 3:
            this.spr_u2026_ = sprfkr.spr_u2031_;
            return;
         case 4:
            this.spr_u2026_ = sprfkr.spr_u2026_;
            return;
         default:
            this.spr_u2026_ = sprfkr.spr_u201D_;
      }
   }

   public sprdnr(ActiveSlide activeslide) {
      super(activeslide);
      this.spr_u233B__u2541_/* $VF was: spr⌻╁ */();
   }
}
