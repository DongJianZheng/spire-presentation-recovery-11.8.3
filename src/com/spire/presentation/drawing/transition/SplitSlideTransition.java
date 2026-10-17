package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprrvq;
import com.spire.presentation.packages.sprusca;
import java.lang.reflect.InvocationTargetException;

public class SplitSlideTransition extends Transition {
   private static final sprusca spr_u201D_;
   private TransitionSplitDirection spr_u2031_ = TransitionSplitDirection.VERTICAL_OUT;

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String a = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("dir", "", "out");
      String s1 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("orient", "", "horz");
      if ("horz".equals(s1)) {
         switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
            case 0:

               this.spr_u2031_ = TransitionSplitDirection.HORIZONTAL_IN;
               return;
            case 1:
               this.spr_u2031_ = TransitionSplitDirection.HORIZONTAL_OUT;
         }
      } else {
         switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
            case 0:

               this.spr_u2031_ = TransitionSplitDirection.VERTICAL_IN;
               return;
            case 1:
               this.spr_u2031_ = TransitionSplitDirection.VERTICAL_OUT;
         }
      }
   }

   public SplitSlideTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (transitiontype) {
         default:
            super.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }

   public TransitionSplitDirection getDirection() {
      return this.spr_u2031_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), sprnxy.spr_u201D_);
      switch (sprrvq.spr_u2031_[this.spr_u2031_.ordinal()]) {
         case 1:

            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("orient", "horz");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "in");
            return;
         case 2:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("orient", "horz");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "out");
            return;
         case 3:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("orient", "vert");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "in");
            return;
         case 4:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("orient", "vert");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "out");
      }
   }

   public void setDirection(TransitionSplitDirection transitionsplitdirection) {
      this.spr_u2031_ = transitionsplitdirection;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "in";
      astring[1] = "out";
      spr_u201D_ = new sprusca(astring);
   }
}
