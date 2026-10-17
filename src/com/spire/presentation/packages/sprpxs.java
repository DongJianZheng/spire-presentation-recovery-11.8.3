package com.spire.presentation.packages;

import com.spire.presentation.VerticalTextType;

public class sprpxs {
   public static sprvqz spr_u2031_;

   static {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = "horz";
      astring[1] = "vert";
      astring[2] = "vert270";
      astring[3] = "wordArtVert";
      astring[4] = "eaVert";
      astring[5] = "mongolianVert";
      astring[6] = "wordArtVertRtl";
      spr_u2031_ = new sprvqz(astring);
   }

   public static String spr_u2518__u2554_/* $VF was: spr┘╔ */(VerticalTextType verticaltexttype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(verticaltexttype.getValue());
   }

   public static VerticalTextType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return VerticalTextType.getVerticalTextTypeValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }
}
