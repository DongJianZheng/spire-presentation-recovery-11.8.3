package com.spire.presentation.packages;

@sprtea
public final class spruhn {
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 5;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 0;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b-\u0005").equals(s)) {
         return 0;
      } else if (sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u001f\u001b").equals(s)) {
         return 1;
      } else if (sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003-\u0015").equals(s)) {
         return 2;
      } else if (sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u001f\u0003").equals(s)) {
         return 3;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0017<\u00178\u000e9Y\u0013\u0010%\u001c4\r>\u00169Y9\u0018:\u001cy"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u001f\u0005k+k\u0013.1*\"'#");
         case 1:
            return sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005-\u001b");
         case 2:
            return sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u001f\u0015");
         case 3:
            return sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015-\u0003");
         default:
            return sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e9 9$ %w\u000f>92(#\"8%w=6'\".y");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b-\u0005Y+Y\u0013\u001c1\u0018\"\u0015#");
         case 1:
            return sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u001f\u001b");
         case 2:
            return sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003-\u0015");
         case 3:
            return sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u001f\u0003");
         default:
            return sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */(",9\u00129\u0016 \u0017w=>\u000b2\u001a#\u00108\u0017w\u000f6\u0015\"\u001cy");
      }
   }
}
