package com.spire.presentation.packages;

import com.spire.presentation.TextVerticalOverflowType;

public class sprivs {
   private static sprvqz spr_u2031_;

   public static String spr_u2030__u2555_/* $VF was: spr‰╕ */(TextVerticalOverflowType textverticaloverflowtype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(textverticaloverflowtype.getValue());
   }

   public static TextVerticalOverflowType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return TextVerticalOverflowType.getTextVerticalOverflowTypeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "overflow";
      astring[1] = "ellipsis";
      astring[2] = "clip";
      spr_u2031_ = new sprvqz(astring);
   }
}
