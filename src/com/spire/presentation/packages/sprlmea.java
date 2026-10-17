package com.spire.presentation.packages;

public final class sprlmea {
   private static final int spr_u201D_ = 35468;
   private static final int spr_u2031_ = 20091;

   public static int[][] spr_u2557__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╗﻿—﻿— */(int[] aint) {
      int[] aint3 = new int[16];
      int l4 = 1;
      int[] aint1 = aint3;
      int k1 = 0;
      int l1 = 0;

      for (int i4 = k1; i4 < 4; i4 = ++k1) {
         int i = aint[l1] + aint[l1 + 8];
         int j = aint[l1] - aint[l1 + 8];
         int i1 = aint[l1 + 4] * 35468 >> 16;
         int j1 = aint[l1 + 12] + (aint[l1 + 12] * 20091 >> 16);
         int k = i1 - j1;
         i1 = aint[l1 + 4] + (aint[l1 + 4] * 20091 >> 16);
         j1 = aint[l1 + 12] * 35468 >> 16;
         int l = i1 + j1;
         aint1[l1] = i + l;
         aint1[l1 + 12] = i - l;
         aint1[l1 + 4] = j + k;
         int k4 = l1 + 8;
         l4 = j - k;
         l1++;
         aint1[k4] = l4;
      }

      k1 = 0;
      int[][] aint2 = new int[4][4];
      int i2 = 0;
      int j2 = 0;

      for (int j4 = i2; j4 < 4; j4 = i2) {
         int k2 = aint1[j2 * 4] + aint1[j2 * 4 + 2];
         int l2 = aint1[j2 * 4] - aint1[j2 * 4 + 2];
         int k3 = aint1[j2 * 4 + 1] * 35468 >> 16;
         int l3 = aint1[j2 * 4 + 3] + (aint1[j2 * 4 + 3] * 20091 >> 16);
         int i3 = k3 - l3;
         k3 = aint1[j2 * 4 + 1] + (aint1[j2 * 4 + 1] * 20091 >> 16);
         l3 = aint1[j2 * 4 + 3] * 35468 >> 16;
         int j3 = k3 + l3;
         aint1[j2 * 4] = k2 + j3 + 4 >> 3;
         aint1[j2 * 4 + 3] = k2 - j3 + 4 >> 3;
         aint1[j2 * 4 + 1] = l2 + i3 + 4 >> 3;
         aint1[j2 * 4 + 2] = l2 - i3 + 4 >> 3;
         aint2[0][k1] = k2 + j3 + 4 >> 3;
         aint2[3][k1] = k2 - j3 + 4 >> 3;
         aint2[1][k1] = l2 + i3 + 4 >> 3;
         aint3 = aint2[2];
         l4 = l2 - i3 + 4 >> 3;
         j2++;
         i2++;
         aint3[k1] = l4;
         k1++;
      }

      return aint2;
   }

   public static int[][] spr_u2339__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌹﻿—﻿— */(int[] aint) {
      int[] aint3 = new int[16];
      int j4 = 1;
      int[] aint1 = aint3;
      int[][] aint2 = new int[4][4];
      int i2 = 0;
      int j2 = 0;

      for (int k3 = i2; k3 < 4; k3 = ++i2) {
         int i = aint[j2] + aint[j2 + 12];
         int j = aint[j2 + 4] + aint[j2 + 8];
         int k = aint[j2 + 4] - aint[j2 + 8];
         int l = aint[j2] - aint[j2 + 12];
         aint1[j2] = i + j;
         aint1[j2 + 4] = k + l;
         aint1[j2 + 8] = i - j;
         int i4 = j2 + 12;
         j4 = l - k;
         j2++;
         aint1[i4] = j4;
      }

      i2 = 0;
      byte b0 = 0;

      for (int l3 = i2; l3 < 4; l3 = ++i2) {
         int k2 = aint1[b0] + aint1[b0 + 3];
         int l2 = aint1[b0 + 1] + aint1[b0 + 2];
         int i3 = aint1[b0 + 1] - aint1[b0 + 2];
         int j3 = aint1[b0] - aint1[b0 + 3];
         int i1 = k2 + l2;
         int j1 = i3 + j3;
         int k1 = k2 - l2;
         int l1 = j3 - i3;
         aint1[b0] = i1 + 3 >> 3;
         aint1[b0 + 1] = j1 + 3 >> 3;
         aint1[b0 + 2] = k1 + 3 >> 3;
         aint1[b0 + 3] = l1 + 3 >> 3;
         aint2[0][i2] = i1 + 3 >> 3;
         aint2[1][i2] = j1 + 3 >> 3;
         aint2[2][i2] = k1 + 3 >> 3;
         aint3 = aint2[3];
         j4 = l1 + 3 >> 3;
         b0 += 4;
         aint3[i2] = j4;
      }

      return aint2;
   }
}
