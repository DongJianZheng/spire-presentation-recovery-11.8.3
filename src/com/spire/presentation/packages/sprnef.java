package com.spire.presentation.packages;

import java.security.SecureRandom;

@sprtea
public class sprnef {
   public static final int spr_u222E_ = 5224;
   private static final int spr_u232C_ = 3;
   private static final int spr_u224B_ = 1024;
   private static final int spr_uFE34_ = 32;
   private static int spr_u2042_ = 3;
   private static final int spr_u2030_ = 19;
   private static final int spr_uFE3C_ = 29;
   private static final int spr_u2023_ = 13632409;
   private static final int spr_u2013_ = 32;
   private static final int spr_uFEFF__u2014_ = 524287;
   private static final int spr_u00AC_ = 554;
   private static final int spr_uFE3B_ = 554;
   private static final int spr_u203B_ = 554;
   private static final int spr_u00A7_ = 1048575;
   private static final int spr_u2046_ = 108;
   private static int spr_u2122_ = 56;
   private static final int spr_u2021_ = 554;
   public static final int spr_u2022_ = 2592;
   private static final int spr_u00AE_ = 4;
   private static final int spr_u00A9_ = 32;
   private static final int spr_u2019_ = 8;
   private static final int spr_u00B6_ = 25;
   private static final int spr_u201C_ = 22;
   private static final int spr_u2018_ = 32;
   private static final int spr_u2020_ = 343576577;
   private static final int spr_u2026_ = 30;
   public static final int spr_u203C_ = 14880;
   private static final long spr_u201D_ = 2205847551L;
   private static final int spr_u2031_ = 40;

   public static void spr_u00AC__u222E_/* $VF was: spr¬∮ */(int[] aint, short[] ashort, byte[] abyte, int i) {
      byte b0 = 0;
      short short1 = 0;
      short[] ashort2 = new short[1024];
      short short2 = 1;
      short[] ashort1 = ashort2;
      byte[] abyte1 = new byte[168];
      int[] aint1;
      sprtaf.spr_u201C__u222E_/* $VF was: spr“∮ */(abyte1, 0, 168, short1++, abyte, i, 32);
      sproze.spr_u2326__u201D_/* $VF was: spr⌦” */(ashort1, (short)0);

      int k;
      for (int l = k = 0; l < 25; l = k) {
         if (b0 > 165) {
            sprtaf.spr_u201C__u222E_/* $VF was: spr“∮ */(abyte1, 0, 168, short1++, abyte, i, 32);
            b0 = 0;
         }

         int j = (abyte1[b0] << 8 | abyte1[b0 + 1] & 255) & 1023;
         if (ashort1[j] == 0) {
            if ((abyte1[b0 + 2] & 1) == 1) {
               aint1 = aint;
               ashort1[j] = -1;
            } else {
               ashort1[j] = 1;
               aint1 = aint;
            }

            aint1[k] = j;
            int i1 = k;
            short2 = ashort1[j];
            k++;
            ashort[i1] = short2;
         }

         b0 += 3;
      }
   }

