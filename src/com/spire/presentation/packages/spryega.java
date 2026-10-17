package com.spire.presentation.packages;

public class spryega {
   public static final int[] spr_u2031_;

   public static int spr_u250F__u2042__uFEFF__u2014_/* $VF was: spr┏⁂﻿— */(int i) {
      if (i < 0) {
         throw new sprquha(
            sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Q\u000ej\u0007m\u000e{\u0003|HjOz\u000ei\u000ez\u0006m\u00169\u0000o\nk\tu\u0000n\n}Ox\u0001}On\nw\u001b9\u0001|\bx\u001bp\u0019|A9,q\nz\u00049\u0003v\u000e}O\u007f\u000ez\u001bv\u001d5Oz\u000ei\u000ez\u0006m\u00169\u000ew\u000b9\u001bq\n9\fl\u001dk\nw\u001b9\u001cp\u0015|Ov\t9\u001bq\n9\u001bx\ru\n"
            )
         );
      }

      int j;
      for (int i1 = j = 0; i1 < spr_u2031_.length; i1 = ++j) {
         int k;
         if ((k = spr_u2031_[j]) >= i) {
            return k;
         }
      }

      for (int l = j = i | 1; l < Integer.MAX_VALUE; l = j) {
         if (spr_u2593__u2020_/* $VF was: spr▓† */(j)) {
            return j;
         }

         j += 2;
      }

      return i;
   }

   public static boolean spr_u2593__u2020_/* $VF was: spr▓† */(int i) {
      if ((i & 1) == 0) {
         return i == 2;
      }

      int j = (int)sprrgga.spr_u3004__u252D_/* $VF was: spr〄┭ */(i);

      byte b0;
      for (byte b1 = b0 = 3; b1 <= j; b1 = b0) {
         if (i % b0 == 0) {
            return false;
         }

         b0 += 2;
      }

      return true;
   }

   static {
      int[] aint = new int[72];
      boolean flag = true;
      aint[0] = 3;
      aint[1] = 7;
      aint[2] = 11;
      aint[3] = 17;
      aint[4] = 23;
      aint[5] = 29;
      aint[6] = 37;
      aint[7] = 47;
      aint[8] = 59;
      aint[9] = 71;
      aint[10] = 89;
      aint[11] = 107;
      aint[12] = 131;
      aint[13] = 163;
      aint[14] = 197;
      aint[15] = 239;
      aint[16] = 293;
      aint[17] = 353;
      aint[18] = 431;
      aint[19] = 521;
      aint[20] = 631;
      aint[21] = 761;
      aint[22] = 919;
      aint[23] = 1103;
      aint[24] = 1327;
      aint[25] = 1597;
      aint[26] = 1931;
      aint[27] = 2333;
      aint[28] = 2801;
      aint[29] = 3371;
      aint[30] = 4049;
      aint[31] = 4861;
      aint[32] = 5839;
      aint[33] = 7013;
      aint[34] = 8419;
      aint[35] = 10103;
      aint[36] = 12143;
      aint[37] = 14591;
      aint[38] = 17519;
      aint[39] = 21023;
      aint[40] = 25229;
      aint[41] = 30293;
      aint[42] = 36353;
      aint[43] = 43627;
      aint[44] = 52361;
      aint[45] = 62851;
      aint[46] = 75431;
      aint[47] = 90523;
      aint[48] = 108631;
      aint[49] = 130363;
      aint[50] = 156437;
      aint[51] = 187751;
      aint[52] = 225307;
      aint[53] = 270371;
      aint[54] = 324449;
      aint[55] = 389357;
      aint[56] = 467237;
      aint[57] = 560689;
      aint[58] = 672827;
      aint[59] = 807403;
      aint[60] = 968897;
      aint[61] = 1162687;
      aint[62] = 1395263;
      aint[63] = 1674319;
      aint[64] = 2009191;
      aint[65] = 2411033;
      aint[66] = 2893249;
      aint[67] = 3471899;
      aint[68] = 4166287;
      aint[69] = 4999559;
      aint[70] = 5999471;
      aint[71] = 7199369;
      spr_u2031_ = aint;
   }
}
