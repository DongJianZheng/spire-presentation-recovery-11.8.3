package com.spire.presentation.packages;

import com.spire.presentation.FontAlignmentType;

public class spruys {
   public static sprvqz spr_u2031_;

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "auto";
      astring[1] = "t";
      astring[2] = "ctr";
      astring[3] = "b";
      astring[4] = "base";
      spr_u2031_ = new sprvqz(astring);
   }

   public static FontAlignmentType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return FontAlignmentType.getFontAlignmentTypeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   public static String spr_u00A9__u2555_/* $VF was: spr©╕ */(FontAlignmentType fontalignmenttype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(fontalignmenttype.getValue());
   }
}
