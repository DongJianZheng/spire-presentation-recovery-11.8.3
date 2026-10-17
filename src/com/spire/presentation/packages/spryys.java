package com.spire.presentation.packages;

import com.spire.presentation.TextCapType;

public class spryys {
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = "small";
      astring[2] = "all";
      spr_u2031_ = new sprvqz(astring);
   }

   public static TextCapType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return TextCapType.getTextCapTypeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   public static String spr_u2326__u2555_/* $VF was: spr⌦╕ */(TextCapType textcaptype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(textcaptype.getValue());
   }
}
