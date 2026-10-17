package com.spire.presentation.packages;

@sprtea
public class spryxp {
   private static int[] spr_u2031_;

   public static int spr_u25A6__u2523_/* $VF was: spr▦┣ */(long i, int j) {
      long k = i / j;
      if (i % j != 0L) {
         k++;
      }

      return (int)k;
   }

   public static int spr_u2542__u252B_/* $VF was: spr╂┫ */(double d0) {
      return (int)((long)d0);
   }

   @sprtea
   public static float spr_u25CD__u2523_/* $VF was: spr◍┣ */(float... afloat) {
      float f = Float.MAX_VALUE;

      int i;
      for (int j = i = 0; j < afloat.length; j = i) {
         f = sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(f, afloat[i++]);
      }

      return f;
   }

   public static int spr_u252D__u252B_/* $VF was: spr┭┫ */(long i, int j) {
      return spr_u25A6__u2523_/* $VF was: spr▦┣ */(i, j) * j;
   }

   public static boolean spr_u251E__u2523_/* $VF was: spr┞┣ */(float f, float f1) {
      return f < f1 || spr_u2515__u2523_/* $VF was: spr┕┣ */(f, f1);
   }

   public static boolean spr_u201C__u252B_/* $VF was: spr“┫ */(float f, float f1, float f2) {
      return sprrgga.spr_u21A0__u203B__uFEFF__u2014_/* $VF was: spr↠※﻿— */(f - f1) < sprrgga.spr_u21A0__u203B__uFEFF__u2014_/* $VF was: spr↠※﻿— */(f2);
   }

   public static double spr_u258B__u2523_/* $VF was: spr▋┣ */(double d0) {
      return (180.0 / Math.PI) * d0;
   }

   public static boolean spr_u2523__u252B_/* $VF was: spr┣┫ */(float f, float f1, float f2) {
      return f < f1 || spr_u201C__u252B_/* $VF was: spr“┫ */(f, f1, f2);
   }

   public static int spr_u2584__u2523_/* $VF was: spr▄┣ */(int i, int j) {
      int k;
      if ((k = i % j) == 0) {
         boolean flag1 = false;
         return 0;
      } else if (k >= j / 2) {
         byte b0 = -1;
         return -1;
      } else {
         boolean flag = true;
         return 1;
      }
   }

   public static boolean spr_u2541__u2523_/* $VF was: spr╁┣ */(float f) {
      return sprrgga.spr_u21A0__u203B__uFEFF__u2014_/* $VF was: spr↠※﻿— */(f) < Float.MIN_VALUE;
   }

   public static boolean spr_u2538__u2523_/* $VF was: spr┸┣ */(double d0, double d1) {
      return d0 > d1 || spr_u201D__u252B_/* $VF was: spr”┫ */(d0, d1);
   }

   public static boolean spr_u2593__u2020_/* $VF was: spr▓† */(int i) {
      if ((i & 1) != 0) {
         int j = (int)sprrgga.spr_u3004__u252D_/* $VF was: spr〄┭ */(i);

         byte b0;
         for (byte b1 = b0 = 3; b1 <= j; b1 = b0) {
            if (i % b0 == 0) {
               return false;
            }

            b0 += 2;
         }

         return true;
      } else {
         return i == 2;
      }
   }

   public static boolean spr_u25D1__u2523_/* $VF was: spr◑┣ */(double d0, double d1, double d2) {
      return sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(d0 - d1) < sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(d2);
   }

   public static int spr_u2553__u252B_/* $VF was: spr╓┫ */(double d0) {
      return (int)d0;
   }

   public static boolean spr_u253C__u2523_/* $VF was: spr┼┣ */(long i) {
      return (i & 1L) != 0L;
   }

