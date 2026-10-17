package com.spire.presentation.packages;

import com.spire.presentation.LightingDirectionType;

public class sprxps {
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[8];
      boolean flag = true;
      astring[0] = "tl";
      astring[1] = "t";
      astring[2] = "tr";
      astring[3] = "r";
      astring[4] = "br";
      astring[5] = "b";
      astring[6] = "bl";
      astring[7] = "l";
      spr_u2031_ = new sprvqz(astring);
   }

   public static String spr_u2102__u2555_/* $VF was: sprℂ╕ */(LightingDirectionType lightingdirectiontype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(lightingdirectiontype.getValue());
   }

   public static LightingDirectionType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return LightingDirectionType.getLightingDirectionTypeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }
}
