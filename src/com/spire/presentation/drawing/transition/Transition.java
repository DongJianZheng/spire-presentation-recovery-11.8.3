package com.spire.presentation.drawing.transition;

import com.spire.presentation.PptObject;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprqar;
import java.lang.reflect.InvocationTargetException;

public class Transition extends PptObject {
   public String spr_u201D_;
   public TransitionType spr_u2031_;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String spr_u251B__u2538_/* $VF was: spr┛┸ */(TransitionType transitiontype) {
      String s = "";
      switch (sprqar.spr_u2031_[transitiontype.ordinal()]) {
         case 1:

            s = "";
            return "";
         case 2:
            s = "airplane";
            return "airplane";
         case 3:
            s = "blinds";
            return "blinds";
         case 4:
            s = "checker";
            return "checker";
         case 5:
            s = "circle";
            return "circle";
         case 6:
            s = "comb";
            return "comb";
         case 7:
            s = "conveyor";
            return "conveyor";
         case 8:
            s = "cover";
            return "cover";
         case 9:
            s = "crush";
            return "crush";
         case 10:
            s = "cut";
            return "cut";
         case 11:
            s = "curtains";
            return "curtains";
         case 12:
            s = "diamond";
            return "diamond";
         case 13:
            s = "dissolve";
            return "dissolve";
         case 14:
            s = "doors";
            return "doors";
         case 15:
            s = "drape";
            return "drape";
         case 16:
            s = "fade";
            return "fade";
         case 17:
            s = "ferris";
            return "ferris";
         case 18:
            s = "flash";
            return "flash";
         case 19:
            s = "flip";
            return "flip";
         case 20:
            s = "flythrough";
            return "flythrough";
         case 21:
            s = "fallOver";
            return "fallOver";
         case 22:
            s = "fracture";
            return "fracture";
         case 23:
            s = "gallery";
            return "gallery";
         case 24:
            s = "glitter";
            return "glitter";
         case 25:
            s = "honeycomb";
            return "honeycomb";
         case 26:
            s = "newsflash";
            return "newsflash";
         case 27:
            s = "origami";
            return "origami";
         case 28:
            s = "pageCurlDouble";
            return "pageCurlDouble";
         case 29:
            s = "peelOff";
            return "peelOff";
         case 30:
            s = "plus";
            return "plus";
         case 31:
            s = "prestige";
            return "prestige";
         case 32:
            s = "pull";
            return "pull";
         case 33:
            s = "push";
            return "push";
         case 34:
            s = "random";
            return "random";
         case 35:
            s = "randomBar";
            return "randomBar";
         case 36:
            s = "ripple";
            return "ripple";
         case 37:
            s = "reveal";
            return "reveal";
         case 38:
            s = "sndAc";
            return "sndAc";
         case 39:
            s = "shred";
            return "shred";
         case 40:
            s = "split";
            return "split";
         case 41:
            s = "strips";
            return "strips";
         case 42:
            s = "switch";
            return "switch";
         case 43:
            s = "wedge";
            return "wedge";
         case 44:
            s = "wheel";
            return "wheel";
         case 45:
            s = "wipe";
            return "wipe";
         case 46:
            s = "wind";
            return "wind";
         case 47:
            s = "window";
            return "window";
         case 48:
            s = "warp";
            return "warp";
         case 49:
            s = "zoom";
            return "zoom";
         case 50:
         case 51:
         case 52:
         case 53:
            s = "prism";
            return "prism";
         case 54:
            s = "pan";
            return "pan";
         case 55:
            s = "vortex";
            return "vortex";
         case 56:
            s = "morph";
            return "morph";
         default:
            return s;
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
   }

   public Transition(TransitionType transitiontype) {
      this.spr_u201D_ = sprnxy.spr_u201D_;
      this.spr_u2031_ = transitiontype;
   }
}
