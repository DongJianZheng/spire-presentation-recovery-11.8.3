package com.spire.presentation.packages;

import com.spire.presentation.TabAlignmentType;

public class sprdws {
   public static sprvqz spr_u2031_;

   public static String spr_u2155__u2555_/* $VF was: spr⅕╕ */(TabAlignmentType tabalignmenttype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(tabalignmenttype.getValue());
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "l";
      astring[1] = "ctr";
      astring[2] = "r";
      astring[3] = "dec";
      spr_u2031_ = new sprvqz(astring);
   }

   public static TabAlignmentType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return TabAlignmentType.getTabAlignmentTypeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }
}
