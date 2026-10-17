package com.spire.presentation.packages;

import com.spire.presentation.drawing.transition.Transition;
import com.spire.presentation.drawing.transition.TransitionEightDirection;
import com.spire.presentation.drawing.transition.TransitionType;
import java.lang.reflect.InvocationTargetException;

public class sprnfr extends Transition {
   private TransitionEightDirection spr_u201D_ = TransitionEightDirection.LEFT_DOWN;
   private static final sprusca spr_u2031_;

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("dir", "", "l");
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            this.spr_u201D_ = TransitionEightDirection.LEFT;
            return;
         case 1:
            this.spr_u201D_ = TransitionEightDirection.RIGHT;
            return;
         case 2:
            this.spr_u201D_ = TransitionEightDirection.UP;
            return;
         case 3:
            this.spr_u201D_ = TransitionEightDirection.DOWN;
            return;
         case 4:
            this.spr_u201D_ = TransitionEightDirection.LEFT_DOWN;
            return;
         case 5:
            this.spr_u201D_ = TransitionEightDirection.LEFT_UP;
            return;
         case 6:
            this.spr_u201D_ = TransitionEightDirection.RIGHT_DOWN;
            return;
         case 7:
            this.spr_u201D_ = TransitionEightDirection.RIGHT_UP;
      }
   }

   public sprnfr(TransitionType transitiontype) {
      super(transitiontype);
   }

   public void spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection transitioneightdirection) {
      this.spr_u201D_ = transitioneightdirection;
   }

   public TransitionEightDirection spr_u3181__u2506_/* $VF was: sprㆁ┆ */() {
      return this.spr_u201D_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), sprnxy.spr_u201D_);
      switch (sprxxq.spr_u2031_[this.spr_u201D_.ordinal()]) {
         case 1:

            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "l");
            return;
         case 2:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "r");
            return;
         case 3:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "u");
            return;
         case 4:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "d");
            return;
         case 5:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "ld");
            return;
         case 6:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "rd");
            return;
         case 7:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "lu");
            return;
         case 8:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "ru");
      }
   }

   static {
      String[] astring = new String[8];
      boolean flag = true;
      astring[0] = "l";
      astring[1] = "r";
      astring[2] = "u";
      astring[3] = "d";
      astring[4] = "ld";
      astring[5] = "lu";
      astring[6] = "rd";
      astring[7] = "ru";
      spr_u2031_ = new sprusca(astring);
   }
}
