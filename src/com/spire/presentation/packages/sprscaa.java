package com.spire.presentation.packages;

@sprtea
public final class sprscaa {
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 6;
   public static final int spr_u2031_ = 3;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "sysClr";
         case 1:
            return "srgbClr";
         case 2:
            return "hslClr";
         case 3:
            return "prstClr";
         case 4:
            return "schemeClr";
         case 5:
            return "scrgbClr";
         default:
            return sprlyja.spr_u2156__u201C_/* $VF was: spr⅖“ */("{-E-A4@cz+K.K\u0000A/A1z:^&]cX\"B6Km");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "sysClr";
         case 1:
            return "srgbClr";
         case 2:
            return "hslClr";
         case 3:
            return "prstClr";
         case 4:
            return "schemeClr";
         case 5:
            return "scrgbClr";
         default:
            return sprizd.spr_u2156__u201C_/* $VF was: spr⅖“ */("h9V9R Swi?X:X\u0014R;R%i.M2NwK6Q\"Xy");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("sysClr".equals(s)) {
         return 0;
      } else if ("srgbClr".equals(s)) {
         return 1;
      } else if ("hslClr".equals(s)) {
         return 2;
      } else if ("prstClr".equals(s)) {
         return 3;
      } else if ("schemeClr".equals(s)) {
         return 4;
      } else if ("scrgbClr".equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(sprlyja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016@(@,Y-\u000e\u0017F&C&m,B,\\\u0017W3K0\u000e-O.Km"));
      }
   }
}
