package com.spire.presentation.packages;

@sprtea
public final class sprzep {
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("#I\u0003S\u0003F\u0006");
         case 1:
            return "Normal";
         case 2:
            return sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("H~~u^hxzk~");
         case 3:
            return sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("$B\u000fC(^\u001eB\u0019");
         default:
            return sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nuputlu;Iw~_~xt\u007f~iHozo~;mzwn~5");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("#I\u0003S\u0003F\u0006");
         case 1:
            return "Normal";
         case 2:
            return sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("H~~u^hxzk~");
         case 3:
            return sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("$B\u000fC(^\u001eB\u0019");
         default:
            return sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nuputlu;Iw~_~xt\u007f~iHozo~;mzwn~5");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("#I\u0003S\u0003F\u0006").equals(s)) {
         return 0;
      } else if ("Normal".equals(s)) {
         return 1;
      } else if (sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("H~~u^hxzk~").equals(s)) {
         return 2;
      } else if (sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("$B\u000fC(^\u001eB\u0019").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nuputlu;Iw~_~xt\u007f~iHozo~;uzv~5"));
      }
   }
}
