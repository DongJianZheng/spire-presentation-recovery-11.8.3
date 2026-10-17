package com.spire.presentation.packages;

import com.spire.presentation.LineCapStyle;

public class sprnzs {
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "rnd";
      astring[1] = "sq";
      astring[2] = "flat";
      spr_u2031_ = new sprvqz(astring);
   }

   public static LineCapStyle spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return LineCapStyle.getLineCapStyleFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   public static String spr_u257F__u2555_/* $VF was: spr╿╕ */(LineCapStyle linecapstyle) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(linecapstyle.getValue());
   }
}
