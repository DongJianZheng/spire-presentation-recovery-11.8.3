package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprfbr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import java.lang.reflect.InvocationTargetException;

public class BlindsSlideTransition extends Transition {
   private TransitionDirection spr_u2031_;

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("dir", "", "horz");
      if ("horz".equals(s)) {
         this.spr_u2031_ = TransitionDirection.HORIZONTAL;
      } else {
         this.spr_u2031_ = TransitionDirection.VERTICAL;
      }
   }

   public TransitionDirection getDirection() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), this.spr_u201D_);
      if (this.spr_u2031_ == TransitionDirection.VERTICAL) {
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "vert");
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BlindsSlideTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (sprfbr.spr_u2031_[transitiontype.ordinal()]) {
         case 1:
         case 2:

            this.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
            return;
         default:
            this.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }

   public void setDirection(TransitionDirection transitiondirection) {
      this.spr_u2031_ = transitiondirection;
   }
}
