package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfye;
import com.spire.presentation.packages.sprfze;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtaf;
import com.spire.presentation.packages.sprtea;
import java.security.SecureRandom;

@sprtea
public class sprhcf {
   private static final int spr_u232C_ = 901;
   private static final int spr_u224B_ = 901;
   private static final int spr_uFE34_ = 32;
   public static final int spr_u2042_ = 38432;
   private static final int spr_u2030_ = 2097151;
   private static final int spr_uFE3C_ = 24;
   private static final int spr_u2023_ = 4194303;
   private static final long spr_u2013_ = 5L;
   private static final int spr_uFEFF__u2014_ = 901;
   private static int spr_u00AC_ = 56;
   private static final int spr_uFE3B_ = 32;
   private static final int spr_u203B_ = 180;
   private static final int spr_u00A7_ = 21;
   private static final long spr_u2046_ = 587710463L;
   private static int spr_u2122_ = 3;
   private static final int spr_u2021_ = 32;
   private static final int spr_u2022_ = 30;
   public static final int spr_u00AE_ = 12392;
   private static final int spr_u00A9_ = 856145921;
   private static final int spr_u2019_ = 901;
   private static final int spr_u00B6_ = 2048;
   private static final int spr_u201C_ = 513161157;
   private static final int spr_u2018_ = 32;
   private static final int spr_u2020_ = 32;
   private static final int spr_u2026_ = 5;
   private static final int spr_u203C_ = 40;
   private static final int spr_u201D_ = 40;
   public static final int spr_u2031_ = 5664;

