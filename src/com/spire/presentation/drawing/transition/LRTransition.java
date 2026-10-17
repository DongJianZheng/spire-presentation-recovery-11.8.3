package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprmar;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprusca;
import java.lang.reflect.InvocationTargetException;

public class LRTransition extends Transition {
   private TransitionTwoDirection spr_u201D_ = TransitionTwoDirection.LEFT;
   private static final sprusca spr_u2031_;

   public TransitionTwoDirection getDirection() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("dir", "", "l");
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            this.spr_u201D_ = TransitionTwoDirection.LEFT;
            return;
         case 1:
            this.spr_u201D_ = TransitionTwoDirection.RIGHT;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), super.spr_u201D_);
      switch (sprmar.spr_u201D_[this.spr_u201D_.ordinal()]) {
         case 1:

            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "l");
            return;
         case 2:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "r");
      }
   }

   public void setDirection(TransitionTwoDirection transitiontwodirection) {
      this.spr_u201D_ = transitiontwodirection;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "l";
      astring[1] = "r";
      spr_u2031_ = new sprusca(astring);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public LRTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (sprmar.spr_u2031_[transitiontype.ordinal()]) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:

            super.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
            return;
         default:
            super.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }
}
