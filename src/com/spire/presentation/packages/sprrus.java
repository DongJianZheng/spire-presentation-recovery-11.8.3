package com.spire.presentation.packages;

import com.spire.presentation.drawing.PenAlignmentType;

public class sprrus {
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "ctr";
      astring[1] = "in";
      spr_u2031_ = new sprvqz(astring);
   }

   public static PenAlignmentType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return PenAlignmentType.getPenAlignmentTypeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   public static String spr_u2020__u2555_/* $VF was: spr†╕ */(PenAlignmentType penalignmenttype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(penalignmenttype.getValue());
   }
}
