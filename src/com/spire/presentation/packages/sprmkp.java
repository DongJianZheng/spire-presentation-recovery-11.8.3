package com.spire.presentation.packages;

@sprtea
public final class sprmkp {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprydf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ra$l,m");
         case 1:
            return "Left";
         case 2:
            return "Right";
         default:
            return sprimz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Stmtimh:Erghgyr\u007ftJiionouh:p{joc4");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprydf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ra$l,m");
         case 1:
            return "Left";
         case 2:
            return "Right";
         default:
            return sprimz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Stmtimh:Erghgyr\u007ftJiionouh:p{joc4");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprydf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ra$l,m").equals(s)) {
         return 0;
      } else if ("Left".equals(s)) {
         return 1;
      } else if ("Right".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprimz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ohqhuqt&Yn{t{enchVuusrsit&tgwc4"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }
}
