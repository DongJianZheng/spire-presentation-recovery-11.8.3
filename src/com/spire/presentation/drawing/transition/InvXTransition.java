package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprsbr;
import java.lang.reflect.InvocationTargetException;

public class InvXTransition extends Transition {
   private boolean spr_u2031_;

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2031_ = !sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("invX", "", false);
   }

   public void isNotDefaultXDirection(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public InvXTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (sprsbr.spr_u2031_[transitiontype.ordinal()]) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:

            this.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2012/main";
            return;
         default:
            this.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }

   public boolean isNotDefaultXDirection() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("prstTrans", this.spr_u201D_);
      sprhfrx.spr_u25D1__u253A_/* $VF was: spr◑┺ */("prst", "", spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), "");
      sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("invX", "", !this.spr_u2031_, false);
   }
}
