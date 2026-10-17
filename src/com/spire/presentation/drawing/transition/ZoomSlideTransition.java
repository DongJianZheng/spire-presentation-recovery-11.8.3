package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.spruvq;
import java.lang.reflect.InvocationTargetException;

public class ZoomSlideTransition extends Transition {
   private static final sprusca spr_u201D_;
   private TransitionInOutDirection spr_u2031_ = TransitionInOutDirection.IN;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), super.spr_u201D_);
      switch (spruvq.spr_u2031_[this.spr_u2031_.ordinal()]) {
         case 1:

            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "in");
            return;
         case 2:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "out");
      }
   }

   public void setDirection(TransitionInOutDirection transitioninoutdirection) {
      this.spr_u2031_ = transitioninoutdirection;
   }

   public TransitionInOutDirection getDirection() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("dir", "", "out");
      switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            this.spr_u2031_ = TransitionInOutDirection.IN;
            return;
         case 1:
            this.spr_u2031_ = TransitionInOutDirection.OUT;
      }
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "in";
      astring[1] = "out";
      spr_u201D_ = new sprusca(astring);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ZoomSlideTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (spruvq.spr_u201D_[transitiontype.ordinal()]) {
         case 1:

            super.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
            return;
         default:
            super.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }
}
