package com.spire.presentation.packages;

@sprtea
public final class sprfwz {
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 255;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 255;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("uVWL]");
         case 1:
            return sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000074\u0013'%2");
         case 2:
            return sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("wJYUX@LvWW]U@");
         case 255:
            return sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\".34");
         default:
            return sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("pZNZJCK\u0014f\\DFDWQQWwD@@SJF\\\u0014SUIA@\u001a");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007%%?/").equals(s)) {
         return 0;
      } else if (sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("rDF`UV@").equals(s)) {
         return 1;
      } else if (sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00059+&*3>\u0005%$/&2").equals(s)) {
         return 2;
      } else if (sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{Q\\@F").equals(s)) {
         return 255;
      } else {
         throw new IllegalArgumentException(sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00138-8)!(v\u0005>'$'5234\u0015'\"#1)$?v(7+3h"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("uVWL]");
         case 1:
            return sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000074\u0013'%2");
         case 2:
            return sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("wJYUX@LvWW]U@");
         case 255:
            return sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\".34");
         default:
            return sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("pZNZJCK\u0014f\\DFDWQQWwD@@SJF\\\u0014SUIA@\u001a");
      }
   }
}
