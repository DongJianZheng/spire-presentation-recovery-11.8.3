package com.spire.presentation.packages;

import com.spire.presentation.TextUnderlineType;

public class sprsqs {
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[18];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = "words";
      astring[2] = "sng";
      astring[3] = "dbl";
      astring[4] = "heavy";
      astring[5] = "dotted";
      astring[6] = "dottedHeavy";
      astring[7] = "dash";
      astring[8] = "dashHeavy";
      astring[9] = "dashLong";
      astring[10] = "dashLongHeavy";
      astring[11] = "dotDash";
      astring[12] = "dotDashHeavy";
      astring[13] = "dotDotDash";
      astring[14] = "dotDotDashHeavy";
      astring[15] = "wavy";
      astring[16] = "wavyHeavy";
      astring[17] = "wavyDbl";
      spr_u2031_ = new sprvqz(astring);
   }

   public static String spr_u2530__u2555_/* $VF was: spr┰╕ */(TextUnderlineType textunderlinetype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(textunderlinetype.getValue());
   }

   public static TextUnderlineType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return TextUnderlineType.getTextUnderlineTypeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }
}