   public static int spr_u2553__u222E_/* $VF was: spr╓∮ */(byte[] abyte, byte[] abyte1, SecureRandom securerandom) {
      int i = 0;
      byte[] abyte4 = new byte[32];
      boolean flag = true;
      byte[] abyte2 = abyte4;
      abyte4 = new byte[256];
      flag = true;
      byte[] abyte3 = abyte4;
      long[] along5 = new long[2048];
      flag = true;
      long[] along = along5;
      long[] along6 = new long[10240];
      flag = true;
      long[] along1 = along6;
      long[] along7 = new long[10240];
      flag = true;
      long[] along2 = along7;
      long[] along8 = new long[10240];
      flag = true;
      long[] along3 = along8;
      long[] along9 = new long[2048];
      flag = true;
      long[] along4 = along9;
      int l = 0;
      securerandom.nextBytes(abyte2);
      sprtaf.spr_u2580__u222E_/* $VF was: spr▀∮ */(abyte3, 0, 256, abyte2, 0, 32);

      for (int j = 0; l < 5; l = ++j) {
         do {
            sprfye.spr_u250B__u222E_/* $VF was: spr┋∮ */(++i, abyte3, j * 32, along1, j * 2048);
         } while (spr_u251D__u222D_/* $VF was: spr┝∭ */(along1, j * 2048, 901));
      }

      do {
         sprfye.spr_u250B__u222E_/* $VF was: spr┋∮ */(++i, abyte3, 160, along, 0);
      } while (spr_u251D__u222D_/* $VF was: spr┝∭ */(along, 0, 901));

      int i1 = 0;
      sprfze.spr_u25D0__u222D_/* $VF was: spr◐∭ */(along2, abyte3, 192);
      sprfze.spr_u2523__u222E_/* $VF was: spr┣∮ */(along4, along);

      for (int k = 0; i1 < 5; i1 = k) {
         sprfze.spr_u2554__u222D_/* $VF was: spr╔∭ */(along3, k * 2048, along2, k * 2048, along4);
         sprfze.spr_u2520__u222D_/* $VF was: spr┠∭ */(along3, k * 2048, along3, k * 2048, along1, k++ * 2048);
      }

      spr_u2532__u222D_/* $VF was: spr┲∭ */(abyte, along3, abyte3, 192);
      spr_u2444__u222E_/* $VF was: spr⑄∮ */(abyte1, along, along1, abyte3, 192, abyte);
      return 0;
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

   public static void spr_u00AC__u222E_/* $VF was: spr¬∮ */(int[] aint, short[] ashort, byte[] abyte, int i) {
      byte b0 = 0;
      short short1 = 0;
      short[] ashort2 = new short[2048];
      short short2 = 1;
      short[] ashort1 = ashort2;
      byte[] aint1 = new byte[168];
      short2 = 1;
      byte[] abyte1 = (byte[])aint1;
      sprtaf.spr_u201C__u222E_/* $VF was: spr“∮ */(abyte1, 0, 168, short1++, abyte, i, 32);
      sproze.spr_u2326__u201D_/* $VF was: spr⌦” */(ashort1, (short)0);

      int k;
      for (int l = k = 0; l < 40; l = k) {
         if (b0 > 165) {
            sprtaf.spr_u201C__u222E_/* $VF was: spr“∮ */(abyte1, 0, 168, short1++, abyte, i, 32);
            b0 = 0;
         }

         int j = (abyte1[b0] << 8 | abyte1[b0 + 1] & 255) & 2047;
         if (ashort1[j] == 0) {
            int[] aint1__int_owner_736;
            if ((abyte1[b0 + 2] & 1) == 1) {
               aint1__int_owner_736 = aint;
               ashort1[j] = -1;
            } else {
               ashort1[j] = 1;
               aint1__int_owner_736 = aint;
            }

            aint1__int_owner_736[k] = j;
            int i1 = k;
            short2 = ashort1[j];
            k++;
            ashort[i1] = short2;
         }

         b0 += 3;
      }
   }

   @sprtea
   public static void spr_u203B__u222E_/* $VF was: spr※∮ */(byte[] abyte, long[] along, byte[] abyte1, int i) {
      byte b0 = 0;

      byte b1;
      for (byte b2 = b1 = 0; b2 < 2048; b2 = b1) {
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
         int l2 = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte1, b0, 10);
         along[b1] = j << 10 >> 10;
         along[b1 + 1] = j >>> 22 | k << 20 >> 10;
         along[b1 + 2] = k >>> 12 | l << 30 >> 10;
         along[b1 + 3] = l << 8 >> 10;
         along[b1 + 4] = l >>> 24 | i1 << 18 >> 10;
         along[b1 + 5] = i1 >>> 14 | j1 << 28 >> 10;
         along[b1 + 6] = j1 << 6 >> 10;
         along[b1 + 7] = j1 >>> 26 | k1 << 16 >> 10;
         along[b1 + 8] = k1 >>> 16 | l1 << 26 >> 10;
         along[b1 + 9] = l1 << 4 >> 10;
         along[b1 + 10] = l1 >>> 28 | i2 << 14 >> 10;
         along[b1 + 11] = i2 >>> 18 | j2 << 24 >> 10;
         along[b1 + 12] = j2 << 2 >> 10;
         along[b1 + 13] = j2 >>> 30 | k2 << 12 >> 10;
         along[b1 + 14] = k2 >>> 20 | l2 << 22 >> 10;
         int i3 = b1 + 15;
         long j3 = l2 >> 10;
         b0 += 11;
         along[i3] = j3;
         b1 += 16;
      }

      System.arraycopy(abyte1, i + 5632, abyte, 0, 32);
   }