   public static double spr_u2447__u252B_/* $VF was: spr⑇┫ */(double d0, double d1, double d2) {
      return sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(d0, d1), d2);
   }

   public static int spr_u2327__u252B_/* $VF was: spr⌧┫ */(int i, int j) {
      int k = i / j;
      boolean flag = spr_u2584__u2523_/* $VF was: spr▄┣ */(i, j) < 0;
      if (flag) {
         k++;
      }

      return k;
   }

   public static double spr_u2594__u2523_/* $VF was: spr▔┣ */(double d0) {
      return (Math.PI / 180.0) * d0;
   }

   public static double[] spr_u2516__u252B_/* $VF was: spr┖┫ */(double[] adouble, double[] adouble1) {
      int i;
      double[] adouble3 = new double[i = adouble1.length];
      boolean flag = true;
      double[] adouble2 = adouble3;

      int j;
      for (int k = j = 0; k < adouble.length; k = j) {
         int l = j / i;
         double d0 = adouble2[j / i] + adouble[j] * adouble1[j % i];
         j++;
         adouble2[l] = d0;
      }

      return adouble2;
   }

   public static float[] spr_u246B__u2523_/* $VF was: spr⑫┣ */(sprqgp sprqgp) {
      double d0;
      if (spr_u2536__u2523_/* $VF was: spr┶┣ */(d0 = sprqgp.spr_u2538__u2527_/* $VF was: spr┸┧ */())) {
         return null;
      }

      double d1;
      double d2;
      double d5;
      if (spr_u2541__u2523_/* $VF was: spr╁┣ */(sprqgp.spr_u2539__u2527_/* $VF was: spr┹┧ */())) {
         d1 = 90.0;
         d2 = -sprqgp.spr_u2578__u2520_/* $VF was: spr╸┠ */();
         d5 = d0;
      } else {
         d1 = sprrgga.spr_u2444__u203B__uFEFF__u2014_/* $VF was: spr⑄※﻿— */(-sprqgp.spr_u2578__u2520_/* $VF was: spr╸┠ */() / sprqgp.spr_u2539__u2527_/* $VF was: spr┹┧ */());
         d2 = sprqgp.spr_u2539__u2527_/* $VF was: spr┹┧ */() / sprrgga.spr_u2513__u2042__uFEFF__u2014_/* $VF was: spr┓⁂﻿— */(d1);
         d1 = spr_u258B__u2523_/* $VF was: spr▋┣ */(d1);
         d5 = d0;
      }

      double d3 = d5 / d2;
      double d4 = (
            sprqgp.spr_u254B__u2527_/* $VF was: spr╋┧ */() * sprqgp.spr_u2578__u2520_/* $VF was: spr╸┠ */() + sprqgp.spr_u2534__u2520_/* $VF was: spr┴┠ */() * sprqgp.spr_u2539__u2527_/* $VF was: spr┹┧ */()
         )
         / d0;
      float[] afloat = new float[6];
      boolean flag = true;
      afloat[0] = (float)d3;
      afloat[1] = (float)d2;
      afloat[2] = (float)d4;
      afloat[3] = (float)d1;
      afloat[4] = sprqgp.spr_u251F__u2520_/* $VF was: spr┟┠ */();
      afloat[5] = sprqgp.spr_u2505__u2527_/* $VF was: spr┅┧ */();
      return afloat;
   }

   public static boolean spr_u3004__u2523_/* $VF was: spr〄┣ */(double d0) {
      return spr_u201D__u252B_/* $VF was: spr”┫ */(d0, -Double.MAX_VALUE);
   }

   public static short spr_u251A__u2523_/* $VF was: spr┚┣ */(double d0) {
      return (short)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0);
   }

   public static double spr_u222C__u252B_/* $VF was: spr∬┫ */(double d0) {
      if (sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(d0) > 360.0) {
         d0 %= 360.0;
      }

      if (d0 < 0.0) {
         d0 += 360.0;
      }

      return d0;
   }

   public static boolean spr_u2021__u252B_/* $VF was: spr‡┫ */(double d0, double d1, double d2) {
      return d0 > d1 || spr_u25D1__u2523_/* $VF was: spr◑┣ */(d0, d1, d2);
   }

   public static int spr_u2525__u2523_/* $VF was: spr┥┣ */(int i, sprgvja[] asprgvja) {
      if (i < asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
         return 0;
      }

      int j = asprgvja.length;
      int k;
      int l1 = k = 1;

      while (true) {
         if (l1 >= j) {
            l1 = k;
            break;
         }

         if (asprgvja[k - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() >= asprgvja[k].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
            throw new IllegalArgumentException(sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("lC]\u000bYYJJA\u000bWM\u0018[WBV_K\u000bQX\u0018LQ]]E\u0018BVHWYJN[_TR\u0016"));
         }

         if (i < asprgvja[k].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
            l1 = k;
            break;
         }

         l1 = ++k;
      }

      if (l1 == j) {
         k--;
      }

      int l = asprgvja[k - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      int i1 = asprgvja[k].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      int j1 = asprgvja[k - 1].spr_u3181_();
      int k1 = asprgvja[k].spr_u3181_();
      return j1 + (i - l) * (k1 - j1) / (i1 - l);
   }

   public static boolean spr_u2046__u252B_/* $VF was: spr⁆┫ */(double d0, double d1) {
      return d0 < d1 || spr_u201D__u252B_/* $VF was: spr”┫ */(d0, d1);
   }

   public static boolean spr_u2536__u2523_/* $VF was: spr┶┣ */(double d0) {
      return sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(d0) < Double.MIN_VALUE;
   }

   public static boolean spr_u322F__u20E0__u2523_/* $VF was: spr㈯⃠┣ */(double d0, double d1, double d2) {
      return d0 < d1 || spr_u25D1__u2523_/* $VF was: spr◑┣ */(d0, d1, d2);
   }

   public static int spr_u2156__u2523_/* $VF was: spr⅖┣ */(double d0) {
      return (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0);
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

   public static int spr_u2580__u2523_/* $VF was: spr▀┣ */(int i) {
      int j = 1;

      for (int k = i; k > 1; k = --i) {
         j *= i;
      }

      return j;
   }

   public static boolean spr_u2515__u2523_/* $VF was: spr┕┣ */(float f, float f1) {
      float f2 = 1.0E-10F;
      return spr_u201C__u252B_/* $VF was: spr“┫ */(f, f1, f2);
   }

   public static int spr_u215A__u2523_/* $VF was: spr⅚┣ */(double d0, boolean i) {
      return sprpkja.spr_u252F__u2444__uFEFF__u2014_/* $VF was: spr┯⑄﻿— */((long)d0, (boolean)i);
   }

   public static int spr_u25A7__u2523_/* $VF was: spr▧┣ */(int i) {
      sprpop.spr_u25A9__u2523_/* $VF was: spr▩┣ */(i, "min");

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

   public static boolean spr_u2500__u252B_/* $VF was: spr─┫ */(double... adouble) {
      int i;
      for (int j = i = 0; j < adouble.length; j = ++i) {
         if (!spr_u2536__u2523_/* $VF was: spr┶┣ */(adouble[i])) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u2550__u2523_/* $VF was: spr═┣ */(float f, float f1) {
      return f > f1 || spr_u2515__u2523_/* $VF was: spr┕┣ */(f, f1);
   }

   public static boolean spr_u201D__u252B_/* $VF was: spr”┫ */(double d0, double d1) {
      double d2 = 1.0E-10;
      return spr_u25D1__u2523_/* $VF was: spr◑┣ */(d0, d1, d2);
   }

   @sprtea
   public static float spr_u2512__u252B_/* $VF was: spr┒┫ */(float... afloat) {
      float f = -Float.MAX_VALUE;

      int i;
      for (int j = i = 0; j < afloat.length; j = i) {
         f = sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(f, afloat[i++]);
      }

      return f;
   }

   public static float spr_u253A__u2523_/* $VF was: spr┺┣ */(float f, float f1, float f2) {
      return sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(f, f1), f2);
   }

   public static boolean spr_u2121__u2523_/* $VF was: spr℡┣ */(double d0) {
      return d0 >= 0.0;
   }
}
