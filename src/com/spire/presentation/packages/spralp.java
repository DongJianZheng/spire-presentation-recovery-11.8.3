package com.spire.presentation.packages;

@sprtea
public class spralp {
   public static double[] spr_u201D__u2520_/* $VF was: spr”┠ */(sprwbp sprwbp) {
      int i = sprwbp.spr_u2447__u2528_/* $VF was: spr⑇┨ */();
      double[] adouble1 = new double[3];
      boolean flag = true;
      double[] adouble = adouble1;

      int j;
      for (int k = j = 2; k >= 0; k = j) {
         adouble[j] = spr_u257D__u2527_/* $VF was: spr╽┧ */(i & 0xFF);
         j--;
         i >>= 8;
      }

      return adouble;
   }

   public static double spr_u257D__u2527_/* $VF was: spr╽┧ */(int i) {
      double d0;
      if ((d0 = i / 255.0) < 0.0) {
         return 0.0;
      } else if (d0 <= 0.04045) {
         return d0 / 12.92;
      } else {
         return d0 <= 1.0 ? sprrgga.spr_u258C__u2042__uFEFF__u2014_/* $VF was: spr▌⁂﻿— */((d0 + 0.055) / 1.055, 2.4) : 1.0;
      }
   }

   public static int spr_u252B__u2527_/* $VF was: spr┫┧ */(double d0) {
      double d1 = 0.0;
      double d2;
      double d3;
      return spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */(
         (
               d0 < 0.0
                  ? (d1 = 0.0)
                  : (
                     d0 <= 0.0031308
                        ? (d2 = d0 * 12.92)
                        : (d0 < 1.0 ? 1.055 * sprrgga.spr_u258C__u2042__uFEFF__u2014_/* $VF was: spr▌⁂﻿— */(d0, 0.4166666666666667) - 0.055 : (d3 = 1.0))
                  )
            )
            * 255.0
      );
   }

   public static sprwbp spr_u2535__u2520_/* $VF was: spr┵┠ */(double[] adouble) {
      int i = 255;
      double[] adouble1 = adouble;
      int j = adouble.length;

      int k;
      for (int i1 = k = 0; i1 < j; i1 = k) {
         double d0 = adouble1[k];
         int l;
         i1 = l = i << 8;
         k++;
         i = i1 | spr_u252B__u2527_/* $VF was: spr┫┧ */(d0);
      }

      return new sprwbp(i);
   }
}
