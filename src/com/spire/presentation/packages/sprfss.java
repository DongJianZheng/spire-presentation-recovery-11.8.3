package com.spire.presentation.packages;

public class sprfss {
   private static sprvqz spr_u2031_;

   public static int spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s);
   }

   static {
      String[] astring = new String[16];
      boolean flag = true;
      astring[0] = "screen4x3";
      astring[1] = "letter";
      astring[2] = "A4";
      astring[3] = "35mm";
      astring[4] = "overhead";
      astring[5] = "banner";
      astring[6] = "custom";
      astring[7] = "ledger";
      astring[8] = "A3";
      astring[9] = "B4ISO";
      astring[10] = "B5ISO";
      astring[11] = "B4JIS";
      astring[12] = "B5JIS";
      astring[13] = "hagakiCard";
      astring[14] = "screen16x9";
      astring[15] = "screen16x10";
      spr_u2031_ = new sprvqz(astring);
   }

   public static String spr_u25CF__u2555_/* $VF was: spr●╕ */(int i) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(i);
   }
}
