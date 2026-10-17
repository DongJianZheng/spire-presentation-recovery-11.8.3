package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprwdr;
import java.lang.reflect.InvocationTargetException;

public class GlitterTransition extends Transition {
   private GlitterTransitionDirection spr_u201D_ = GlitterTransitionDirection.HEXAGON_FROM_LEFT;
   private static final sprusca spr_u2031_;

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "l";
      astring[1] = "r";
      astring[2] = "u";
      astring[3] = "d";
      spr_u2031_ = new sprusca(astring);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), super.spr_u201D_);
      switch (sprwdr.spr_u2031_[this.spr_u201D_.ordinal()]) {
         case 1:

            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("pattern", "hexagon");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "l");
            return;
         case 2:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("pattern", "hexagon");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "u");
            return;
         case 3:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("pattern", "hexagon");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "r");
            return;
         case 4:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("pattern", "hexagon");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "d");
            return;
         case 5:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "l");
            return;
         case 6:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "u");
            return;
         case 7:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "r");
            return;
         case 8:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "d");
      }
   }

   @Override
   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String a = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("dir", "", "l");
      String s1 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("pattern", "", "diamond");
      if ("diamond".equals(s1)) {
         switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
            case 0:

               this.spr_u201D_ = GlitterTransitionDirection.DIAMOND_FROM_LEFT;
               return;
            case 1:
               this.spr_u201D_ = GlitterTransitionDirection.DIAMOND_FROM_RIGHT;
               return;
            case 2:
               this.spr_u201D_ = GlitterTransitionDirection.DIAMOND_FROM_UP;
               return;
            case 3:
               this.spr_u201D_ = GlitterTransitionDirection.DIAMOND_FROM_DOWN;
         }
      } else {
         if ("hexagon".equals(s1)) {
            switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(a)) {
               case 0:

                  this.spr_u201D_ = GlitterTransitionDirection.HEXAGON_FROM_LEFT;
                  return;
               case 1:
                  this.spr_u201D_ = GlitterTransitionDirection.HEXAGON_FROM_RIGHT;
                  return;
               case 2:
                  this.spr_u201D_ = GlitterTransitionDirection.HEXAGON_FROM_UP;
                  return;
               case 3:
                  this.spr_u201D_ = GlitterTransitionDirection.HEXAGON_FROM_DOWN;
            }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public GlitterTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (sprwdr.spr_u201D_[transitiontype.ordinal()]) {
         case 1:

            super.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
            return;
         default:
            super.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }

   public GlitterTransitionDirection getDirection() {
      return this.spr_u201D_;
   }

   public void setDirection(GlitterTransitionDirection glittertransitiondirection) {
      this.spr_u201D_ = glittertransitiondirection;
   }
}
