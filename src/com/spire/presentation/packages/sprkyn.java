package com.spire.presentation.packages;

@sprtea
public final class sprkyn {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprrcy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u001b9\u0011");
         case 1:
            return sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010[8@");
         case 2:
            return sprrcy.spr_u2156__u201C_/* $VF was: spr⅖“ */("=:\u00150\u0011");
         default:
            return sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003Z=Z9C8\u0014\u0006W:f3G9A$W3`/D3\u0014 U:A3\u001a");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprrcy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u001b9\u0011");
         case 1:
            return sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010[8@");
         case 2:
            return sprrcy.spr_u2156__u201C_/* $VF was: spr⅖“ */("=:\u00150\u0011");
         default:
            return sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003Z=Z9C8\u0014\u0006W:f3G9A$W3`/D3\u0014 U:A3\u001a");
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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprrcy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u001b9\u0011").equals(s)) {
         return 0;
      } else if (sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010[8@").equals(s)) {
         return 1;
      } else if (sprrcy.spr_u2156__u201C_/* $VF was: spr⅖“ */("=:\u00150\u0011").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("a8_8[!Zvd5X\u0004Q%[#F5Q\u0002M&QvZ7Y3\u001a"));
      }
   }
}
