package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.Transition;
import com.spire.presentation.drawing.transition.TransitionType;
import java.lang.reflect.InvocationTargetException;

public class sprxcr extends Transition {
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if ("http://schemas.microsoft.com/office/powerpoint/2012/main".equals(this.spr_u201D_)) {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("prstTrans", this.spr_u201D_).spr_u25D1__u253A_/* $VF was: spr◑┺ */("prst", "", spr_u251B__u2538_/* $VF was: spr┛┸ */(this.spr_u2031_), "");
      } else {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(this.spr_u2031_), this.spr_u201D_);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprxcr(TransitionType transitiontype) {
      super(transitiontype);
      switch (sprexq.spr_u2031_[transitiontype.ordinal()]) {
         case 1:
         case 2:

            this.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
            return;
         case 3:
         case 4:
         case 5:
         case 6:
            this.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2012/main";
            return;
         default:
            this.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }
}
