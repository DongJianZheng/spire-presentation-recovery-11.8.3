package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnvq;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprusca;
import java.lang.reflect.InvocationTargetException;

public class RevealTransition extends Transition {
   private TransitionRevealLRDirection spr_u201D_ = TransitionRevealLRDirection.SMOOTHLY_FROM_LEFT;
   private static final sprusca spr_u2031_;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), super.spr_u201D_);
      switch (sprnvq.spr_u201D_[this.spr_u201D_.ordinal()]) {
         case 1:

            sprhfrx.spr_u215B__u253B_/* $VF was: spr⅛┻ */("thruBlk", "", true);
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "r");
            return;
         case 2:
            sprhfrx.spr_u215B__u253B_/* $VF was: spr⅛┻ */("thruBlk", "", true);
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "l");
            return;
         case 3:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "r");
            return;
         case 4:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "l");
      }
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "r";
      astring[1] = "l";
      spr_u2031_ = new sprusca(astring);
   }

   public void setDirection(TransitionRevealLRDirection transitionreveallrdirection) {
      this.spr_u201D_ = transitionreveallrdirection;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public RevealTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (sprnvq.spr_u2031_[transitiontype.ordinal()]) {
         case 1:

            super.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
            return;
         default:
            super.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String a = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("dir", "", "l");
      if (sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("thruBlk", "", false)) {
         switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
            case 0:

               this.spr_u201D_ = TransitionRevealLRDirection.TROUGH_BLACK_FROM_LEFT;
               return;
            case 1:
               this.spr_u201D_ = TransitionRevealLRDirection.TROUGH_BLACK_FROM_RIGHT;
         }
      } else {
         switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
            case 0:

               this.spr_u201D_ = TransitionRevealLRDirection.SMOOTHLY_FROM_LEFT;
               return;
            case 1:
               this.spr_u201D_ = TransitionRevealLRDirection.SMOOTHLY_FROM_RIGHT;
         }
      }
   }

   public TransitionRevealLRDirection getDirection() {
      return this.spr_u201D_;
   }
}
