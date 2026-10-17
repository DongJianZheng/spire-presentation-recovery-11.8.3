package com.spire.presentation.packages;

@sprtea
public final class sprytn {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 3;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "MD5";
         case 1:
            return "SHA1";
         case 2:
            return "SHA256";
         case 3:
            return sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u001d=");
         default:
            return sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */("X4f4b-czN2h9f\u0017h.e5iz{;a/ht");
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

            return "MD5";
         case 1:
            return "SHA1";
         case 2:
            return "SHA256";
         case 3:
            return sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u001d=");
         default:
            return sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */("X4f4b-czN2h9f\u0017h.e5iz{;a/ht");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("MD5".equals(s)) {
         return 0;
      } else if ("SHA1".equals(s)) {
         return 1;
      } else if ("SHA256".equals(s)) {
         return 2;
      } else if (sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u001d=").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fc1c5z4-\u0019e?n1@?y2b>-4l7ht"));
      }
   }
}
