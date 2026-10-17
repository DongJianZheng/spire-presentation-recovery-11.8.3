package com.spire.presentation.packages;

public abstract class sprwkh {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 1;
      int i2 = 5 << 4 ^ 4 << 1;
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

   public static void spr_u215E__u2042_/* $VF was: spr⅞⁂ */(int[] aint, int[] aint1, int[] aint2) {
      sprinh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint2);
      sprinh.spr_u25A6__u2042_/* $VF was: spr▦⁂ */(aint, 6, aint1, 6, aint2, 12);
      int i;
      int j = (i = sprinh.spr_u2510__u2042_/* $VF was: spr┐⁂ */(aint2, 6, aint2, 12)) + sprinh.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint2, 0, aint2, 6, 0);
      i += sprinh.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint2, 18, aint2, 12, j);
      int[] aint3 = sprinh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint4 = sprinh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      boolean flag = sprinh.spr_u2546__u2042_/* $VF was: spr╆⁂ */(aint, 6, aint, 0, aint3, 0) != sprinh.spr_u2546__u2042_/* $VF was: spr╆⁂ */(aint1, 6, aint1, 0, aint4, 0);
      int[] aint5 = sprinh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprinh.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint3, aint4, aint5);
      i += flag ? sprvih.spr_u2529__u203B_/* $VF was: spr┩※ */(12, aint5, 0, aint2, 6) : sprvih.spr_u2543__u203C_/* $VF was: spr╃‼ */(12, aint5, 0, aint2, 6);
      sprvih.spr_u2587__u203C_/* $VF was: spr▇‼ */(24, i, aint2, 18);
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      sprinh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint1);
      sprinh.spr_u2521__u2042_/* $VF was: spr┡⁂ */(aint, 6, aint1, 12);
      int i;
      int j = (i = sprinh.spr_u2510__u2042_/* $VF was: spr┐⁂ */(aint1, 6, aint1, 12)) + sprinh.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint1, 0, aint1, 6, 0);
      i += sprinh.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint1, 18, aint1, 12, j);
      int[] aint2 = sprinh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprinh.spr_u2546__u2042_/* $VF was: spr╆⁂ */(aint, 6, aint, 0, aint2, 0);
      int[] aint3 = sprinh.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      sprinh.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint2, aint3);
      i += sprvih.spr_u2543__u203C_/* $VF was: spr╃‼ */(12, aint3, 0, aint1, 6);
      sprvih.spr_u2587__u203C_/* $VF was: spr▇‼ */(24, i, aint1, 18);
   }
}
