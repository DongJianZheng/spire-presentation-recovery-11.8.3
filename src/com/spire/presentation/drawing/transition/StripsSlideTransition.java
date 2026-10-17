package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnar;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprusca;
import java.lang.reflect.InvocationTargetException;

public class StripsSlideTransition extends Transition {
   private TransitionCornerDirection spr_u201D_ = TransitionCornerDirection.LEFT_DOWN;
   private static final sprusca spr_u2031_;

   public TransitionCornerDirection getDirection() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("dir", "", "lu");
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            this.spr_u201D_ = TransitionCornerDirection.LEFT_UP;
            return;
         case 1:
            this.spr_u201D_ = TransitionCornerDirection.LEFT_DOWN;
            return;
         case 2:
            this.spr_u201D_ = TransitionCornerDirection.RIGHT_UP;
            return;
         case 3:
            this.spr_u201D_ = TransitionCornerDirection.RIGHT_DOWN;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public StripsSlideTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (sprnar.spr_u201D_[transitiontype.ordinal()]) {
         case 1:

            super.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
            return;
         default:
            super.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }

   public void setDirection(TransitionCornerDirection transitioncornerdirection) {
      this.spr_u201D_ = transitioncornerdirection;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), super.spr_u201D_);
      switch (sprnar.spr_u2031_[this.spr_u201D_.ordinal()]) {
         case 1:

            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "lu");
            return;
         case 2:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "ld");
            return;
         case 3:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "ru");
            return;
         case 4:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "rd");
      }
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "lu";
      astring[1] = "ld";
      astring[2] = "ru";
      astring[3] = "rd";
      spr_u2031_ = new sprusca(astring);
   }
}
