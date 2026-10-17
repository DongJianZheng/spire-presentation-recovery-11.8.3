package com.spire.presentation.packages;

public final class sprqdga {
   public static int spr_u00AC__u2046__uFEFF__u2014_/* $VF was: spr¬⁆﻿— */(int i, int j, double[][] adouble, int k) {
      int l = k;
      double d0 = -1.0;

      int i1;
      for (int j1 = i1 = k; j1 < i; j1 = ++i1) {
         double d1;
         if ((d1 = Math.abs(adouble[i1][k])) > d0 && d1 != 0.0) {
            d0 = d1;
            l = i1;
         }
      }

      if (adouble[l][k] == 0.0) {
         return -1;
      } else if (l != k) {
         spr_u2512__u2046__uFEFF__u2014_/* $VF was: spr┒⁆﻿— */(adouble[l], adouble[k], j);
         return l;
      } else {
         return 0;
      }
   }

   public static void spr_u2512__u2046__uFEFF__u2014_/* $VF was: spr┒⁆﻿— */(double[] adouble, double[] adouble1, int i) {
      int j;
      for (int k = j = 0; k < i; k = j) {
         double d0 = adouble[j];
         adouble[j] = adouble1[j];
         adouble1[j++] = d0;
      }
   }

   public static boolean spr_u21C7__u2046__uFEFF__u2014_/* $VF was: spr⇇⁆﻿— */(int i, int j, double[][] adouble, double[][] adouble1, double[][] adouble2) {
      double[][] adouble3 = new double[i][i + j];

      int k;
      for (int i5 = k = 0; i5 < i; i5 = ++k) {
         int l;
         for (int i2 = l = 0; i2 < i; i2 = l) {
            double[] adouble4 = adouble3[k];
            double[] adouble9 = adouble[k];
            int j5 = l;
            double d1 = adouble9[l];
            l++;
            adouble4[j5] = d1;
         }

         for (int j2 = l = 0; j2 < j; j2 = l) {
            double[] adouble5 = adouble3[k];
            int j4 = i + l;
            double d2 = adouble1[k][l];
            l++;
            adouble5[j4] = d2;
         }
      }

      int i1;
      for (int k2 = i1 = 0; k2 < i; k2 = ++i1) {
         if (spr_u00AC__u2046__uFEFF__u2014_/* $VF was: spr¬⁆﻿— */(i, i + j, adouble3, i1) < 0) {
            return false;
         }

         double d0 = adouble3[i1][i1];

         int k1;
         for (int l2 = k1 = i1; l2 < i + j; l2 = k1) {
            double[] adouble6 = adouble3[i1];
            int k4 = k1;
            double d3 = adouble6[k1] / d0;
            k1++;
            adouble6[k4] = d3;
         }

         for (int i3 = k = i1 + 1; i3 < i; i3 = ++k) {
            d0 = adouble3[k][i1];

            for (int j3 = k1 = i1; j3 < i + j; j3 = k1) {
               double[] adouble7 = adouble3[k];
               int l4 = k1;
               double d4 = adouble7[k1] - d0 * adouble3[i1][k1];
               k1++;
               adouble7[l4] = d4;
            }
         }
      }

      int j1;
      for (int k3 = i1 = 0; k3 < j; k3 = ++i1) {
         for (int l3 = j1 = i - 1; l3 >= 0; l3 = --j1) {
            adouble2[j1][i1] = adouble3[j1][i + i1];

            int l1;
            for (int i4 = l1 = j1 + 1; i4 < i; i4 = l1) {
               double[] adouble8 = adouble2[j1];
               double d5 = adouble2[j1][i1] - adouble3[j1][l1] * adouble2[l1][i1];
               l1++;
               adouble8[i1] = d5;
            }
         }
      }

      return true;
   }
}
