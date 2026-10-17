package com.spire.presentation.packages;

@sprtea
public final class sprakp {
   public static final int spr_u00B6_ = 1;
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 7;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 5;
   public static final int spr_u2031_ = 6;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007f'l");
         case 1:
            return spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016K%V ");
         case 2:
            return sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z=l(e=a");
         case 3:
            return spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013P6T8W3");
         case 4:
            return sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u007f(e");
         case 5:
            return spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("v'\\9");
         case 6:
            return sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n|:}&d");
         default:
            return spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("l9R9V Ww}%u>W2|9]\u0003@'\\wO6U\"\\y");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007f'l").equals(s)) {
         return 0;
      } else if (spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016K%V ").equals(s)) {
         return 1;
      } else if (sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z=l(e=a").equals(s)) {
         return 2;
      } else if (spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013P6T8W3").equals(s)) {
         return 3;
      } else if (sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u007f(e").equals(s)) {
         return 4;
      } else if (spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("v'\\9").equals(s)) {
         return 5;
      } else if (sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n|:}&d").equals(s)) {
         return 6;
      } else {
         throw new IllegalArgumentException(spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002W<W8N9\u0019\u0013K\u001bP9\\\u0012W3m.I2\u00199X:\\y"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 3;
      int k1 = (2 ^ 5) << 3 ^ 2;
      int l1 = (3 ^ 5) << 4 ^ 2 << 1;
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
         case 0:

            return sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007f'l");
         case 1:
            return spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016K%V ");
         case 2:
            return sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z=l(e=a");
         case 3:
            return spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013P6T8W3");
         case 4:
            return sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u007f(e");
         case 5:
            return spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("v'\\9");
         case 6:
            return sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n|:}&d");
         default:
            return spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("l9R9V Ww}%u>W2|9]\u0003@'\\wO6U\"\\y");
      }
   }
}
