package com.spire.presentation.packages;

public final class sprhhaa {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("$1\u0007&\u000f6\u000f ");
         case 1:
            return sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("o2A+H3H#");
         case 2:
            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("$+&-\u00190");
         default:
            return sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012C,C(Z)\r\u000bD4Y\u0013T7Hg[&A2Hi");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("$1\u0007&\u000f6\u000f ");
         case 1:
            return sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("o2A+H3H#");
         case 2:
            return spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("$+&-\u00190");
         default:
            return sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012C,C(Z)\r\u000bD4Y\u0013T7Hg[&A2Hi");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("$1\u0007&\u000f6\u000f ").equals(s)) {
         return 0;
      } else if (sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("o2A+H3H#").equals(s)) {
         return 1;
      } else if (spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("$+&-\u00190").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprsyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("x)F)B0Cga.^3y>]\"\r)L*Hi"));
      }
   }
}