   @sprtea
   public static void spr_u2018__u222E_/* $VF was: spr‘∮ */(byte[] abyte, int i, byte[] abyte1, int j, int[] aint) {
      byte b0 = 0;

      byte b1;
      for (byte b2 = b1 = 0; b2 < 640; b2 = b1) {
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 0, aint[b0] & 1048575 | aint[b0 + 1] << 20);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 1, aint[b0 + 1] >>> 12 & 0xFF | (aint[b0 + 2] & 1048575) << 8 | aint[b0 + 3] << 28);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 2, aint[b0 + 3] >>> 4 & 65535 | aint[b0 + 4] << 16);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 3, aint[b0 + 4] >>> 16 & 15 | (aint[b0 + 5] & 1048575) << 4 | aint[b0 + 6] << 24);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 4, aint[b0 + 6] >>> 8 & 4095 | aint[b0 + 7] << 12);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 5, aint[b0 + 8] & 1048575 | aint[b0 + 9] << 20);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 6, aint[b0 + 9] >>> 12 & 0xFF | (aint[b0 + 10] & 1048575) << 8 | aint[b0 + 11] << 28);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 7, aint[b0 + 11] >>> 4 & 65535 | aint[b0 + 12] << 16);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 8, aint[b0 + 12] >>> 16 & 15 | (aint[b0 + 13] & 1048575) << 4 | aint[b0 + 14] << 24);
         int k = aint[b0 + 14] >>> 8 & 4095;
         int l = aint[b0 + 15];
         b0 += 16;
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 9, k | l << 12);
         b1 += 10;
      }

      System.arraycopy(abyte1, j, abyte, i + 2560, 32);
   }

   @sprtea
   public static void spr_u251C__u222E_/* $VF was: spr├∮ */(byte[] abyte, int[] aint, byte[] abyte1, int i) {
      byte b0 = 0;

      byte b1;
      for (byte b2 = b1 = 0; b2 < 3712; b2 = b1) {
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 0, aint[b0] | aint[b0 + 1] << 29);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 1, aint[b0 + 1] >> 3 | aint[b0 + 2] << 26);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 2, aint[b0 + 2] >> 6 | aint[b0 + 3] << 23);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 3, aint[b0 + 3] >> 9 | aint[b0 + 4] << 20);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 4, aint[b0 + 4] >> 12 | aint[b0 + 5] << 17);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 5, aint[b0 + 5] >> 15 | aint[b0 + 6] << 14);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 6, aint[b0 + 6] >> 18 | aint[b0 + 7] << 11);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 7, aint[b0 + 7] >> 21 | aint[b0 + 8] << 8);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 8, aint[b0 + 8] >> 24 | aint[b0 + 9] << 5);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 9, aint[b0 + 9] >> 27 | aint[b0 + 10] << 2 | aint[b0 + 11] << 31);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 10, aint[b0 + 11] >> 1 | aint[b0 + 12] << 28);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 11, aint[b0 + 12] >> 4 | aint[b0 + 13] << 25);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 12, aint[b0 + 13] >> 7 | aint[b0 + 14] << 22);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 13, aint[b0 + 14] >> 10 | aint[b0 + 15] << 19);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 14, aint[b0 + 15] >> 13 | aint[b0 + 16] << 16);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 15, aint[b0 + 16] >> 16 | aint[b0 + 17] << 13);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 16, aint[b0 + 17] >> 19 | aint[b0 + 18] << 10);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 17, aint[b0 + 18] >> 22 | aint[b0 + 19] << 7);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 18, aint[b0 + 19] >> 25 | aint[b0 + 20] << 4);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 19, aint[b0 + 20] >> 28 | aint[b0 + 21] << 1 | aint[b0 + 22] << 30);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 20, aint[b0 + 22] >> 2 | aint[b0 + 23] << 27);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 21, aint[b0 + 23] >> 5 | aint[b0 + 24] << 24);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 22, aint[b0 + 24] >> 8 | aint[b0 + 25] << 21);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 23, aint[b0 + 25] >> 11 | aint[b0 + 26] << 18);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 24, aint[b0 + 26] >> 14 | aint[b0 + 27] << 15);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 25, aint[b0 + 27] >> 17 | aint[b0 + 28] << 12);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 26, aint[b0 + 28] >> 20 | aint[b0 + 29] << 9);
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 27, aint[b0 + 29] >> 23 | aint[b0 + 30] << 6);
         int j = aint[b0 + 30] >> 26;
         int k = aint[b0 + 31];
         b0 += 32;
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 28, j | k << 3);
         b1 += 29;
      }

      System.arraycopy(abyte1, i, abyte, 14848, 32);
   }

   public static int spr_u2553__u222E_/* $VF was: spr╓∮ */(byte[] abyte, byte[] abyte1, SecureRandom securerandom) {
      int i = 0;
      int[] aint5;
      byte[] abyte2 = new byte[32];
      boolean flag = true;
      byte[] abyte3 = new byte[224];
      flag = true;
      aint5 = new int[1024];
      flag = true;
      int[] aint = aint5;
      aint5 = new int[4096];
      flag = true;
      int[] aint1 = aint5;
      aint5 = new int[4096];
      flag = true;
      int[] aint2 = aint5;
      aint5 = new int[4096];
      flag = true;
      int[] aint3 = aint5;
      aint5 = new int[1024];
      flag = true;
      int[] aint4 = aint5;
      int l = 0;
      securerandom.nextBytes(abyte2);
      sprtaf.spr_u2510__u222E_/* $VF was: spr┐∮ */(abyte3, 0, 224, abyte2, 0, 32);

      for (int j = 0; l < 4; l = ++j) {
         do {
            sprlcf.spr_u253C__u222E_/* $VF was: spr┼∮ */(++i, abyte3, j * 32, aint1, j * 1024);
         } while (spr_u254B__u222E_/* $VF was: spr╋∮ */(aint1, j * 1024, 554));
      }

      do {
         sprlcf.spr_u253C__u222E_/* $VF was: spr┼∮ */(++i, abyte3, 128, aint, 0);
      } while (spr_u254B__u222E_/* $VF was: spr╋∮ */(aint, 0, 554));

      int i1 = 0;
      sprhye.spr_u3028__u222D_/* $VF was: spr〨∭ */(aint2, abyte3, 160);
      sprhye.spr_u2547__u222E_/* $VF was: spr╇∮ */(aint4, aint);

      for (int k = 0; i1 < 4; i1 = k) {
         sprhye.spr_u21AE__u222E_/* $VF was: spr↮∮ */(aint3, k * 1024, aint2, k * 1024, aint4);
         sprhye.spr_u232C__u222E_/* $VF was: spr⌬∮ */(aint3, k * 1024, aint3, k * 1024, aint1, k++ * 1024);
      }

      spr_u251C__u222E_/* $VF was: spr├∮ */(abyte, aint3, abyte3, 160);
      spr_u2583__u222E_/* $VF was: spr▃∮ */(abyte1, aint, aint1, abyte3, 160, abyte);
      return 0;
   }

   public static int spr_u203C__u222E_/* $VF was: spr‼∮ */(byte[] abyte, byte[] abyte1, int i, int j, byte[] abyte2, SecureRandom securerandom) {
      int[] aint10;
      byte[] abyte3 = new byte[32];
      boolean flag2 = true;
      byte[] abyte4 = new byte[32];
      flag2 = true;
      byte[] abyte5 = new byte[144];
      flag2 = true;
      aint10 = new int[25];
      flag2 = true;
      int[] aint = aint10;
      int[] aint8;
      short[] ashort = new short[25];
      flag2 = true;
      aint8 = new int[1024];
      flag2 = true;
      int[] aint1 = aint8;
      aint8 = new int[1024];
      flag2 = true;
      int[] aint2 = aint8;
      aint8 = new int[1024];
      flag2 = true;
      int[] aint3 = aint8;
      aint8 = new int[1024];
      flag2 = true;
      int[] aint4 = aint8;
      aint8 = new int[4096];
      flag2 = true;
      int[] aint5 = aint8;
      aint8 = new int[4096];
      flag2 = true;
      int[] aint6 = aint8;
      aint8 = new int[4096];
      flag2 = true;
      int[] aint7 = aint8;
      int l = 0;
      boolean flag = false;
      System.arraycopy(abyte2, 5152, abyte5, 0, 32);
      int[] aint9;
      byte[] abyte6 = new byte[32];
      flag2 = true;
      securerandom.nextBytes(abyte6);
      System.arraycopy(abyte6, 0, abyte5, 32, 32);
      sprtaf.spr_u2510__u222E_/* $VF was: spr┐∮ */(abyte5, 64, 40, abyte1, 0, j);
      sprtaf.spr_u2510__u222E_/* $VF was: spr┐∮ */(abyte4, 0, 32, abyte5, 0, abyte5.length - 40);
      System.arraycopy(abyte2, 5184, abyte5, abyte5.length - 40, 40);
      aint9 = aint1;
      sprhye.spr_u3028__u222D_/* $VF was: spr〨∭ */(aint7, abyte2, 5120);

      while (true) {
         spr_u2544__u222E_/* $VF was: spr╄∮ */(aint9, abyte4, 0, ++l);
         int j1 = 0;
         sprhye.spr_u2547__u222E_/* $VF was: spr╇∮ */(aint2, aint1);

         for (int k = 0; j1 < 4; j1 = k) {
            sprhye.spr_u21AE__u222E_/* $VF was: spr↮∮ */(aint5, k * 1024, aint7, k++ * 1024, aint2);
         }

         spr_u2339__u222E_/* $VF was: spr⌹∮ */(abyte3, 0, aint5, abyte5, 64);
         spr_u00AC__u222E_/* $VF was: spr¬∮ */(aint, ashort, abyte3, 0);
         sprhye.spr_u2501__u222E_/* $VF was: spr━∮ */(aint3, 0, abyte2, 0, aint, ashort);
         sprhye.spr_u2584__u222E_/* $VF was: spr▄∮ */(aint4, aint1, aint3);
         if (spr_u222E__u222E_/* $VF was: spr∮∮ */(aint4)) {
            aint9 = aint1;
         } else {
            int i1;
            int k1 = i1 = 0;

            while (true) {
               boolean flag1;
               if (k1 < 4) {
                  sprhye.spr_u2501__u222E_/* $VF was: spr━∮ */(aint6, i1 * 1024, abyte2, 1024 * (i1 + 1), aint, ashort);
                  sprhye.spr_u257C__u222E_/* $VF was: spr╼∮ */(aint5, i1 * 1024, aint5, i1 * 1024, aint6, i1 * 1024);
                  if (!(flag = spr_u232E__u222E_/* $VF was: spr⌮∮ */(aint5, i1 * 1024))) {
                     k1 = ++i1;
                     continue;
                  }

                  flag1 = flag;
               } else {
                  flag1 = flag;
               }

               if (!flag1) {
                  spr_u2018__u222E_/* $VF was: spr‘∮ */(abyte, 0, abyte3, 0, aint4);
                  return 0;
               }

               aint9 = aint1;
               break;
            }
         }
      }
   }

   public static int spr_u2513__u222E_/* $VF was: spr┓∮ */(byte[] abyte, byte[] abyte1, int i, int j, byte[] abyte2) {
      int[] aint8;
      byte[] abyte3 = new byte[32];
      boolean flag1 = true;
      byte[] abyte4 = new byte[32];
      flag1 = true;
      byte[] abyte5 = new byte[32];
      flag1 = true;
      byte[] abyte6 = new byte[80];
      flag1 = true;
      aint8 = new int[25];
      flag1 = true;
      int[] aint = aint8;
      int[] aint7;
      short[] ashort = new short[25];
      flag1 = true;
      aint7 = new int[4096];
      flag1 = true;
      int[] aint1 = aint7;
      aint7 = new int[4096];
      flag1 = true;
      int[] aint2 = aint7;
      aint7 = new int[4096];
      flag1 = true;
      int[] aint3 = aint7;
      aint7 = new int[4096];
      flag1 = true;
      int[] aint4 = aint7;
      aint7 = new int[1024];
      flag1 = true;
      int[] aint5 = aint7;
      aint7 = new int[1024];
      flag1 = true;
      int[] aint6 = aint7;
      boolean flag = false;
      if (j != 2592) {
         return -1;
      }

      spr_u2042__u222E_/* $VF was: spr⁂∮ */(abyte3, aint5, abyte1, i);
      if (spr_u224C__u222E_/* $VF was: spr≌∮ */(aint5)) {
         return -2;
      }

      spr_u258C__u222D_/* $VF was: spr▌∭ */(aint1, abyte5, 0, abyte2);
      sprtaf.spr_u2510__u222E_/* $VF was: spr┐∮ */(abyte6, 0, 40, abyte, 0, abyte.length);
      int l = 0;
      sprtaf.spr_u2510__u222E_/* $VF was: spr┐∮ */(abyte6, 40, 40, abyte2, 0, 14848);
      sprhye.spr_u3028__u222D_/* $VF was: spr〨∭ */(aint3, abyte5, 0);
      spr_u00AC__u222E_/* $VF was: spr¬∮ */(aint, ashort, abyte3, 0);
      sprhye.spr_u2547__u222E_/* $VF was: spr╇∮ */(aint6, aint5);

      for (int k = 0; l < 4; l = k) {
         sprhye.spr_u2529__u222D_/* $VF was: spr┩∭ */(aint4, k * 1024, aint1, k * 1024, aint, ashort);
         sprhye.spr_u21AE__u222E_/* $VF was: spr↮∮ */(aint2, k * 1024, aint3, k * 1024, aint6);
         sprhye.spr_u2522__u222E_/* $VF was: spr┢∮ */(aint2, k * 1024, aint2, k * 1024, aint4, k++ * 1024);
      }

      spr_u2339__u222E_/* $VF was: spr⌹∮ */(abyte4, 0, aint2, abyte6, 0);
      return !spr_u258B__u222D_/* $VF was: spr▋∭ */(abyte3, 0, abyte4, 0, 32) ? -3 : 0;
   }

   @sprtea
   public static void spr_u2042__u222E_/* $VF was: spr⁂∮ */(byte[] abyte, int[] aint, byte[] abyte1, int i) {
      byte b0 = 0;

      byte b1;
      for (byte b2 = b1 = 0; b2 < 1024; b2 = b1) {
         int j = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 0);
         int k = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 1);
         int l = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 2);
         int i1 = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 3);
         int j1 = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 4);
         int k1 = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 5);
         int l1 = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 6);
         int i2 = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 7);
         int j2 = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 8);
         int k2 = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 9);
         aint[b1] = j << 12 >> 12;
         aint[b1 + 1] = j >>> 20 | k << 24 >> 12;
         aint[b1 + 2] = k << 4 >> 12;
         aint[b1 + 3] = k >>> 28 | l << 16 >> 12;
         aint[b1 + 4] = l >>> 16 | i1 << 28 >> 12;
         aint[b1 + 5] = i1 << 8 >> 12;
         aint[b1 + 6] = i1 >>> 24 | j1 << 20 >> 12;
         aint[b1 + 7] = j1 >> 12;
         aint[b1 + 8] = k1 << 12 >> 12;
         aint[b1 + 9] = k1 >>> 20 | l1 << 24 >> 12;
         aint[b1 + 10] = l1 << 4 >> 12;
         aint[b1 + 11] = l1 >>> 28 | i2 << 16 >> 12;
         aint[b1 + 12] = i2 >>> 16 | j2 << 28 >> 12;
         aint[b1 + 13] = j2 << 8 >> 12;
         aint[b1 + 14] = j2 >>> 24 | k2 << 20 >> 12;
         int l2 = b1 + 15;
         int i3 = k2 >> 12;
         b0 += 10;
         aint[l2] = i3;
         b1 += 16;
      }

      System.arraycopy(abyte1, i + 2560, abyte, 0, 32);
   }

   @sprtea
   public static void spr_u258C__u222D_/* $VF was: spr▌∭ */(int[] aint, byte[] abyte, int i, byte[] abyte1) {
      byte b0 = 0;
      byte[] abyte2 = abyte1;
      int j = 536870911;

      byte b1;
      for (byte b2 = b1 = 0; b2 < 4096; b2 = b1) {
         aint[b1] = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 0) & j;
         aint[b1 + 1] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 0) >>> 29 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 1) << 3) & j;
         aint[b1 + 2] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 1) >>> 26 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 2) << 6) & j;
         aint[b1 + 3] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 2) >>> 23 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 3) << 9) & j;
         aint[b1 + 4] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 3) >>> 20 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 4) << 12) & j;
         aint[b1 + 5] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 4) >>> 17 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 5) << 15) & j;
         aint[b1 + 6] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 5) >>> 14 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 6) << 18) & j;
         aint[b1 + 7] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 6) >>> 11 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 7) << 21) & j;
         aint[b1 + 8] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 7) >>> 8 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 8) << 24) & j;
         aint[b1 + 9] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 8) >>> 5 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 9) << 27) & j;
         aint[b1 + 10] = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 9) >>> 2 & j;
         aint[b1 + 11] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 9) >>> 31 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 10) << 1) & j;
         aint[b1 + 12] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 10) >>> 28 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 11) << 4) & j;
         aint[b1 + 13] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 11) >>> 25 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 12) << 7) & j;
         aint[b1 + 14] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 12) >>> 22 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 13) << 10) & j;
         aint[b1 + 15] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 13) >>> 19 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 14) << 13) & j;
         aint[b1 + 16] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 14) >>> 16 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 15) << 16) & j;
         aint[b1 + 17] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 15) >>> 13 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 16) << 19) & j;
         aint[b1 + 18] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 16) >>> 10 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 17) << 22) & j;
         aint[b1 + 19] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 17) >>> 7 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 18) << 25) & j;
         aint[b1 + 20] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 18) >>> 4 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 19) << 28) & j;
         aint[b1 + 21] = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 19) >>> 1 & j;
         aint[b1 + 22] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 19) >>> 30 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 20) << 2) & j;
         aint[b1 + 23] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 20) >>> 27 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 21) << 5) & j;
         aint[b1 + 24] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 21) >>> 24 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 22) << 8) & j;
         aint[b1 + 25] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 22) >>> 21 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 23) << 11) & j;
         aint[b1 + 26] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 23) >>> 18 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 24) << 14) & j;
         aint[b1 + 27] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 24) >>> 15 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 25) << 17) & j;
         aint[b1 + 28] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 25) >>> 12 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 26) << 20) & j;
         aint[b1 + 29] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 26) >>> 9 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 27) << 23) & j;
         aint[b1 + 30] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 27) >>> 6 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 28) << 26) & j;
         int k = b1 + 31;
         int l = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 28) >>> 3;
         b0 += 29;
         aint[k] = l;
         b1 += 32;
      }

      System.arraycopy(abyte1, 14848, abyte, i, 32);
   }

   public static boolean spr_u232E__u222E_/* $VF was: spr⌮∮ */(int[] aint, int i) {
      int k1;
      for (int j2 = k1 = 0; j2 < 1024; j2 = ++k1) {
         int l1 = aint[i + k1];
         int j = 171788288 - l1 >> 31;
         int l;
         int i1 = ~(spr_u322B__u20E1__u222D_/* $VF was: spr㈫⃡∭ */(l = l1 - 343576577 & j | l1 & ~j) - 171787734) >>> 31;
         int k = l;
         l = l + 2097152 - 1 >> 22;
         int i2;
         int j1 = ~(spr_u322B__u20E1__u222D_/* $VF was: spr㈫⃡∭ */(i2 = k - (l << 22)) - 2096598) >>> 31;
         if ((i1 | j1) == 1) {
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u258B__u222D_/* $VF was: spr▋∭ */(byte[] abyte, int i, byte[] abyte1, int j, int k) {
      if (i + k <= abyte.length && j + k <= abyte1.length) {
         int l;
         for (int i1 = l = 0; i1 < k; i1 = ++l) {
            if (abyte[i + l] != abyte1[j + l]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void spr_u2544__u222E_/* $VF was: spr╄∮ */(int[] aint, byte[] abyte, int i, int j) {
      int k = 0;
      int l = 0;
      int i1 = 1024;
      byte[] abyte2 = new byte[1024 * spr_u2042_ + 1];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int j1 = spr_u2042_;
      short short1 = (short)(j << 8);
      sprtaf.spr_u201C__u222E_/* $VF was: spr“∮ */(abyte1, 0, 1024 * j1, short1++, abyte, i, 32);

      for (int k1 = k; k1 < 1024; k1 = k) {
         if (l >= i1 * j1) {
            i1 = spr_u2122_;
            sprtaf.spr_u201C__u222E_/* $VF was: spr“∮ */(abyte1, 0, 1024 * j1, short1++, abyte, i, 32);
            l = 0;
         }

         aint[k] = spr_u250C__u222E_/* $VF was: spr┌∮ */(abyte1, l) & 1048575;
         aint[k] -= 524287;
         if (aint[k] != 524288) {
            k++;
         }

         l += j1;
      }
   }

   @sprtea
   public static void spr_u2583__u222E_/* $VF was: spr▃∮ */(byte[] abyte, int[] aint, int[] aint1, byte[] abyte1, int i, byte[] abyte2) {
      int k = 0;
      int l = 0;

      int j;
      for (int i2 = j = 0; i2 < 1024; i2 = j) {
         int j2 = l + j;
         byte b1 = (byte)aint[j];
         j++;
         abyte[j2] = b1;
      }

      l += 1024;

      for (int j1 = k = 0; j1 < 4; j1 = ++k) {
         for (int k1 = j = 0; k1 < 1024; k1 = j) {
            int l1 = l + k * 1024 + j;
            byte b0 = (byte)aint1[k * 1024 + j];
            j++;
            abyte[l1] = b0;
         }
      }

      l += 4096;
      int i1 = l + 64;
      System.arraycopy(abyte1, i, abyte, l, 64);
      l = i1 + 40;
      sprtaf.spr_u2510__u222E_/* $VF was: spr┐∮ */(abyte, i1, 40, abyte2, 0, 14848);
   }

   public static int spr_u250C__u222E_/* $VF was: spr┌∮ */(byte[] abyte, int i) {
      return abyte[i] & 0xFF | (abyte[++i] & 0xFF) << 8 | (abyte[++i] & 0xFF) << 16;
   }
   private static void spr_uFEFF__u2014__u222E_(byte[] data, int base, int index, int value) {
      sprpxe.spr_u2581__u201D_(value, data, (base + index) << 2);
   }
   private static int spr_u2326__u222E_(byte[] data, int base, int index) {
      return sprpxe.spr_u2503__u201D_(data, (base + index) << 2);
   }
   private static int spr_u322B__u20E1__u222D_(int value) {
      int sign = value >> 31;
      return (value ^ sign) - sign;
   }
   private static boolean spr_u224C__u222E_(int[] values) {
      for (int index = 0; index < 1024; index++) {
         if (values[index] < -523733 || values[index] > 523733) return true;
      }
      return false;
   }
   private static boolean spr_u254B__u222E_(int[] values, int offset, int limit) {
      int sum = 0;
      int count = 1024;
      int[] work = new int[1024];
      for (int index = 0; index < 1024; index++) work[index] = spr_u322B__u20E1__u222D_(values[offset + index]);
      for (int pass = 0; pass < 25; pass++) {
         for (int index = 0; index < count - 1; index++) {
            int current = work[index];
            int next = work[index + 1];
            int mask = (next - current) >> 31;
            int first = (next & mask) | (current & ~mask);
            work[index + 1] = (current & mask) | (next & ~mask);
            work[index] = first;
         }
         sum += work[count - 1];
         count--;
      }
      return sum > limit;
   }
   private static void spr_u2339__u222E_(byte[] output, int offset, int[] values, byte[] extra, int extraOffset) {
      byte[] input = new byte[4176];
      for (int block = 0; block < 4; block++) {
         int index = block * 1024;
         for (int item = 0; item < 1024; item++) {
            int value = values[index];
            int mask = (171788288 - value) >> 31;
            value = ((value - 343576577) & mask) | (value & ~mask);
            int low = value & 4194303;
            mask = (2097152 - low) >> 31;
            low = ((low - 4194304) & mask) | (low & ~mask);
            input[index] = (byte)((value - low) >> 22);
            index++;
         }
      }
      System.arraycopy(extra, extraOffset, input, 4096, 80);
      sprtaf.spr_u2510__u222E_(output, offset, 32, input, 0, input.length);
   }
   private static boolean spr_u222E__u222E_(int[] values) {
      int aggregate = 0;
      for (int index = 0; index < 1024; index++) {
         aggregate |= 523733 - spr_u322B__u20E1__u222D_(values[index]);
      }
      return (aggregate >>> 31) != 0;
   }
   public static int spr_u252B__u222E_(byte[] data, int base, int index) {
      return spr_u2326__u222E_(data, base, index);
   }
}
