package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprdar;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprusca;
import java.lang.reflect.InvocationTargetException;

public class FlythroughTransition extends Transition {
   private static final sprusca spr_u201D_;
   private TransitionFlythroughInOutDirection spr_u2031_ = TransitionFlythroughInOutDirection.IN;

   public TransitionFlythroughInOutDirection getDirection() {
      return this.spr_u2031_;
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
   public FlythroughTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (sprdar.spr_u2031_[transitiontype.ordinal()]) {
         case 1:

            super.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
            return;
         default:
            super.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String a = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("dir", "", "in");
      if (sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("hasBounce", "", false)) {
         switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
            case 0:

               this.spr_u2031_ = TransitionFlythroughInOutDirection.BOUNCE_IN;
               return;
            case 1:
               this.spr_u2031_ = TransitionFlythroughInOutDirection.BOUNCE_OUT;
         }
      } else {
         switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
            case 0:

               this.spr_u2031_ = TransitionFlythroughInOutDirection.IN;
               return;
            case 1:
               this.spr_u2031_ = TransitionFlythroughInOutDirection.OUT;
         }
      }
   }

   public void setDirection(TransitionFlythroughInOutDirection transitionflythroughinoutdirection) {
      this.spr_u2031_ = transitionflythroughinoutdirection;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), super.spr_u201D_);
      switch (sprdar.spr_u201D_[this.spr_u2031_.ordinal()]) {
         case 1:

            sprhfrx.spr_u215B__u253B_/* $VF was: spr⅛┻ */("hasBounce", "", true);
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "in");
            return;
         case 2:
            sprhfrx.spr_u215B__u253B_/* $VF was: spr⅛┻ */("hasBounce", "", true);
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "out");
            return;
         case 3:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "in");
            return;
         case 4:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "out");
      }
   }
}
