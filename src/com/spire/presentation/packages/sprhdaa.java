package com.spire.presentation.packages;

@sprtea
public final class sprhdaa {
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = -1;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 0;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case -1:

            return sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0006\u0007\u0002\u0014\u000f\u0015");
         case 0:
            return sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */(">w<w)d/f&");
         case 1:
            return sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0013");
         case 2:
            return "MATH";
         case 3:
            return sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("`+d,w:\u007f#");
         default:
            return sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016/(/,6-a\u000f \u0017$\u001b\f,%&a5 /4&o");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("*s(w;z:").equals(s)) {
         return -1;
      } else if (sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0002\u0013\u0002\u0006\u0011\u0000\u0013\t").equals(s)) {
         return 0;
      } else if (sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("z<").equals(s)) {
         return 1;
      } else if ("MATH".equals(s)) {
         return 2;
      } else if (sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0004\u0011\u0003\u0002\u0015\n\f").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */(";X\u0005X\u0001A\u0000\u0016\"W:S6{\u0001R\u000b\u0016\u0000W\u0003S@"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 4 << 1;
      int k1 = (3 ^ 5) << 3 ^ 1;
      int l1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case -1:

            return sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u0006\u0007\u0002\u0014\u000f\u0015");
         case 0:
            return sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */(">w<w)d/f&");
         case 1:
            return sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0013");
         case 2:
            return "MATH";
         case 3:
            return sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("`+d,w:\u007f#");
         default:
            return sprrio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016/(/,6-a\u000f \u0017$\u001b\f,%&a5 /4&o");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = 0;
      aint[2] = 1;
      aint[3] = 2;
      aint[4] = 3;
      return aint;
   }
}
