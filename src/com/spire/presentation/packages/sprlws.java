package com.spire.presentation.packages;

import com.spire.presentation.RectangleAlignment;

public class sprlws {
   public static sprvqz spr_u2031_;

   public static RectangleAlignment spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return RectangleAlignment.getRectangleAlignmentFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   static {
      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = "tl";
      astring[1] = "t";
      astring[2] = "tr";
      astring[3] = "l";
      astring[4] = "ctr";
      astring[5] = "r";
      astring[6] = "bl";
      astring[7] = "b";
      astring[8] = "br";
      spr_u2031_ = new sprvqz(astring);
   }

   public static String spr_u2159__u2555_/* $VF was: spr⅙╕ */(RectangleAlignment rectanglealignment) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(rectanglealignment.getValue());
   }
}
