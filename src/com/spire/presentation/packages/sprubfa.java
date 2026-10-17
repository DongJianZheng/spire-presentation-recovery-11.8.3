package com.spire.presentation.packages;

public class sprubfa {
   public static int[][] spr_u2553__u2026__uFEFF__u2014_/* $VF was: spr╓…﻿— */(int i, int j) {
      int[][] aint2 = new int[i][];
      boolean flag = true;
      int[][] aint = aint2;

      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = k;
         int[] aint1 = new int[j];
         boolean flag1 = true;
         k++;
         aint[i1] = aint1;
      }

      return aint;
   }

   public static void spr_u21A1__u2026__uFEFF__u2014_/* $VF was: spr↡…﻿— */(int[][][] aint, int[][] aint1, int i, int j) {
      int k;
      int l;
      for (int j1 = k = 0; j1 < aint1.length; j1 = ++k) {
         for (int i1 = l = 0; i1 < aint1[k].length; i1 = l) {
            int[] aint2 = aint[0][i + k];
            int k1 = j + l;
            int l1 = aint1[k][l];
            l++;
            aint2[k1] = l1;
         }
      }
   }

   public static byte[][] spr_u2502__u2026__uFEFF__u2014_/* $VF was: spr│…﻿— */(byte[] abyte) {
      int i;
      byte[][] abyte3 = new byte[i = (int)sprrgga.spr_u3004__u252D_/* $VF was: spr〄┭ */(abyte.length)][];
      byte b0 = 1;
      byte[][] abyte1 = abyte3;

      int j;
      for (int l = j = 0; l < i; l = ++j) {
         int i1 = 0;
         byte[] abyte4 = new byte[i];
         boolean flag = true;
         abyte1[j] = abyte4;

         for (int k = 0; i1 < i; i1 = k) {
            byte[] abyte2 = abyte1[j];
            int j1 = k;
            b0 = abyte[k * i + j];
            k++;
            abyte2[j1] = b0;
         }
      }

      return abyte1;
   }

   public static sprucfa[][] spr_u2103__u2026__uFEFF__u2014_/* $VF was: spr℃…﻿— */(int i, int j) {
      sprucfa[][] asprucfa2 = new sprucfa[i][];
      boolean flag = true;
      sprucfa[][] asprucfa = asprucfa2;

      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = k;
         sprucfa[] asprucfa1 = new sprucfa[j];
         boolean flag1 = true;
         k++;
         asprucfa[i1] = asprucfa1;
      }

      return asprucfa;
   }

   public static void spr_u253B__u2026__uFEFF__u2014_/* $VF was: spr┻…﻿— */(short[][][] ashort, short[][] ashort1, int i, int j) {
      int k;
      int l;
      for (int j1 = k = 0; j1 < ashort1.length; j1 = ++k) {
         for (int i1 = l = 0; i1 < ashort1[k].length; i1 = l) {
            short[] ashort2 = ashort[0][i + k];
            int k1 = j + l;
            short short1 = ashort1[k][l];
            l++;
            ashort2[k1] = short1;
         }
      }
   }

   public static short[][] spr_u253F__u2026__uFEFF__u2014_/* $VF was: spr┿…﻿— */(int i, int j) {
      short[][] ashort2 = new short[i][];
      boolean flag = true;
      short[][] ashort = ashort2;

      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = k;
         short[] ashort1 = new short[j];
         boolean flag1 = true;
         k++;
         ashort[i1] = ashort1;
      }

      return ashort;
   }

   public static sprucfa[][] spr_u251C__u2026__uFEFF__u2014_/* $VF was: spr├…﻿— */(sprucfa[][] asprucfa, int i, byte j) {
      sprucfa[][] asprucfa3 = new sprucfa[j & 0xFF][];
      boolean flag = true;
      sprucfa[][] asprucfa1 = asprucfa3;

      int k;
      for (int l = k = 0; l < (j & 0xFF); l = k) {
         int i1 = k;
         sprucfa[] asprucfa2 = asprucfa[i + k];
         k++;
         asprucfa1[i1] = asprucfa2;
      }

      return asprucfa1;
   }

   public static short[][][] spr_u25D0__u00B6__uFEFF__u2014_/* $VF was: spr◐¶﻿— */(short[][][] ashort, int i, int j, int k) {
      short[][][] ashort7 = new short[ashort.length][][];
      boolean flag = true;
      short[][][] ashort1 = ashort7;

      int l;
      for (int j1 = l = 0; j1 < ashort.length; j1 = ++l) {
         if (ashort[l] != null) {
            short[][] ashort3 = new short[k][];
            boolean flag1 = true;
            ashort1[l] = ashort3;

            int i1;
            for (int k1 = i1 = 0; k1 < k; k1 = i1) {
               short[][] ashort4 = ashort1[l];
               short[] ashort6 = new short[j];
               boolean flag2 = true;
               ashort4[i1] = ashort6;
               short[] ashort2 = ashort[l][i1];
               int l1 = i * sprnafa.spr_u201C_;
               short[] ashort5 = ashort1[l][i1];
               i1++;
               System.arraycopy(ashort2, l1, ashort5, 0, j);
            }
         }
      }

      return ashort1;
   }
}
