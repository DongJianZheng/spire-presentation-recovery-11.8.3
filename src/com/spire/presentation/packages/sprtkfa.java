package com.spire.presentation.packages;

import java.awt.Color;

public class sprtkfa {
   public static sprvna spr_u3027__u2019__uFEFF__u2014_/* $VF was: spr〧’﻿— */(boolean i) {
      int[] aint = sprsmfa.spr_u2516__u201D__uFEFF__u2014_/* $VF was: spr┖”﻿— */(256);
      int k;
      if (i) {
         k = 255;

         int j;
         for (int j1 = j = 0; j1 < 256; j1 = ++j) {
            int l1 = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2581__u2528_/* $VF was: spr▁┨ */(k, k, k));
            k--;
            aint[j] = l1;
         }
      } else {
         for (int l = k = 0; l < 256; l = k) {
            int k1 = k;
            int i1 = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2581__u2528_/* $VF was: spr▁┨ */(k, k, k));
            k++;
            aint[k1] = i1;
         }
      }

      return new spriofa(aint);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (3 ^ 5) << 4 ^ 5 << 1;
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 4;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static sprvna spr_u2530__u00AC__uFEFF__u2014_/* $VF was: spr┰¬﻿— */() {
      int[] aint1 = new int[256];
      boolean flag = true;
      aint1[0] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 0));
      aint1[1] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 0, 0));
      aint1[2] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 128, 0));
      aint1[3] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 128, 0));
      aint1[4] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 128));
      aint1[5] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 0, 128));
      aint1[6] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 128, 128));
      aint1[7] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 192, 192));
      aint1[8] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 160, 160));
      aint1[9] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 240, 240, 240));
      aint1[10] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 32, 0));
      aint1[11] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 32, 0));
      aint1[12] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 32, 0));
      aint1[13] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 32, 0));
      aint1[14] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 32, 0));
      aint1[15] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 32, 0));
      aint1[16] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 64, 0));
      aint1[17] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 64, 0));
      aint1[18] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 64, 0));
      aint1[19] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 64, 0));
      aint1[20] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 64, 0));
      aint1[21] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 64, 0));
      aint1[22] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 64, 0));
      aint1[23] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 64, 0));
      aint1[24] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 96, 0));
      aint1[25] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 96, 0));
      aint1[26] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 96, 0));
      aint1[27] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 96, 0));
      aint1[28] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 96, 0));
      aint1[29] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 96, 0));
      aint1[30] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 96, 0));
      aint1[31] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 96, 0));
      aint1[32] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 128, 0));
      aint1[33] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 128, 0));
      aint1[34] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 128, 0));
      aint1[35] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 128, 0));
      aint1[36] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 128, 0));
      aint1[37] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 128, 0));
      aint1[38] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 128, 0));
      aint1[39] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 128, 0));
      aint1[40] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 160, 0));
      aint1[41] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 160, 0));
      aint1[42] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 160, 0));
      aint1[43] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 160, 0));
      aint1[44] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 160, 0));
      aint1[45] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 160, 0));
      aint1[46] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 160, 0));
      aint1[47] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 160, 0));
      aint1[48] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 192, 0));
      aint1[49] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 192, 0));
      aint1[50] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 192, 0));
      aint1[51] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 192, 0));
      aint1[52] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 192, 0));
      aint1[53] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 192, 0));
      aint1[54] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 192, 0));
      aint1[55] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 192, 0));
      aint1[56] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 224, 0));
      aint1[57] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 224, 0));
      aint1[58] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 224, 0));
      aint1[59] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 224, 0));
      aint1[60] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 224, 0));
      aint1[61] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 224, 0));
      aint1[62] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 224, 0));
      aint1[63] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 224, 0));
      aint1[64] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 64));
      aint1[65] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 0, 64));
      aint1[66] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 0, 64));
      aint1[67] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 0, 64));
      aint1[68] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 0, 64));
      aint1[69] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 0, 64));
      aint1[70] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 0, 64));
      aint1[71] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 0, 64));
      aint1[72] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 32, 64));
      aint1[73] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 32, 64));
      aint1[74] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 32, 64));
      aint1[75] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 32, 64));
      aint1[76] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 32, 64));
      aint1[77] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 32, 64));
      aint1[78] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 32, 64));
      aint1[79] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 32, 64));
      aint1[80] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 64, 64));
      aint1[81] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 64, 64));
      aint1[82] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 64, 64));
      aint1[83] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 64, 64));
      aint1[84] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 64, 64));
      aint1[85] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 64, 64));
      aint1[86] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 64, 64));
      aint1[87] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 64, 64));
      aint1[88] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 96, 64));
      aint1[89] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 96, 64));
      aint1[90] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 96, 64));
      aint1[91] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 96, 64));
      aint1[92] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 96, 64));
      aint1[93] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 96, 64));
      aint1[94] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 96, 64));
      aint1[95] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 96, 64));
      aint1[96] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 128, 64));
      aint1[97] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 128, 64));
      aint1[98] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 128, 64));
      aint1[99] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 128, 64));
      aint1[100] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 128, 64));
      aint1[101] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 128, 64));
      aint1[102] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 128, 64));
      aint1[103] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 128, 64));
      aint1[104] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 160, 64));
      aint1[105] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 160, 64));
      aint1[106] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 160, 64));
      aint1[107] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 160, 64));
      aint1[108] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 160, 64));
      aint1[109] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 160, 64));
      aint1[110] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 160, 64));
      aint1[111] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 160, 64));
      aint1[112] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 192, 64));
      aint1[113] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 192, 64));
      aint1[114] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 192, 64));
      aint1[115] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 192, 64));
      aint1[116] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 192, 64));
      aint1[117] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 192, 64));
      aint1[118] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 192, 64));
      aint1[119] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 192, 64));
      aint1[120] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 224, 64));
      aint1[121] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 224, 64));
      aint1[122] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 224, 64));
      aint1[123] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 224, 64));
      aint1[124] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 224, 64));
      aint1[125] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 224, 64));
      aint1[126] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 224, 64));
      aint1[127] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 224, 64));
      aint1[128] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 128));
      aint1[129] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 0, 128));
      aint1[130] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 0, 128));
      aint1[131] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 0, 128));
      aint1[132] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 0, 128));
      aint1[133] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 0, 128));
      aint1[134] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 0, 128));
      aint1[135] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 0, 128));
      aint1[136] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 32, 128));
      aint1[137] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 32, 128));
      aint1[138] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 32, 128));
      aint1[139] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 32, 128));
      aint1[140] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 32, 128));
      aint1[141] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 32, 128));
      aint1[142] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 32, 128));
      aint1[143] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 32, 128));
      aint1[144] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 64, 128));
      aint1[145] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 64, 128));
      aint1[146] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 64, 128));
      aint1[147] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 64, 128));
      aint1[148] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 64, 128));
      aint1[149] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 64, 128));
      aint1[150] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 64, 128));
      aint1[151] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 64, 128));
      aint1[152] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 96, 128));
      aint1[153] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 96, 128));
      aint1[154] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 96, 128));
      aint1[155] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 96, 128));
      aint1[156] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 96, 128));
      aint1[157] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 96, 128));
      aint1[158] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 96, 128));
      aint1[159] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 96, 128));
      aint1[160] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 128, 128));
      aint1[161] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 128, 128));
      aint1[162] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 128, 128));
      aint1[163] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 128, 128));
      aint1[164] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 128, 128));
      aint1[165] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 128, 128));
      aint1[166] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 128, 128));
      aint1[167] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 128, 128));
      aint1[168] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 160, 128));
      aint1[169] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 160, 128));
      aint1[170] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 160, 128));
      aint1[171] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 160, 128));
      aint1[172] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 160, 128));
      aint1[173] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 160, 128));
      aint1[174] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 160, 128));
      aint1[175] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 160, 128));
      aint1[176] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 192, 128));
      aint1[177] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 192, 128));
      aint1[178] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 192, 128));
      aint1[179] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 192, 128));
      aint1[180] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 192, 128));
      aint1[181] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 192, 128));
      aint1[182] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 192, 128));
      aint1[183] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 192, 128));
      aint1[184] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 224, 128));
      aint1[185] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 224, 128));
      aint1[186] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 224, 128));
      aint1[187] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 224, 128));
      aint1[188] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 224, 128));
      aint1[189] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 224, 128));
      aint1[190] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 224, 128));
      aint1[191] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 224, 128));
      aint1[192] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 192));
      aint1[193] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 0, 192));
      aint1[194] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 0, 192));
      aint1[195] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 0, 192));
      aint1[196] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 0, 192));
      aint1[197] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 0, 192));
      aint1[198] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 0, 192));
      aint1[199] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 0, 192));
      aint1[200] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 32, 192));
      aint1[201] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 32, 192));
      aint1[202] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 32, 192));
      aint1[203] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 32, 192));
      aint1[204] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 32, 192));
      aint1[205] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 32, 192));
      aint1[206] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 32, 192));
      aint1[207] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 32, 192));
      aint1[208] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 64, 192));
      aint1[209] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 64, 192));
      aint1[210] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 64, 192));
      aint1[211] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 64, 192));
      aint1[212] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 64, 192));
      aint1[213] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 64, 192));
      aint1[214] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 64, 192));
      aint1[215] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 64, 192));
      aint1[216] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 96, 192));
      aint1[217] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 96, 192));
      aint1[218] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 96, 192));
      aint1[219] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 96, 192));
      aint1[220] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 96, 192));
      aint1[221] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 96, 192));
      aint1[222] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 96, 192));
      aint1[223] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 96, 192));
      aint1[224] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 128, 192));
      aint1[225] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 128, 192));
      aint1[226] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 128, 192));
      aint1[227] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 128, 192));
      aint1[228] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 128, 192));
      aint1[229] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 128, 192));
      aint1[230] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 128, 192));
      aint1[231] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 128, 192));
      aint1[232] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 160, 192));
      aint1[233] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 160, 192));
      aint1[234] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 160, 192));
      aint1[235] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 160, 192));
      aint1[236] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 160, 192));
      aint1[237] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 160, 192));
      aint1[238] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 160, 192));
      aint1[239] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 224, 160, 192));
      aint1[240] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 192, 192));
      aint1[241] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 32, 192, 192));
      aint1[242] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 64, 192, 192));
      aint1[243] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 96, 192, 192));
      aint1[244] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 192, 192));
      aint1[245] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 192, 192));
      aint1[246] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 251, 240));
      aint1[247] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 160, 160, 164));
      aint1[248] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 128, 128));
      aint1[249] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 0, 0));
      aint1[250] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 255, 0));
      aint1[251] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 255, 0));
      aint1[252] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 255));
      aint1[253] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 0, 255));
      aint1[254] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 255, 255));
      aint1[255] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 255, 255));
      int[] aint = aint1;
      return new spriofa(aint);
   }

   public static sprvna spr_u00AE__u201C__uFEFF__u2014_/* $VF was: spr®“﻿— */() {
      int[] aint1 = new int[2];
      boolean flag = true;
      aint1[0] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(Color.BLACK);
      aint1[1] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(Color.WHITE);
      int[] aint = aint1;
      return new spriofa(aint);
   }

   public static sprvna spr_uFE3C__u201C__uFEFF__u2014_/* $VF was: spr︼“﻿— */(boolean i) {
      int[] aint = sprsmfa.spr_u2516__u201D__uFEFF__u2014_/* $VF was: spr┖”﻿— */(16);
      short short1 = 255;
      byte b0 = -17;
      if (!i) {
         short1 = 0;
         b0 = 17;
      }

      int j;
      for (int k = j = 0; k < 16; k = j) {
         aint[j] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2581__u2528_/* $VF was: spr▁┨ */(short1, short1, short1));
         j++;
         short1 += b0;
      }

      return new spriofa(aint);
   }

   public static com.spire.presentation.packages.sprvna spr_u2514__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprtqea arg0, int arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("image")));
         throw recoveredValue2;
      }
      if (!(arg1 > 0)) {
         com.spire.presentation.packages.sprawja recoveredValue8 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprcgo.spr_u2156__u201C_((java.lang.String)(("itxhe\u007f\u007fYcobn"))))), (java.lang.String)((com.spire.presentation.packages.sprgho.spr_u2156__u201C_((java.lang.String)(("=|\f4\fz\u001df\u0000q\u001a4\n{\u001cz\u001d4\u001a|\u0006a\u0005pIv\f4\b4\u0019{\u001a}\u001d}\u001fqIz\u001cy\u000bq\u001b:"))))));
         throw recoveredValue8;
      }
      com.spire.presentation.packages.sprvna recoveredValue9 = ((com.spire.presentation.packages.sprtqea)(arg0)).spr_u2579__u2512_();
      if (!(recoveredValue9 == null)) {
         int[] recoveredValue10 = new int[arg1];
         int[] recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.sprvna recoveredValue12 = ((com.spire.presentation.packages.sprtqea)(arg0)).spr_u2579__u2512_();
         int recoveredValue13 = ((com.spire.presentation.packages.sprvna)(recoveredValue12)).spr_u322F__u20E0__u2018_();
         int recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(arg1), (int)(recoveredValue13));
         int recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprvna recoveredValue16 = ((com.spire.presentation.packages.sprtqea)(arg0)).spr_u2579__u2512_();
         int[] recoveredValue17 = ((com.spire.presentation.packages.sprvna)(recoveredValue16)).spr_u2557__u2019_();
         com.spire.presentation.packages.sprvvja recoveredValue18 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue17));
         com.spire.presentation.packages.sprvvja recoveredValue19 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue11));
         com.spire.presentation.packages.sprvvja.spr_u215D__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue18), (com.spire.presentation.packages.sprvvja)(recoveredValue19), (int)(recoveredValue15));
         com.spire.presentation.packages.spriofa recoveredValue21 = new com.spire.presentation.packages.spriofa((int[])(recoveredValue11));
         com.spire.presentation.packages.spriofa recoveredValue22 = recoveredValue21;
         return (com.spire.presentation.packages.sprvna)(recoveredValue21);
      }
      com.spire.presentation.packages.sprxmfa recoveredValue24 = new com.spire.presentation.packages.sprxmfa((com.spire.presentation.packages.sprtnfa)(null));
      com.spire.presentation.packages.sprxmfa recoveredValue25 = recoveredValue24;
      com.spire.presentation.packages.sprcrfa recoveredValue26 = ((com.spire.presentation.packages.sprtqea)(arg0)).spr_u2122__u2013_();
      com.spire.presentation.packages.sprcrfa recoveredValue27 = ((com.spire.presentation.packages.sprcrfa)(recoveredValue26)).spr_u215C__u2530_();
      ((com.spire.presentation.packages.sprtqea)(arg0)).spr_u244A__u2019_((com.spire.presentation.packages.sprcrfa)(recoveredValue27), (com.spire.presentation.packages.sprfwa)(recoveredValue25));
      com.spire.presentation.packages.spriofa recoveredValue30 = new com.spire.presentation.packages.spriofa((int[])((((com.spire.presentation.packages.sprxmfa)(recoveredValue25)).spr_u2157__u2019__uFEFF__u2014_((int)(arg1)))));
      com.spire.presentation.packages.spriofa recoveredValue31 = recoveredValue30;
      return (com.spire.presentation.packages.sprvna)(recoveredValue30);
   }

   public static sprvna spr_u2501__u201C__uFEFF__u2014_/* $VF was: spr━“﻿— */() {
      int[] aint1 = new int[16];
      boolean flag = true;
      aint1[0] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 0));
      aint1[1] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 0, 0));
      aint1[2] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 128, 0));
      aint1[3] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 128, 0));
      aint1[4] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 128));
      aint1[5] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 0, 128));
      aint1[6] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 128, 128));
      aint1[7] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 128, 128, 128));
      aint1[8] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 192, 192, 192));
      aint1[9] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 0, 0));
      aint1[10] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 255, 0));
      aint1[11] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 255, 0));
      aint1[12] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 255));
      aint1[13] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 0, 255));
      aint1[14] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 255, 255));
      aint1[15] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(sprlufa.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 255, 255));
      int[] aint = aint1;
      return new spriofa(aint);
   }
}
