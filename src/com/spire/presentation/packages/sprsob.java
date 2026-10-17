package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprsob {
   private static final int spr_u201D_ = 511;
   public static final int[] spr_u2031_;

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      int[] aint = sprrpb.spr_u2554__u2042_/* $VF was: spr╔⁂ */(521, biginteger);
      if (sprrpb.spr_u257B__u2042_/* $VF was: spr╻⁂ */(17, aint, spr_u2031_)) {
         sprrpb.spr_u2247__u203C_/* $VF was: spr≇‼ */(17, aint);
      }

      return aint;
   }

   public static void spr_u2584__u203B_/* $VF was: spr▄※ */(int[] aint, int[] aint1) {
      int i = aint[32];
      int j;
      if ((j = (sprrpb.spr_u25CD__u203C_/* $VF was: spr◍‼ */(16, aint, 16, 9, i, aint1, 0) >>> 23) + (i >>> 9) + sprrpb.spr_u252E__u203C_/* $VF was: spr┮‼ */(16, aint, aint1)) > 511
         || j == 511 && sprrpb.spr_u257B__u2042_/* $VF was: spr╻⁂ */(16, aint1, spr_u2031_)) {
         j = j + sprrpb.spr_u21C6__u203C_/* $VF was: spr⇆‼ */(16, aint1) & 511;
      }

      aint1[16] = j;
   }

   public static void spr_u2594__u203B_/* $VF was: spr▔※ */(int[] aint, int[] aint1) {
      sprknb.spr_u2327__u203B_/* $VF was: spr⌧※ */(aint, aint1);
      int i = aint[16];
      aint1[32] = sprrpb.spr_u257A__u203B_/* $VF was: spr╺※ */(16, i << 1, aint, 0, aint1, 16) + i * i;
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      int[] aint2 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(33);
      spr_u2594__u203B_/* $VF was: spr▔※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
   }

   public static void spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      int i;
      if ((i = sprrpb.spr_u2102__u203B_/* $VF was: sprℂ※ */(16, aint, aint1, aint2) + aint[16] + aint1[16]) > 511
         || i == 511 && sprrpb.spr_u257B__u2042_/* $VF was: spr╻⁂ */(16, aint2, spr_u2031_)) {
         i = i + sprrpb.spr_u21C6__u203C_/* $VF was: spr⇆‼ */(16, aint2) & 511;
      }

      aint2[16] = i;
   }

   public static void spr_u2515__u203C_/* $VF was: spr┕‼ */(int[] aint, int[] aint1) {
      if (sprrpb.spr_u2578__u2042_/* $VF was: spr╸⁂ */(17, aint)) {
         sprrpb.spr_u2247__u203C_/* $VF was: spr≇‼ */(17, aint1);
      } else {
         sprrpb.spr_u2580__u203C_/* $VF was: spr▀‼ */(17, spr_u2031_, aint, aint1);
      }
   }

   public static void spr_u2534__u203C_/* $VF was: spr┴‼ */(int[] aint, int i, int[] aint1) {
      int[] aint2 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(33);
      spr_u2594__u203B_/* $VF was: spr▔※ */(aint, aint2);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);

      while (--i > 0) {
         spr_u2594__u203B_/* $VF was: spr▔※ */(aint1, aint2);
         spr_u2584__u203B_/* $VF was: spr▄※ */(aint2, aint1);
      }
   }

   public static void spr_uFEFF__u2014__u2030_/* $VF was: spr﻿—‰ */(int[] aint) {
      int i = aint[16];
      int j;
      if ((j = sprrpb.spr_u2594__u203C_/* $VF was: spr▔‼ */(16, i >>> 9, aint) + (i & 511)) > 511 || j == 511 && sprrpb.spr_u257B__u2042_/* $VF was: spr╻⁂ */(16, aint, spr_u2031_)) {
         j = j + sprrpb.spr_u21C6__u203C_/* $VF was: spr⇆‼ */(16, aint) & 511;
      }

      aint[16] = j;
   }

   public static void spr_u2501__u203C_/* $VF was: spr━‼ */(int[] aint, int[] aint1, int[] aint2) {
      sprknb.spr_u215E__u2042_/* $VF was: spr⅞⁂ */(aint, aint1, aint2);
      int i = aint[16];
      int j = aint1[16];
      aint2[32] = sprrpb.spr_u2122__u203C_/* $VF was: spr™‼ */(16, i, aint1, j, aint, aint2, 16) + i * j;
   }

   public static void spr_u2542__u203C_/* $VF was: spr╂‼ */(int[] aint, int[] aint1, int[] aint2) {
      int i;
      if ((i = sprrpb.spr_u2580__u203C_/* $VF was: spr▀‼ */(16, aint, aint1, aint2) + aint[16] - aint1[16]) < 0) {
         i = i + sprrpb.spr_u25A2__u203C_/* $VF was: spr▢‼ */(16, aint2) & 511;
      }

      aint2[16] = i;
   }

   static {
      int[] aint = new int[17];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = -1;
      aint[2] = -1;
      aint[3] = -1;
      aint[4] = -1;
      aint[5] = -1;
      aint[6] = -1;
      aint[7] = -1;
      aint[8] = -1;
      aint[9] = -1;
      aint[10] = -1;
      aint[11] = -1;
      aint[12] = -1;
      aint[13] = -1;
      aint[14] = -1;
      aint[15] = -1;
      aint[16] = 511;
      spr_u2031_ = aint;
   }

   public static void spr_u2512__u203C_/* $VF was: spr┒‼ */(int[] aint, int[] aint1) {
      int i;
      if ((i = sprrpb.spr_u3181__u203B_/* $VF was: sprㆁ※ */(16, aint, aint1) + aint[16]) > 511 || i == 511 && sprrpb.spr_u257B__u2042_/* $VF was: spr╻⁂ */(16, aint1, spr_u2031_)) {
         i = i + sprrpb.spr_u21C6__u203C_/* $VF was: spr⇆‼ */(16, aint1) & 511;
      }

      aint1[16] = i;
   }

   public static void spr_u253A__u203C_/* $VF was: spr┺‼ */(int[] aint, int[] aint1) {
      int i = aint[16];
      int j = sprrpb.spr_u2526__u203C_/* $VF was: spr┦‼ */(16, aint, i << 23, aint1) | i << 1;
      aint1[16] = j & 511;
   }

   public static void spr_u258E__u203B_/* $VF was: spr▎※ */(int[] aint, int[] aint1) {
      int i = aint[16];
      int j = sprrpb.spr_u2444__u203C_/* $VF was: spr⑄‼ */(16, aint, i, aint1);
      aint1[16] = i >>> 1 | j >>> 23;
   }

   public static void spr_u258D__u203C_/* $VF was: spr▍‼ */(int[] aint, int[] aint1, int[] aint2) {
      int[] aint3;
      int[] aint4 = aint3 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(33);
      spr_u2501__u203C_/* $VF was: spr━‼ */(aint, aint1, aint3);
      spr_u2584__u203B_/* $VF was: spr▄※ */(aint4, aint2);
   }
}
