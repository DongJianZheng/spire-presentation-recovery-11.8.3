package com.spire.presentation.packages;

@sprtea
public final class sprywz {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int k1 = 4 << 4 ^ 2 << 1;
      int l1 = (2 ^ 5) << 3 ^ 2 ^ 5;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005d%n").equals(s)) {
         return 0;
      } else if ("Normal".equals(s)) {
         return 1;
      } else if (sprnjb.spr_u2156__u201C_/* $VF was: spr⅖“ */("-<\u0012:\t3").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^%`%d<ekO9d;H*{\u001bd8b?b$eke*f.%"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprnjb.spr_u2156__u201C_/* $VF was: spr⅖“ */(".2\u000e8");
         case 1:
            return "Normal";
         case 2:
            return sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006j9l\"e");
         default:
            return sprnjb.spr_u2156__u201C_/* $VF was: spr⅖“ */("53\u000b3\u000f*\u000e}$/\u000f-#<\u0010\r\u000f.\t)\t2\u000e}\u0016<\f(\u0005s");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005d%n");
         case 1:
            return "Normal";
         case 2:
            return sprnjb.spr_u2156__u201C_/* $VF was: spr⅖“ */("-<\u0012:\t3");
         default:
            return sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ee e$|%+\u000fy${\bj;[$x\"\u007f\"d%+=j'~.%");
      }
   }
}
