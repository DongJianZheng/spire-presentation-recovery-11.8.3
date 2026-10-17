package com.spire.presentation.packages;

import com.spire.presentation.drawing.SchemeColor;

public class sprhat {
   public static sprvqz spr_u2031_;

   static {
      String[] astring = new String[17];
      boolean flag = true;
      astring[0] = "bg1";
      astring[1] = "tx1";
      astring[2] = "bg2";
      astring[3] = "tx2";
      astring[4] = "accent1";
      astring[5] = "accent2";
      astring[6] = "accent3";
      astring[7] = "accent4";
      astring[8] = "accent5";
      astring[9] = "accent6";
      astring[10] = "hlink";
      astring[11] = "folHlink";
      astring[12] = "phClr";
      astring[13] = "dk1";
      astring[14] = "lt1";
      astring[15] = "dk2";
      astring[16] = "lt2";
      spr_u2031_ = new sprvqz(astring);
   }

   public static SchemeColor spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return SchemeColor.getSchemeColorFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   public static String spr_u232B__u2555_/* $VF was: spr⌫╕ */(SchemeColor schemecolor) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(schemecolor.getValue());
   }
}
