package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprbwq;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprusca;
import java.lang.reflect.InvocationTargetException;

public class ShredTransition extends Transition {
   private TransitionShredInOutDirection spr_u201D_ = TransitionShredInOutDirection.STRIP_IN;
   private static final sprusca spr_u2031_;

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String a = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("dir", "", "in");
      String s1 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("pattern", "", "strip");
      if ("strip".equals(s1)) {
         switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
            case 0:

               this.spr_u201D_ = TransitionShredInOutDirection.STRIP_IN;
               return;
            case 1:
               this.spr_u201D_ = TransitionShredInOutDirection.STRIP_OUT;
         }
      } else {
         if ("rectangle".equals(s1)) {
            switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
               case 0:

                  this.spr_u201D_ = TransitionShredInOutDirection.RECTANGLE_IN;
                  return;
               case 1:
                  this.spr_u201D_ = TransitionShredInOutDirection.RECTANGLE_OUT;
            }
         }
      }
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "in";
      astring[1] = "out";
      spr_u2031_ = new sprusca(astring);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ShredTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (sprbwq.spr_u2031_[transitiontype.ordinal()]) {
         case 1:

            super.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
            return;
         default:
            super.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }

   public TransitionShredInOutDirection getDirection() {
      return this.spr_u201D_;
   }

   public void setDirection(TransitionShredInOutDirection transitionshredinoutdirection) {
      this.spr_u201D_ = transitionshredinoutdirection;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), super.spr_u201D_);
      switch (sprbwq.spr_u201D_[this.spr_u201D_.ordinal()]) {
         case 1:

            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("pattern", "rectangle");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "in");
            return;
         case 2:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("pattern", "rectangle");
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