   @sprtea
   public static void spr_u2532__u222D_/* $VF was: spr┲∭ */(byte[] abyte, long[] along, byte[] abyte1, int i) {
      byte b0 = 0;

      byte b1;
      for (byte b2 = b1 = 0; b2 < 9600; b2 = b1) {
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 0, (int)(along[b0] | along[b0 + 1] << 30));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 1, (int)(along[b0 + 1] >> 2 | along[b0 + 2] << 28));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 2, (int)(along[b0 + 2] >> 4 | along[b0 + 3] << 26));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 3, (int)(along[b0 + 3] >> 6 | along[b0 + 4] << 24));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 4, (int)(along[b0 + 4] >> 8 | along[b0 + 5] << 22));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 5, (int)(along[b0 + 5] >> 10 | along[b0 + 6] << 20));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 6, (int)(along[b0 + 6] >> 12 | along[b0 + 7] << 18));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 7, (int)(along[b0 + 7] >> 14 | along[b0 + 8] << 16));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 8, (int)(along[b0 + 8] >> 16 | along[b0 + 9] << 14));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 9, (int)(along[b0 + 9] >> 18 | along[b0 + 10] << 12));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 10, (int)(along[b0 + 10] >> 20 | along[b0 + 11] << 10));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 11, (int)(along[b0 + 11] >> 22 | along[b0 + 12] << 8));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 12, (int)(along[b0 + 12] >> 24 | along[b0 + 13] << 6));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 13, (int)(along[b0 + 13] >> 26 | along[b0 + 14] << 4));
         long j = along[b0 + 14] >> 28;
         long k = along[b0 + 15] << 2;
         b0 += 16;
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 14, (int)(j | k));
         b1 += 15;
      }

      System.arraycopy(abyte1, i, abyte, 38400, 32);
   }

   @sprtea
   public static void spr_u2444__u222E_/* $VF was: spr⑄∮ */(byte[] abyte, long[] along, long[] along1, byte[] abyte1, int i, byte[] abyte2) {
      int k = 0;
      int l = 0;

      int j;
      for (int i2 = j = 0; i2 < 2048; i2 = j) {
         int j2 = l + j;
         byte b1 = (byte)along[j];
         j++;
         abyte[j2] = b1;
      }

      l += 2048;

      for (int j1 = k = 0; j1 < 5; j1 = ++k) {
         for (int k1 = j = 0; k1 < 2048; k1 = j) {
            int l1 = l + k * 2048 + j;
            byte b0 = (byte)along1[k * 2048 + j];
            j++;
            abyte[l1] = b0;
         }
      }

      l += 10240;
      int i1 = l + 64;
      System.arraycopy(abyte1, i, abyte, l, 64);
      l = i1 + 40;
      sprtaf.spr_u2580__u222E_/* $VF was: spr▀∮ */(abyte, i1, 40, abyte2, 0, 38400);
   }

   public static boolean spr_u3004__u222D_/* $VF was: spr〄∭ */(long[] along, int i) {
      int k1;
      for (int i2 = k1 = 0; i2 < 2048; i2 = ++k1) {
         int j = (int)(428072960L - along[i + k1]) >> 31;
         int l;
         int i1 = ~(spr_u322B__u20E1__u222D_/* $VF was: spr㈫⃡∭ */(l = (int)(along[i + k1] - 856145921L & j | along[i + k1] & ~j)) - 428072059) >>> 31;
         int k = l;
         l = l + 8388608 - 1 >> 24;
         int l1;
         int j1 = ~(spr_u322B__u20E1__u222D_/* $VF was: spr㈫⃡∭ */(l1 = k - (l << 24)) - 8387707) >>> 31;
         if ((i1 | j1) == 1) {
            return true;
         }
      }

      return false;
   }

   public static int spr_u203C__u222E_/* $VF was: spr‼∮ */(byte[] abyte, byte[] abyte1, int i, int j, byte[] abyte2, SecureRandom securerandom) {
      byte[] aint1 = new byte[32];
      boolean flag2 = true;
      byte[] abyte3 = (byte[])aint1;
      aint1 = new byte[32];
      flag2 = true;
      byte[] abyte4 = aint1;
      aint1 = new byte[144];
      flag2 = true;
      byte[] abyte5 = aint1;
      int[] aint1__int_array_735_271 = new int[40];
      flag2 = true;
      int[] aint = aint1__int_array_735_271;
      short[] ashort1 = new short[40];
      flag2 = true;
      short[] ashort = ashort1;
      long[] along7 = new long[2048];
      flag2 = true;
      long[] along = along7;
      long[] along8 = new long[2048];
      flag2 = true;
      long[] along1 = along8;
      long[] along9 = new long[2048];
      flag2 = true;
      long[] along2 = along9;
      long[] along10 = new long[2048];
      flag2 = true;
      long[] along3 = along10;
      long[] along11 = new long[10240];
      flag2 = true;
      long[] along4 = along11;
      long[] along12 = new long[10240];
      flag2 = true;
      long[] along5 = along12;
      long[] along13 = new long[10240];
      flag2 = true;
      long[] along6 = along13;
      int l = 0;
      boolean flag = false;
      System.arraycopy(abyte2, 12320, abyte5, 0, 32);
      byte[] abyte7 = new byte[32];
      flag2 = true;
      byte[] abyte6 = abyte7;
      securerandom.nextBytes(abyte6);
      System.arraycopy(abyte6, 0, abyte5, 32, 32);
      sprtaf.spr_u2580__u222E_/* $VF was: spr▀∮ */(abyte5, 64, 40, abyte1, 0, j);
      sprtaf.spr_u2580__u222E_/* $VF was: spr▀∮ */(abyte4, 0, 32, abyte5, 0, abyte5.length - 40);
      System.arraycopy(abyte2, 12352, abyte5, abyte5.length - 40, 40);
      long[] along14 = along;
      sprfze.spr_u25D0__u222D_/* $VF was: spr◐∭ */(along6, abyte2, 12288);

      while (true) {
         spr_u2587__u222D_/* $VF was: spr▇∭ */(along14, abyte4, 0, ++l);
         int j1 = 0;
         sprfze.spr_u2523__u222E_/* $VF was: spr┣∮ */(along1, along);

         for (int k = 0; j1 < 5; j1 = k) {
            sprfze.spr_u2554__u222D_/* $VF was: spr╔∭ */(along4, k * 2048, along6, k++ * 2048, along1);
         }

         spr_u2526__u222E_/* $VF was: spr┦∮ */(abyte3, 0, along4, abyte5, 64);
         spr_u00AC__u222E_/* $VF was: spr¬∮ */(aint, ashort, abyte3, 0);
         sprfze.spr_u2550__u222E_/* $VF was: spr═∮ */(along2, abyte2, aint, ashort);
         sprfze.spr_u2532__u222E_/* $VF was: spr┲∮ */(along3, along, along2);
         if (spr_u2557__u222E_/* $VF was: spr╗∮ */(along3)) {
            along14 = along;
         } else {
            int i1;
            int k1 = i1 = 0;

            while (true) {
               boolean flag1;
               if (k1 < 5) {
                  sprfze.spr_u322F__u20E0__u222D_/* $VF was: spr㈯⃠∭ */(along5, i1 * 2048, abyte2, 2048 * (i1 + 1), aint, ashort);
                  sprfze.spr_u2588__u222E_/* $VF was: spr█∮ */(along4, i1 * 2048, along4, i1 * 2048, along5, i1 * 2048);
                  if (!(flag = spr_u3004__u222D_/* $VF was: spr〄∭ */(along4, i1 * 2048))) {
                     k1 = ++i1;
                     continue;
                  }

                  flag1 = flag;
               } else {
                  flag1 = flag;
               }

               if (!flag1) {
                  spr_u2122__u222E_/* $VF was: spr™∮ */(abyte, 0, abyte3, 0, along3);
                  return 0;
               }

               along14 = along;
               break;
            }
         }
      }
   }

   public static void spr_u2587__u222D_/* $VF was: spr▇∭ */(long[] along, byte[] abyte, int i, int j) {
      int k = 0;
      int l = 0;
      int i1 = 2048;
      byte[] abyte2 = new byte[2048 * spr_u2122_ + 1];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int j1 = spr_u2122_;
      short short1 = (short)(j << 8);
      sprtaf.spr_u222D__u222E_/* $VF was: spr∭∮ */(abyte1, 0, 2048 * j1, short1++, abyte, i, 32);

      for (int k1 = k; k1 < 2048; k1 = k) {
         if (l >= i1 * j1) {
            i1 = spr_u00AC_;
            sprtaf.spr_u222D__u222E_/* $VF was: spr∭∮ */(abyte1, 0, 2048 * j1, short1++, abyte, i, 32);
            l = 0;
         }

         along[k] = spr_u2243__u222E_/* $VF was: spr≃∮ */(abyte1, l) & 4194303;
         along[k] -= 2097151L;
         if (along[k] != 2097152L) {
            k++;
         }

         l += j1;
      }
   }

   @sprtea
   public static void spr_u258C__u222D_/* $VF was: spr▌∭ */(int[] aint, byte[] abyte, int i, byte[] abyte1) {
      byte b0 = 0;
      byte[] abyte2 = abyte1;
      int j = 1073741823;

      byte b1;
      for (byte b2 = b1 = 0; b2 < 10240; b2 = b1) {
         aint[b1] = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 0) & j;
         aint[b1 + 1] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 0) >>> 30 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 1) << 2) & j;
         aint[b1 + 2] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 1) >>> 28 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 2) << 4) & j;
         aint[b1 + 3] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 2) >>> 26 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 3) << 6) & j;
         aint[b1 + 4] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 3) >>> 24 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 4) << 8) & j;
         aint[b1 + 5] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 4) >>> 22 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 5) << 10) & j;
         aint[b1 + 6] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 5) >>> 20 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 6) << 12) & j;
         aint[b1 + 7] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 6) >>> 18 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 7) << 14) & j;
         aint[b1 + 8] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 7) >>> 16 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 8) << 16) & j;
         aint[b1 + 9] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 8) >>> 14 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 9) << 18) & j;
         aint[b1 + 10] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 9) >>> 12 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 10) << 20) & j;
         aint[b1 + 11] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 10) >>> 10 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 11) << 22) & j;
         aint[b1 + 12] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 11) >>> 8 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 12) << 24) & j;
         aint[b1 + 13] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 12) >>> 6 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 13) << 26) & j;
         aint[b1 + 14] = (spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 13) >>> 4 | spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 14) << 28) & j;
         int k = b1 + 15;
         int l = spr_u2326__u222E_/* $VF was: spr⌦∮ */(abyte2, b0, 14) >>> 2 & j;
         b0 += 15;
         aint[k] = l;
         b1 += 16;
      }

      System.arraycopy(abyte1, 38400, abyte, i, 32);
   }

   @sprtea
   public static void spr_u2122__u222E_/* $VF was: spr™∮ */(byte[] abyte, int i, byte[] abyte1, int j, long[] along) {
      byte b0 = 0;

      byte b1;
      for (byte b2 = b1 = 0; b2 < 1408; b2 = b1) {
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 0, (int)(along[b0 + 0] & 4194303L | along[b0 + 1] << 22));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 1, (int)(along[b0 + 1] >>> 10 & 4095L | along[b0 + 2] << 12));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 2, (int)(along[b0 + 2] >>> 20 & 3L | (along[b0 + 3] & 4194303L) << 2 | along[b0 + 4] << 24));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 3, (int)(along[b0 + 4] >>> 8 & 16383L | along[b0 + 5] << 14));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 4, (int)(along[b0 + 5] >>> 18 & 15L | (along[b0 + 6] & 4194303L) << 4 | along[b0 + 7] << 26));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 5, (int)(along[b0 + 7] >>> 6 & 65535L | along[b0 + 8] << 16));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 6, (int)(along[b0 + 8] >>> 16 & 63L | (along[b0 + 9] & 4194303L) << 6 | along[b0 + 10] << 28));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 7, (int)(along[b0 + 10] >>> 4 & 262143L | along[b0 + 11] << 18));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 8, (int)(along[b0 + 11] >>> 14 & 255L | (along[b0 + 12] & 4194303L) << 8 | along[b0 + 13] << 30));
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 9, (int)(along[b0 + 13] >>> 2 & 1048575L | along[b0 + 14] << 20));
         long k = along[b0 + 14] >>> 12 & 1023L;
         long l = along[b0 + 15] << 10;
         b0 += 16;
         spr_uFEFF__u2014__u222E_/* $VF was: spr﻿—∮ */(abyte, b1, 10, (int)(k | l));
         b1 += 11;
      }

      System.arraycopy(abyte1, j, abyte, i + 5632, 32);
   }

   public static int spr_u2513__u222E_(byte[] arg0, byte[] arg1, int arg2, int arg3, byte[] arg4) {
      byte[] recoveredValue0 = new byte[32];
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[32];
      byte[] recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = new byte[32];
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = new byte[80];
      byte[] recoveredValue7 = recoveredValue6;
      int[] recoveredValue8 = new int[40];
      int[] recoveredValue9 = recoveredValue8;
      short[] recoveredValue10 = new short[40];
      short[] recoveredValue11 = recoveredValue10;
      int[] recoveredValue12 = new int[10240];
      int[] recoveredValue13 = recoveredValue12;
      long[] recoveredValue14 = new long[10240];
      long[] recoveredValue15 = recoveredValue14;
      long[] recoveredValue16 = new long[10240];
      long[] recoveredValue17 = recoveredValue16;
      long[] recoveredValue18 = new long[10240];
      long[] recoveredValue19 = recoveredValue18;
      long[] recoveredValue20 = new long[2048];
      long[] recoveredValue21 = recoveredValue20;
      long[] recoveredValue22 = new long[2048];
      long[] recoveredValue23 = recoveredValue22;
      int recoveredValue24 = 0;
      if (arg3 == 5664) {
         com.spire.presentation.packages.sprhcf.spr_u203B__u222E_((byte[])(recoveredValue1), (long[])(recoveredValue21), (byte[])(arg1), (int)(arg2));
         boolean recoveredValue25 = com.spire.presentation.packages.sprhcf.spr_u2527__u222E_((long[])(recoveredValue21));
         if ((recoveredValue25 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprhcf.spr_u258C__u222D_((int[])(recoveredValue13), (byte[])(recoveredValue5), (int)(0), (byte[])(arg4));
            int recoveredValue26 = arg0.length;
            com.spire.presentation.packages.sprtaf.spr_u2580__u222E_((byte[])(recoveredValue7), (int)(0), (int)(40), (byte[])(arg0), (int)(0), (int)(recoveredValue26));
            com.spire.presentation.packages.sprtaf.spr_u2580__u222E_((byte[])(recoveredValue7), (int)(40), (int)(40), (byte[])(arg4), (int)(0), (int)(38400));
            com.spire.presentation.packages.sprfze.spr_u25D0__u222D_((long[])(recoveredValue17), (byte[])(recoveredValue5), (int)(0));
            com.spire.presentation.packages.sprhcf.spr_u00AC__u222E_((int[])(recoveredValue9), (short[])(recoveredValue11), (byte[])(recoveredValue1), (int)(0));
            com.spire.presentation.packages.sprfze.spr_u2523__u222E_((long[])(recoveredValue23), (long[])(recoveredValue21));
            int recoveredValue27 = 0;
            int recoveredValue28 = (int)(recoveredValue27);
            int recoveredValue29 = (int)(0);
            looprecoveredValue30: while (true) {
               if (recoveredValue29 >= 5) {
                  com.spire.presentation.packages.sprhcf.spr_u2526__u222E_((byte[])(recoveredValue3), (int)(0), (long[])(recoveredValue15), (byte[])(recoveredValue7), (int)(0));
                  boolean recoveredValue31 = com.spire.presentation.packages.sprhcf.spr_u258B__u222D_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue3), (int)(0), (int)(32));
                  if ((recoveredValue31 ? 1 : 0) != 0) {
                     return (int)(0);
                  } else {
                     return (int)(-3);
                  }
               } else {
                  int recoveredValue32 = (recoveredValue28 * 2048);
                  int recoveredValue33 = (recoveredValue28 * 2048);
                  com.spire.presentation.packages.sprfze.spr_u2534__u222D_((long[])(recoveredValue19), (int)(recoveredValue32), (int[])(recoveredValue13), (int)(recoveredValue33), (int[])(recoveredValue9), (short[])(recoveredValue11));
                  int recoveredValue34 = (recoveredValue28 * 2048);
                  int recoveredValue35 = (recoveredValue28 * 2048);
                  com.spire.presentation.packages.sprfze.spr_u2554__u222D_((long[])(recoveredValue15), (int)(recoveredValue34), (long[])(recoveredValue17), (int)(recoveredValue35), (long[])(recoveredValue23));
                  int recoveredValue36 = (recoveredValue28 * 2048);
                  int recoveredValue37 = (recoveredValue28 * 2048);
                  int recoveredValue38 = recoveredValue28 + (1);
                  int recoveredValue39 = (recoveredValue28 * 2048);
                  com.spire.presentation.packages.sprfze.spr_u2588__u222E_((long[])(recoveredValue15), (int)(recoveredValue36), (long[])(recoveredValue15), (int)(recoveredValue37), (long[])(recoveredValue19), (int)(recoveredValue39));
                  int recoveredValue40 = (int)(recoveredValue38);
                  int recoveredValue41 = (int)(recoveredValue38);
                  recoveredValue28 = recoveredValue40;
                  recoveredValue29 = recoveredValue41;
                  continue looprecoveredValue30;
               }
            }
         } else {
            return (int)(-2);
         }
      } else {
         return (int)(-1);
      }
   }

   public static int spr_u2243__u222E_/* $VF was: spr≃∮ */(byte[] abyte, int i) {
      return abyte[i] & 0xFF | (abyte[++i] & 0xFF) << 8 | (abyte[++i] & 0xFF) << 16;
   }

   private static int spr_u2326__u222E_(byte[] data, int wordIndex, int subIndex) {
      int index = wordIndex * 4 + subIndex * 4;
      int value = data[index] & 255;
      ++index;
      value |= (data[index] & 255) << 8;
      ++index;
      value |= (data[index] & 255) << 16;
      ++index;
      return value | data[index] << 24;
   }


   private static boolean spr_u251D__u222D_(long[] arg0, int arg1, int arg2) {
      int var5 = 0;
      int var6 = 2048;
      long[] var10000 = new long[2048];
      boolean var10002 = true;
      long[] var11 = var10000;

      int var4;
      for(int var13 = var4 = 0; var13 < 2048; var13 = var4) {
         int var10001 = var4;
         long var18 = (long)spr_u322B__u20E1__u222D_((int)arg0[arg1 + var4]);
         ++var4;
         var11[var10001] = var18;
      }

      for(int var14 = var4 = 0; var14 < 40; var14 = var4) {
         int var3;
         for(int var15 = var3 = 0; var15 < var6 - 1; var15 = var3) {
            long var9 = var11[var3 + 1] - var11[var3] >> 31;
            long var7 = var11[var3 + 1] & var9 | var11[var3] & ~var9;
            var11[var3 + 1] = var11[var3] & var9 | var11[var3 + 1] & ~var9;
            var11[var3++] = var7;
         }

         long var17 = var11[var6 - 1];
         --var6;
         var5 += (int)var17;
         ++var4;
      }

      if (var5 > arg2) {
         return true;
      } else {
         return false;
      }
   }

   private static void spr_uFEFF__u2014__u222E_(byte[] arg0, int arg1, int arg2, int arg3) {
      sprpxe.spr_u2581__u201D_(arg3, arg0, arg1 * 4 + arg2 * 4);
   }

   private static int spr_u322B__u20E1__u222D_(int arg0) {
      return (arg0 >> 31 ^ arg0) - (arg0 >> 31);
   }

   private static void spr_u2526__u222E_(byte[] arg0, int arg1, long[] arg2, byte[] arg3, int arg4) {
      byte[] var10000 = new byte[10320];
      int var10002 = 1;
      byte[] var7 = var10000;

      int var8;
      for(int var15 = var8 = 0; var15 < 5; var15 = var8) {
         int var9 = var8 * 2048;

         int var10;
         for(int var16 = var10 = 0; var16 < 2048; var16 = var10) {
            int var11 = (int)arg2[var9];
            int var5 = 428072960 - var11 >> 31;
            int var14;
            int var6 = (var14 = var11 - 856145921 & var5 | var11 & ~var5) & 16777215;
            var5 = 8388608 - var6 >> 31;
            var6 = var6 - 16777216 & var5 | var6 & ~var5;
            int var10001 = var9;
            var10002 = var14 - var6;
            ++var9;
            var10002 = (byte)(var10002 >> 24);
            ++var10;
            var7[var10001] = (byte)var10002;
         }

         ++var8;
      }

      System.arraycopy(arg3, arg4, var7, 10240, 80);
      sprtaf.spr_u2580__u222E_(arg0, arg1, 32, var7, 0, var7.length);
   }

   private static boolean spr_u2557__u222E_(long[] arg0) {
      int var1 = 0;

      int var2;
      for(int var10000 = var2 = 0; var10000 < 2048; var10000 = var2) {
         long var3 = (long)var1;
         long var10001 = 2096250L - spr_u257F__u222E_(arg0[var2]);
         ++var2;
         var1 = (int)(var3 | var10001);
      }

      return var1 >>> 31 > 0;
   }

   private static boolean spr_u2527__u222E_(long[] arg0) {
      int var1;
      for(int var10000 = var1 = 0; var10000 < 2048; var10000 = var1) {
         if (arg0[var1] < -2096250L || arg0[var1] > 2096250L) {
            return true;
         }

         ++var1;
      }

      return false;
   }

   public static /* synthetic */ int spr_u252B__u222E_(byte[] arg0, int arg1, int arg2) {
        return sprhcf.spr_u2326__u222E_(arg0, arg1, arg2);
    }

   private static long spr_u257F__u222E_(long arg0) {
      long recoveredValue0 = (arg0 >> 63);
      long recoveredValue1 = (recoveredValue0 ^ arg0);
      long recoveredValue2 = (arg0 >> 63);
      long recoveredValue3 = (recoveredValue1 - recoveredValue2);
      return (long)(recoveredValue3);
   }
}
