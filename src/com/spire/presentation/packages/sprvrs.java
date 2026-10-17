package com.spire.presentation.packages;

import com.spire.presentation.TextStrikethroughType;

public class sprvrs {
   private static sprvqz spr_u2031_;

   public static String spr_uFE3B__u2555_/* $VF was: spr︻╕ */(TextStrikethroughType textstrikethroughtype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(textstrikethroughtype.getValue());
   }

   public static TextStrikethroughType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return TextStrikethroughType.getTextStrikethroughTypeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "noStrike";
      astring[1] = "sngStrike";
      astring[2] = "dblStrike";
      spr_u2031_ = new sprvqz(astring);
   }
}
