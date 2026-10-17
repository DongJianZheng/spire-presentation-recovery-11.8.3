package com.spire.presentation.packages;

public abstract class sprknb {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 1;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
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

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      spryrb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint1);
      spryrb.spr_u2521__u2042_/* $VF was: spr┡⁂ */(aint, 8, aint1, 16);
      int i;
      int j = (i = spryrb.spr_u2510__u2042_/* $VF was: spr┐⁂ */(aint1, 8, aint1, 16)) + spryrb.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint1, 0, aint1, 8, 0);
      i += spryrb.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint1, 24, aint1, 16, j);
      int[] aint2 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      spryrb.spr_u2546__u2042_/* $VF was: spr╆⁂ */(aint, 8, aint, 0, aint2, 0);
      int[] aint3 = spryrb.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      spryrb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint2, aint3);
      i += sprrpb.spr_u2543__u203C_/* $VF was: spr╃‼ */(16, aint3, 0, aint1, 8);
      sprrpb.spr_u2587__u203C_/* $VF was: spr▇‼ */(32, i, aint1, 24);
   }

   public static void spr_u215E__u2042_/* $VF was: spr⅞⁂ */(int[] aint, int[] aint1, int[] aint2) {
      spryrb.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint2);
      spryrb.spr_u25A6__u2042_/* $VF was: spr▦⁂ */(aint, 8, aint1, 8, aint2, 16);
      int i;
      int j = (i = spryrb.spr_u2510__u2042_/* $VF was: spr┐⁂ */(aint2, 8, aint2, 16)) + spryrb.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint2, 0, aint2, 8, 0);
      i += spryrb.spr_u2102__u2042_/* $VF was: sprℂ⁂ */(aint2, 24, aint2, 16, j);
      int[] aint3 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      int[] aint4 = spryrb.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      boolean flag = spryrb.spr_u2546__u2042_/* $VF was: spr╆⁂ */(aint, 8, aint, 0, aint3, 0) != spryrb.spr_u2546__u2042_/* $VF was: spr╆⁂ */(aint1, 8, aint1, 0, aint4, 0);
      int[] aint5 = spryrb.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      spryrb.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint3, aint4, aint5);
      i += flag ? sprrpb.spr_u2529__u203B_/* $VF was: spr┩※ */(16, aint5, 0, aint2, 8) : sprrpb.spr_u2543__u203C_/* $VF was: spr╃‼ */(16, aint5, 0, aint2, 8);
      sprrpb.spr_u2587__u203C_/* $VF was: spr▇‼ */(32, i, aint2, 24);
   }
}
