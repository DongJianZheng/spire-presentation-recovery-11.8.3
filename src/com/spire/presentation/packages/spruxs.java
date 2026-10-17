package com.spire.presentation.packages;

import com.spire.presentation.TileFlipMode;

public class spruxs {
   private static sprvqz spr_u2031_;

   public static TileFlipMode spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return TileFlipMode.getTileFlipModeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   public static String spr_u222F__u2554_/* $VF was: spr∯╔ */(TileFlipMode tileflipmode) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(tileflipmode.getValue());
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = "x";
      astring[2] = "y";
      astring[3] = "xy";
      spr_u2031_ = new sprvqz(astring);
   }
}
