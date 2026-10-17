package com.spire.presentation.packages;

import com.spire.presentation.drawing.BlackWhiteMode;

public class sprqps {
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[11];
      boolean flag = true;
      astring[0] = "clr";
      astring[1] = "auto";
      astring[2] = "gray";
      astring[3] = "ltGray";
      astring[4] = "invGray";
      astring[5] = "grayWhite";
      astring[6] = "blackGray";
      astring[7] = "blackWhite";
      astring[8] = "black";
      astring[9] = "white";
      astring[10] = "hidden";
      spr_u2031_ = new sprvqz(astring);
   }

   public static BlackWhiteMode spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return BlackWhiteMode.getBlackWhiteModeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   public static String spr_u00AE__u2555_/* $VF was: spr®╕ */(BlackWhiteMode blackwhitemode) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(blackwhitemode.getValue());
   }
}
