package com.spire.presentation.packages;

@sprtea
public final class sprjkaa {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 0;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprkro.spr_u2156__u201C_/* $VF was: spr⅖“ */("wOS\u0000_\u0000gEEAVLW");
         case 1:
            return "Bottom";
         default:
            return sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006;8;<\"=u\u001e4'=\u00050!!:629\u0019  !:3:62!::=u%4? 6{");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprkro.spr_u2156__u201C_/* $VF was: spr⅖“ */("wOS\u0000_\u0000gEEAVLW");
         case 1:
            return "Bottom";
         default:
            return sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006;8;<\"=u\u001e4'=\u00050!!:629\u0019  !:3:62!::=u%4? 6{");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Top".equals(s)) {
         return 0;
      } else if ("Bottom".equals(s)) {
         return 1;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprkro.spr_u2156__u201C_/* $VF was: spr⅖“ */("vNHNLWM\u0000nAWHuEQTJCBLiUPTJFJCBTJOM\u0000MANE\r"));
      }
   }
}
