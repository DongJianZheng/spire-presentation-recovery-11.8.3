package com.spire.presentation.packages;

@sprtea
public final class sprsvo {
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Left";
         case 1:
            return "Right";
         case 2:
            return sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("7-\u001a<\u0011:");
         default:
            return sprxcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("|6B6F/Gxj7E-D6h4@?G5L6]\fP(Lx_9E-Lv");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Left".equals(s)) {
         return 0;
      } else if ("Right".equals(s)) {
         return 1;
      } else if (sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("7-\u001a<\u0011:").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprxcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rG3G7^6\t\u001bF4\\5G\u0019E1N6D=G,}!Y=\t6H5Lv"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Left";
         case 1:
            return "Right";
         case 2:
            return sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("7-\u001a<\u0011:");
         default:
            return sprxcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("|6B6F/Gxj7E-D6h4@?G5L6]\fP(Lx_9E-Lv");
      }
   }
}
