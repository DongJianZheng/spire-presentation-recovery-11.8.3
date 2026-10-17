package com.spire.presentation.packages;

public final class sprocaa {
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\fD\u0006");
         case 1:
            return sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wmrxp~cng");
         case 2:
            return sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("/E\u0014O\u0011I\u0002Y\u0006");
         case 3:
            return sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("[koqiA|rtv|n");
         case 4:
            return sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7C\u0017F\u0006I\u0002Y\u0006");
         default:
            return sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wsismjl=VxziDrppci\"kcqwx,");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 ^ 5;
      int l1 = 4 << 4 ^ 4 << 1;
      int i2 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\fD\u0006");
         case 1:
            return sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wmrxp~cng");
         case 2:
            return sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("/E\u0014O\u0011I\u0002Y\u0006");
         case 3:
            return sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("[koqiA|rtv|n");
         case 4:
            return sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7C\u0017F\u0006I\u0002Y\u0006");
         default:
            return sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wsismjl=VxziDrppci\"kcqwx,");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\fD\u0006").equals(s)) {
         return 0;
      } else if (sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wmrxp~cng").equals(s)) {
         return 1;
      } else if (sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("/E\u0014O\u0011I\u0002Y\u0006").equals(s)) {
         return 2;
      } else if (sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("[koqiA|rtv|n").equals(s)) {
         return 3;
      } else if (sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("7C\u0017F\u0006I\u0002Y\u0006").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hlvlrus\"Igev[moo|v=l|ox,"));
      }
   }
}
