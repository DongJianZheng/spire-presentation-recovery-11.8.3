package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprqkh {
   private static final long spr_u2031_ = 4294967295L;

   public static int spr_u250F__u203B_/* $VF was: spr┏※ */(int[] aint, int i, int[] aint1, int j) {
      long k = 0L;
      k = 0L + ((aint1[j + 0] & 4294967295L) - (aint[i + 0] & 4294967295L));
      aint1[j + 0] = (int)k;
      long l;
      k = (l = k >> 32) + ((aint1[j + 1] & 4294967295L) - (aint[i + 1] & 4294967295L));
      aint1[j + 1] = (int)k;
      long i1;
      k = (i1 = k >> 32) + ((aint1[j + 2] & 4294967295L) - (aint[i + 2] & 4294967295L));
      aint1[j + 2] = (int)k;
      long j1;
      k = (j1 = k >> 32) + ((aint1[j + 3] & 4294967295L) - (aint[i + 3] & 4294967295L));
      aint1[j + 3] = (int)k;
      long k1;
      k = (k1 = k >> 32) + ((aint1[j + 4] & 4294967295L) - (aint[i + 4] & 4294967295L));
      aint1[j + 4] = (int)k;
      long l1;
      return (int)(l1 = k >> 32);
   }

   public static void spr_u25A6__u2042_/* $VF was: spr▦⁂ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k) {
      long l = aint1[j + 0] & 4294967295L;
      long i1 = aint1[j + 1] & 4294967295L;
      long j1 = aint1[j + 2] & 4294967295L;
      long k1 = aint1[j + 3] & 4294967295L;
      long l1 = aint1[j + 4] & 4294967295L;
      long i2 = 0L;
      long k2 = aint[i + 0] & 4294967295L;
      i2 += k2 * l;
      aint2[k + 0] = (int)i2;
      long i3;
      i2 = (i3 = i2 >>> 32) + k2 * i1;
      aint2[k + 1] = (int)i2;
      long j3;
      i2 = (j3 = i2 >>> 32) + k2 * j1;
      aint2[k + 2] = (int)i2;
      long k3;
      i2 = (k3 = i2 >>> 32) + k2 * k1;
      aint2[k + 3] = (int)i2;
      long l3;
      i2 = (l3 = i2 >>> 32) + k2 * l1;
      aint2[k + 4] = (int)i2;
      i2 >>>= 32;
      aint2[k + 5] = (int)i2;

      for (int i4 = 1; i4 < 5; ) {
         long j2 = 0L;
         k++;
         long l2 = aint[i + i4] & 4294967295L;
         j2 += l2 * l + (aint2[k + 0] & 4294967295L);
         aint2[k + 0] = (int)j2;
         long j4;
         j2 = (j4 = j2 >>> 32) + l2 * i1 + (aint2[k + 1] & 4294967295L);
         aint2[k + 1] = (int)j2;
         long k4;
         j2 = (k4 = j2 >>> 32) + l2 * j1 + (aint2[k + 2] & 4294967295L);
         aint2[k + 2] = (int)j2;
         long l4;
         j2 = (l4 = j2 >>> 32) + l2 * k1 + (aint2[k + 3] & 4294967295L);
         aint2[k + 3] = (int)j2;
         long i5;
         j2 = (i5 = j2 >>> 32) + l2 * l1 + (aint2[k + 4] & 4294967295L);
         aint2[k + 4] = (int)j2;
         j2 >>>= 32;
         int k5 = k + 5;
         int l5 = (int)j2;
         i4++;
         aint2[k5] = l5;
      }
   }

   public static boolean spr_u251F__u2042_/* $VF was: spr┟⁂ */(int[] aint, int[] aint1) {
      int i;
      for (int j = i = 4; j >= 0; j = --i) {
         if (aint[i] != aint1[i]) {
            return false;
         }
      }

      return true;
   }

   public static void spr_u2521__u2042_/* $VF was: spr┡⁂ */(int[] aint, int i, int[] aint1, int j) {
      long k = aint[i + 0] & 4294967295L;
      int i1 = 0;
      int k1 = 4;
      int l1 = 10;

      do {
         int i6 = i + k1;
         k1--;
         long j2 = (aint[i6] & 4294967295L) * (aint[i6] & 4294967295L);
         int j6 = j + --l1;
         int k6 = i1 << 31 | (int)(j2 >>> 33);
         l1--;
         aint1[j6] = k6;
         aint1[j + l1] = (int)(j2 >>> 1);
         i1 = (int)j2;
      } while (k1 > 0);

      long i2 = k * k;
      long l = i1 << 31 & 4294967295L | i2 >>> 33;
      aint1[j + 0] = (int)i2;
      i1 = (int)(i2 >>> 32) & 1;
      long l4 = aint[i + 1] & 4294967295L;
      i2 = aint1[j + 2] & 4294967295L;
      long k4;
      int j1 = (int)(k4 = l + l4 * k);
      aint1[j + 1] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      i2 += k4 >>> 32;
      long j5 = aint[i + 2] & 4294967295L;
      long k2 = aint1[j + 3] & 4294967295L;
      long l2 = aint1[j + 4] & 4294967295L;
      long i5;
      j1 = (int)(i5 = i2 + j5 * k);
      aint1[j + 2] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      k2 += (i5 >>> 32) + j5 * l4;
      l2 += k2 >>> 32;
      k2 &= 4294967295L;
      long i3 = aint[i + 3] & 4294967295L;
      long j3 = (aint1[j + 5] & 4294967295L) + (l2 >>> 32);
      l2 &= 4294967295L;
      long k3 = (aint1[j + 6] & 4294967295L) + (j3 >>> 32);
      j3 &= 4294967295L;
      long k5;
      j1 = (int)(k5 = k2 + i3 * k);
      aint1[j + 3] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      l2 += (k5 >>> 32) + i3 * l4;
      j3 += (l2 >>> 32) + i3 * j5;
      l2 &= 4294967295L;
      k3 += j3 >>> 32;
      j3 &= 4294967295L;
      long l3 = aint[i + 4] & 4294967295L;
      long i4 = (aint1[j + 7] & 4294967295L) + (k3 >>> 32);
      k3 &= 4294967295L;
      long j4 = (aint1[j + 8] & 4294967295L) + (i4 >>> 32);
      i4 &= 4294967295L;
      long l5;
      j1 = (int)(l5 = l2 + l3 * k);
      aint1[j + 4] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j3 += (l5 >>> 32) + l3 * l4;
      k3 += (j3 >>> 32) + l3 * j5;
      i4 += (k3 >>> 32) + l3 * i3;
      j4 += i4 >>> 32;
      j1 = (int)j3;
      aint1[j + 5] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = (int)k3;
      aint1[j + 6] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = (int)i4;
      aint1[j + 7] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = (int)j4;
      aint1[j + 8] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = aint1[j + 9] + (int)(j4 >>> 32);
      aint1[j + 9] = j1 << 1 | i1;
   }

   public static int spr_u2513__u2042_/* $VF was: spr┓⁂ */(int[] aint, int[] aint1, int[] aint2) {
      long i = aint1[0] & 4294967295L;
      long j = aint1[1] & 4294967295L;
      long k = aint1[2] & 4294967295L;
      long l = aint1[3] & 4294967295L;
      long i1 = aint1[4] & 4294967295L;
      long j1 = 0L;

      int k1;
      for (int j3 = k1 = 0; j3 < 5; j3 = k1) {
         long l1 = 0L;
         long i2 = aint[k1] & 4294967295L;
         l1 += i2 * i + (aint2[k1 + 0] & 4294967295L);
         aint2[k1 + 0] = (int)l1;
         long j2;
         l1 = (j2 = l1 >>> 32) + i2 * j + (aint2[k1 + 1] & 4294967295L);
         aint2[k1 + 1] = (int)l1;
         long k2;
         l1 = (k2 = l1 >>> 32) + i2 * k + (aint2[k1 + 2] & 4294967295L);
         aint2[k1 + 2] = (int)l1;
         long l2;
         l1 = (l2 = l1 >>> 32) + i2 * l + (aint2[k1 + 3] & 4294967295L);
         aint2[k1 + 3] = (int)l1;
         long i3;
         l1 = (i3 = l1 >>> 32) + i2 * i1 + (aint2[k1 + 4] & 4294967295L);
         aint2[k1 + 4] = (int)l1;
         l1 >>>= 32;
         j1 += l1 + (aint2[k1 + 5] & 4294967295L);
         aint2[k1 + 5] = (int)j1;
         k1++;
         j1 >>>= 32;
      }

      return (int)j1;
   }

   public static boolean spr_u2526__u2042_/* $VF was: spr┦⁂ */(int[] aint) {
      int i;
      for (int j = i = 0; j < 5; j = ++i) {
         if (aint[i] != 0) {
            return false;
         }
      }

      return true;
   }

   public static int spr_u2510__u2042_/* $VF was: spr┐⁂ */(int[] aint, int i, int[] aint1, int j) {
      long k = 0L;
      k = 0L + (aint[i + 0] & 4294967295L) + (aint1[j + 0] & 4294967295L);
      aint[i + 0] = (int)k;
      aint1[j + 0] = (int)k;
      long l;
      k = (l = k >>> 32) + (aint[i + 1] & 4294967295L) + (aint1[j + 1] & 4294967295L);
      aint[i + 1] = (int)k;
      aint1[j + 1] = (int)k;
      long i1;
      k = (i1 = k >>> 32) + (aint[i + 2] & 4294967295L) + (aint1[j + 2] & 4294967295L);
      aint[i + 2] = (int)k;
      aint1[j + 2] = (int)k;
      long j1;
      k = (j1 = k >>> 32) + (aint[i + 3] & 4294967295L) + (aint1[j + 3] & 4294967295L);
      aint[i + 3] = (int)k;
      aint1[j + 3] = (int)k;
      long k1;
      k = (k1 = k >>> 32) + (aint[i + 4] & 4294967295L) + (aint1[j + 4] & 4294967295L);
      aint[i + 4] = (int)k;
      aint1[j + 4] = (int)k;
      long l1;
      return (int)(l1 = k >>> 32);
   }

   public static int spr_u2555__u2042_/* $VF was: spr╕⁂ */(int[] aint, int[] aint1, int[] aint2) {
      long i = 0L;
      i = 0L + ((aint[0] & 4294967295L) - (aint1[0] & 4294967295L));
      aint2[0] = (int)i;
      long j;
      i = (j = i >> 32) + ((aint[1] & 4294967295L) - (aint1[1] & 4294967295L));
      aint2[1] = (int)i;
      long k;
      i = (k = i >> 32) + ((aint[2] & 4294967295L) - (aint1[2] & 4294967295L));
      aint2[2] = (int)i;
      long l;
      i = (l = i >> 32) + ((aint[3] & 4294967295L) - (aint1[3] & 4294967295L));
      aint2[3] = (int)i;
      long i1;
      i = (i1 = i >> 32) + ((aint[4] & 4294967295L) - (aint1[4] & 4294967295L));
      aint2[4] = (int)i;
      long j1;
      return (int)(j1 = i >> 32);
   }

   public static int spr_u2592__u2042_/* $VF was: spr▒⁂ */(int[] aint, int i) {
      if (i == 0) {
         return aint[0] & 1;
      } else {
         int j;
         if ((j = i >> 5) >= 0 && j < 5) {
            int k = i & 31;
            return aint[j] >>> k & 1;
         } else {
            return 0;
         }
      }
   }

   public static int[] spr_u00B6__u203B_/* $VF was: spr¶※ */() {
      int[] aint = new int[10];
      boolean flag = true;
      return aint;
   }

   public static void spr_u215E__u2042_/* $VF was: spr⅞⁂ */(int[] aint, int[] aint1, int[] aint2) {
      long i = aint1[0] & 4294967295L;
      long j = aint1[1] & 4294967295L;
      long k = aint1[2] & 4294967295L;
      long l = aint1[3] & 4294967295L;
      long i1 = aint1[4] & 4294967295L;
      long j1 = 0L;
      long l1 = aint[0] & 4294967295L;
      j1 += l1 * i;
      aint2[0] = (int)j1;
      long j2;
      j1 = (j2 = j1 >>> 32) + l1 * j;
      aint2[1] = (int)j1;
      long k2;
      j1 = (k2 = j1 >>> 32) + l1 * k;
      aint2[2] = (int)j1;
      long l2;
      j1 = (l2 = j1 >>> 32) + l1 * l;
      aint2[3] = (int)j1;
      long i3;
      j1 = (i3 = j1 >>> 32) + l1 * i1;
      aint2[4] = (int)j1;
      j1 >>>= 32;
      aint2[5] = (int)j1;

      for (int j3 = 1; j3 < 5; ) {
         long k1 = 0L;
         long i2 = aint[j3] & 4294967295L;
         k1 += i2 * i + (aint2[j3 + 0] & 4294967295L);
         aint2[j3 + 0] = (int)k1;
         long k3;
         k1 = (k3 = k1 >>> 32) + i2 * j + (aint2[j3 + 1] & 4294967295L);
         aint2[j3 + 1] = (int)k1;
         long l3;
         k1 = (l3 = k1 >>> 32) + i2 * k + (aint2[j3 + 2] & 4294967295L);
         aint2[j3 + 2] = (int)k1;
         long i4;
         k1 = (i4 = k1 >>> 32) + i2 * l + (aint2[j3 + 3] & 4294967295L);
         aint2[j3 + 3] = (int)k1;
         long j4;
         k1 = (j4 = k1 >>> 32) + i2 * i1 + (aint2[j3 + 4] & 4294967295L);
         aint2[j3 + 4] = (int)k1;
         k1 >>>= 32;
         int l4 = j3 + 5;
         int i5 = (int)k1;
         j3++;
         aint2[l4] = i5;
      }
   }

   public static int spr_u00AC__u203B_/* $VF was: spr¬※ */(int[] aint, int[] aint1, int[] aint2) {
      long i = 0L;
      i = 0L + ((aint2[0] & 4294967295L) - (aint[0] & 4294967295L) - (aint1[0] & 4294967295L));
      aint2[0] = (int)i;
      long j;
      i = (j = i >> 32) + ((aint2[1] & 4294967295L) - (aint[1] & 4294967295L) - (aint1[1] & 4294967295L));
      aint2[1] = (int)i;
      long k;
      i = (k = i >> 32) + ((aint2[2] & 4294967295L) - (aint[2] & 4294967295L) - (aint1[2] & 4294967295L));
      aint2[2] = (int)i;
      long l;
      i = (l = i >> 32) + ((aint2[3] & 4294967295L) - (aint[3] & 4294967295L) - (aint1[3] & 4294967295L));
      aint2[3] = (int)i;
      long i1;
      i = (i1 = i >> 32) + ((aint2[4] & 4294967295L) - (aint[4] & 4294967295L) - (aint1[4] & 4294967295L));
      aint2[4] = (int)i;
      long j1;
      return (int)(j1 = i >> 32);
   }

   public static int spr_u244A__u203B_/* $VF was: spr⑊※ */(int[] aint, int[] aint1) {
      long i = 0L;
      i = 0L + (aint[0] & 4294967295L) + (aint1[0] & 4294967295L);
      aint1[0] = (int)i;
      long j;
      i = (j = i >>> 32) + (aint[1] & 4294967295L) + (aint1[1] & 4294967295L);
      aint1[1] = (int)i;
      long k;
      i = (k = i >>> 32) + (aint[2] & 4294967295L) + (aint1[2] & 4294967295L);
      aint1[2] = (int)i;
      long l;
      i = (l = i >>> 32) + (aint[3] & 4294967295L) + (aint1[3] & 4294967295L);
      aint1[3] = (int)i;
      long i1;
      i = (i1 = i >>> 32) + (aint[4] & 4294967295L) + (aint1[4] & 4294967295L);
      aint1[4] = (int)i;
      long j1;
      return (int)(j1 = i >>> 32);
   }

   public static int spr_u2543__u2042_/* $VF was: spr╃⁂ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k) {
      long l = 0L;
      l = 0L + ((aint[i + 0] & 4294967295L) - (aint1[j + 0] & 4294967295L));
      aint2[k + 0] = (int)l;
      long i1;
      l = (i1 = l >> 32) + ((aint[i + 1] & 4294967295L) - (aint1[j + 1] & 4294967295L));
      aint2[k + 1] = (int)l;
      long j1;
      l = (j1 = l >> 32) + ((aint[i + 2] & 4294967295L) - (aint1[j + 2] & 4294967295L));
      aint2[k + 2] = (int)l;
      long k1;
      l = (k1 = l >> 32) + ((aint[i + 3] & 4294967295L) - (aint1[j + 3] & 4294967295L));
      aint2[k + 3] = (int)l;
      long l1;
      l = (l1 = l >> 32) + ((aint[i + 4] & 4294967295L) - (aint1[j + 4] & 4294967295L));
      aint2[k + 4] = (int)l;
      long i2;
      return (int)(i2 = l >> 32);
   }

   public static boolean spr_u2546__u2042_/* $VF was: spr╆⁂ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k) {
      boolean flag;
      if (flag = spr_u2519__u203B_/* $VF was: spr┙※ */(aint, i, aint1, j)) {
         spr_u2543__u2042_/* $VF was: spr╃⁂ */(aint, i, aint1, j, aint2, k);
         return flag;
      } else {
         spr_u2543__u2042_/* $VF was: spr╃⁂ */(aint1, j, aint, i, aint2, k);
         return flag;
      }
   }

   public static int spr_u233B__u203B_/* $VF was: spr⌻※ */(int i, int j, int[] aint, int k) {
      long l = 0L;
      long i1 = i & 4294967295L;
      long j1 = j & 4294967295L;
      l += j1 * i1 + (aint[k + 0] & 4294967295L);
      aint[k + 0] = (int)l;
      long k1;
      l = (k1 = l >>> 32) + j1 + (aint[k + 1] & 4294967295L);
      aint[k + 1] = (int)l;
      long l1;
      l = (l1 = l >>> 32) + (aint[k + 2] & 4294967295L);
      aint[k + 2] = (int)l;
      long i2;
      return (i2 = l >>> 32) == 0L ? 0 : sprvih.spr_u257B__u203C_/* $VF was: spr╻‼ */(5, aint, k, 3);
   }

   public static int spr_u252A__u2042_/* $VF was: spr┪⁂ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k) {
      long l = aint1[j + 0] & 4294967295L;
      long i1 = aint1[j + 1] & 4294967295L;
      long j1 = aint1[j + 2] & 4294967295L;
      long k1 = aint1[j + 3] & 4294967295L;
      long l1 = aint1[j + 4] & 4294967295L;
      long i2 = 0L;

      int j2;
      for (int i4 = j2 = 0; i4 < 5; i4 = ++j2) {
         long k2 = 0L;
         long l2 = aint[i + j2] & 4294967295L;
         k2 += l2 * l + (aint2[k + 0] & 4294967295L);
         aint2[k + 0] = (int)k2;
         long i3;
         k2 = (i3 = k2 >>> 32) + l2 * i1 + (aint2[k + 1] & 4294967295L);
         aint2[k + 1] = (int)k2;
         long j3;
         k2 = (j3 = k2 >>> 32) + l2 * j1 + (aint2[k + 2] & 4294967295L);
         aint2[k + 2] = (int)k2;
         long k3;
         k2 = (k3 = k2 >>> 32) + l2 * k1 + (aint2[k + 3] & 4294967295L);
         aint2[k + 3] = (int)k2;
         long l3;
         k2 = (l3 = k2 >>> 32) + l2 * l1 + (aint2[k + 4] & 4294967295L);
         aint2[k + 4] = (int)k2;
         k2 >>>= 32;
         i2 += k2 + (aint2[k + 5] & 4294967295L);
         aint2[k + 5] = (int)i2;
         k++;
         i2 >>>= 32;
      }

      return (int)i2;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 2;
      int l1 = 4 << 3 ^ 5;
      int i2 = 3 << 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static void spr_u2594__u233A_/* $VF was: spr▔⌺ */(int[] aint, int i, int[] aint1, int j) {
      aint1[j + 0] = aint[i + 0];
      aint1[j + 1] = aint[i + 1];
      aint1[j + 2] = aint[i + 2];
      aint1[j + 3] = aint[i + 3];
      aint1[j + 4] = aint[i + 4];
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      long i = aint[0] & 4294967295L;
      int k = 0;
      int i1 = 4;
      int j1 = 10;

      do {
         long k5 = aint[i1];
         i1--;
         k5 = (k5 & 4294967295L) * (k5 & 4294967295L);
         j1--;
         long l1 = k5;
         int l5 = j1;
         int i6 = k << 31 | (int)(l1 >>> 33);
         j1--;
         aint1[l5] = i6;
         aint1[j1] = (int)(l1 >>> 1);
         k = (int)l1;
      } while (i1 > 0);

      long k1 = i * i;
      long j = k << 31 & 4294967295L | k1 >>> 33;
      aint1[0] = (int)k1;
      k = (int)(k1 >>> 32) & 1;
      long j4 = aint[1] & 4294967295L;
      k1 = aint1[2] & 4294967295L;
      int l;
      long i4;
      aint1[1] = (l = (int)(i4 = j + j4 * i)) << 1 | k;
      k = l >>> 31;
      k1 += i4 >>> 32;
      long l4 = aint[2] & 4294967295L;
      long i2 = aint1[3] & 4294967295L;
      long j2 = aint1[4] & 4294967295L;
      long k4;
      l = (int)(k4 = k1 + l4 * i);
      aint1[2] = l << 1 | k;
      k = l >>> 31;
      i2 += (k4 >>> 32) + l4 * j4;
      j2 += i2 >>> 32;
      i2 &= 4294967295L;
      long k2 = aint[3] & 4294967295L;
      long l2 = (aint1[5] & 4294967295L) + (j2 >>> 32);
      j2 &= 4294967295L;
      long i3 = (aint1[6] & 4294967295L) + (l2 >>> 32);
      l2 &= 4294967295L;
      long i5;
      l = (int)(i5 = i2 + k2 * i);
      aint1[3] = l << 1 | k;
      k = l >>> 31;
      j2 += (i5 >>> 32) + k2 * j4;
      l2 += (j2 >>> 32) + k2 * l4;
      j2 &= 4294967295L;
      i3 += l2 >>> 32;
      l2 &= 4294967295L;
      long j3 = aint[4] & 4294967295L;
      long k3 = (aint1[7] & 4294967295L) + (i3 >>> 32);
      i3 &= 4294967295L;
      long l3 = (aint1[8] & 4294967295L) + (k3 >>> 32);
      k3 &= 4294967295L;
      long j5;
      l = (int)(j5 = j2 + j3 * i);
      aint1[4] = l << 1 | k;
      k = l >>> 31;
      l2 += (j5 >>> 32) + j3 * j4;
      i3 += (l2 >>> 32) + j3 * l4;
      k3 += (i3 >>> 32) + j3 * k2;
      l3 += k3 >>> 32;
      l = (int)l2;
      aint1[5] = l << 1 | k;
      k = l >>> 31;
      l = (int)i3;
      aint1[6] = l << 1 | k;
      k = l >>> 31;
      l = (int)k3;
      aint1[7] = l << 1 | k;
      k = l >>> 31;
      l = (int)l3;
      aint1[8] = l << 1 | k;
      k = l >>> 31;
      l = aint1[9] + (int)(l3 >>> 32);
      aint1[9] = l << 1 | k;
   }

   public static int spr_u2449__u203B_/* $VF was: spr⑉※ */(int i, long j, int[] aint, int k) {
      long l = 0L;
      long i1 = i & 4294967295L;
      long j1 = j & 4294967295L;
      long l1;
      long l2 = l1 = l + i1 * j1 + (aint[k + 0] & 4294967295L);
      aint[k + 0] = (int)l1;
      l = l2 >>> 32;
      long k1 = j >>> 32;
      l += i1 * k1 + j1 + (aint[k + 1] & 4294967295L);
      aint[k + 1] = (int)l;
      long i2;
      l = (i2 = l >>> 32) + k1 + (aint[k + 2] & 4294967295L);
      aint[k + 2] = (int)l;
      long j2;
      l = (j2 = l >>> 32) + (aint[k + 3] & 4294967295L);
      aint[k + 3] = (int)l;
      long k2;
      return (k2 = l >>> 32) == 0L ? 0 : sprvih.spr_u257B__u203C_/* $VF was: spr╻‼ */(5, aint, k, 4);
   }

   public static void spr_u2242__u203B_/* $VF was: spr≂※ */(int[] aint, int[] aint1) {
      aint1[0] = aint[0];
      aint1[1] = aint[1];
      aint1[2] = aint[2];
      aint1[3] = aint[3];
      aint1[4] = aint[4];
   }

   public static int spr_u253E__u2042_/* $VF was: spr┾⁂ */(int i, int[] aint, int j, int[] aint1, int k) {
      long l = 0L;
      long i1 = i & 4294967295L;
      l += i1 * (aint[j + 0] & 4294967295L) + (aint1[k + 0] & 4294967295L);
      aint1[k + 0] = (int)l;
      long j1;
      l = (j1 = l >>> 32) + i1 * (aint[j + 1] & 4294967295L) + (aint1[k + 1] & 4294967295L);
      aint1[k + 1] = (int)l;
      long k1;
      l = (k1 = l >>> 32) + i1 * (aint[j + 2] & 4294967295L) + (aint1[k + 2] & 4294967295L);
      aint1[k + 2] = (int)l;
      long l1;
      l = (l1 = l >>> 32) + i1 * (aint[j + 3] & 4294967295L) + (aint1[k + 3] & 4294967295L);
      aint1[k + 3] = (int)l;
      long i2;
      l = (i2 = l >>> 32) + i1 * (aint[j + 4] & 4294967295L) + (aint1[k + 4] & 4294967295L);
      aint1[k + 4] = (int)l;
      long j2;
      return (int)(j2 = l >>> 32);
   }

   public static boolean spr_uFE3B__u203B_/* $VF was: spr︻※ */(int[] aint, int[] aint1) {
      int i;
      for (int l = i = 4; l >= 0; l = --i) {
         int j = aint[i] ^ Integer.MIN_VALUE;
         int k = aint1[i] ^ Integer.MIN_VALUE;
         if (j < k) {
            return false;
         }

         if (j > k) {
            return true;
         }
      }

      return true;
   }

   public static int spr_u2247__u203B_/* $VF was: spr≇※ */(int[] aint, int[] aint1, int[] aint2) {
      long i = 0L;
      i = 0L + (aint[0] & 4294967295L) + (aint1[0] & 4294967295L);
      aint2[0] = (int)i;
      long j;
      i = (j = i >>> 32) + (aint[1] & 4294967295L) + (aint1[1] & 4294967295L);
      aint2[1] = (int)i;
      long k;
      i = (k = i >>> 32) + (aint[2] & 4294967295L) + (aint1[2] & 4294967295L);
      aint2[2] = (int)i;
      long l;
      i = (l = i >>> 32) + (aint[3] & 4294967295L) + (aint1[3] & 4294967295L);
      aint2[3] = (int)i;
      long i1;
      i = (i1 = i >>> 32) + (aint[4] & 4294967295L) + (aint1[4] & 4294967295L);
      aint2[4] = (int)i;
      long j1;
      return (int)(j1 = i >>> 32);
   }

   public static int spr_u232D__u203B_/* $VF was: spr⌭※ */(int[] aint, int[] aint1, int[] aint2) {
      long i = 0L;
      i = 0L + (aint[0] & 4294967295L) + (aint1[0] & 4294967295L) + (aint2[0] & 4294967295L);
      aint2[0] = (int)i;
      long j;
      i = (j = i >>> 32) + (aint[1] & 4294967295L) + (aint1[1] & 4294967295L) + (aint2[1] & 4294967295L);
      aint2[1] = (int)i;
      long k;
      i = (k = i >>> 32) + (aint[2] & 4294967295L) + (aint1[2] & 4294967295L) + (aint2[2] & 4294967295L);
      aint2[2] = (int)i;
      long l;
      i = (l = i >>> 32) + (aint[3] & 4294967295L) + (aint1[3] & 4294967295L) + (aint2[3] & 4294967295L);
      aint2[3] = (int)i;
      long i1;
      i = (i1 = i >>> 32) + (aint[4] & 4294967295L) + (aint1[4] & 4294967295L) + (aint2[4] & 4294967295L);
      aint2[4] = (int)i;
      long j1;
      return (int)(j1 = i >>> 32);
   }

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      if (biginteger.signum() >= 0 && biginteger.bitLength() <= 160) {
         int[] aint = spr_u2447__u203B_/* $VF was: spr⑇※ */();

         int i;
         for (int j = i = 0; j < 5; j = i) {
            int k = i;
            int l = biginteger.intValue();
            i++;
            aint[k] = l;
            biginteger = biginteger.shiftRight(32);
         }

         return aint;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static long spr_u251B__u203B_/* $VF was: spr┛※ */(int i, int[] aint, int j, int[] aint1, int k, int[] aint2, int l) {
      long i1 = 0L;
      long j1 = i & 4294967295L;
      long k1 = aint[j + 0] & 4294967295L;
      i1 += j1 * k1 + (aint1[k + 0] & 4294967295L);
      aint2[l + 0] = (int)i1;
      i1 >>>= 32;
      long l1 = aint[j + 1] & 4294967295L;
      i1 += j1 * l1 + k1 + (aint1[k + 1] & 4294967295L);
      aint2[l + 1] = (int)i1;
      i1 >>>= 32;
      long i2 = aint[j + 2] & 4294967295L;
      i1 += j1 * i2 + l1 + (aint1[k + 2] & 4294967295L);
      aint2[l + 2] = (int)i1;
      i1 >>>= 32;
      long j2 = aint[j + 3] & 4294967295L;
      i1 += j1 * j2 + i2 + (aint1[k + 3] & 4294967295L);
      aint2[l + 3] = (int)i1;
      i1 >>>= 32;
      long k2 = aint[j + 4] & 4294967295L;
      i1 += j1 * k2 + j2 + (aint1[k + 4] & 4294967295L);
      aint2[l + 4] = (int)i1;
      long l2;
      return (l2 = i1 >>> 32) + k2;
   }

   public static int[] spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      int[] aint = new int[5];
      boolean flag = true;
      return aint;
   }

   public static int spr_u258A__u2042_/* $VF was: spr▊⁂ */(int i, int[] aint, int[] aint1, int j) {
      long k = 0L;
      long l = i & 4294967295L;
      int i1 = 0;

      do {
         k += l * (aint[i1] & 4294967295L);
         aint1[j + i1] = (int)k;
         i1++;
         k >>>= 32;
      } while (i1 < 5);

      return (int)k;
   }

   public static int spr_u224B__u203B_/* $VF was: spr≋※ */(int[] aint, int[] aint1) {
      long i = 0L;
      i = 0L + ((aint1[0] & 4294967295L) - (aint[0] & 4294967295L));
      aint1[0] = (int)i;
      long j;
      i = (j = i >> 32) + ((aint1[1] & 4294967295L) - (aint[1] & 4294967295L));
      aint1[1] = (int)i;
      long k;
      i = (k = i >> 32) + ((aint1[2] & 4294967295L) - (aint[2] & 4294967295L));
      aint1[2] = (int)i;
      long l;
      i = (l = i >> 32) + ((aint1[3] & 4294967295L) - (aint[3] & 4294967295L));
      aint1[3] = (int)i;
      long i1;
      i = (i1 = i >> 32) + ((aint1[4] & 4294967295L) - (aint[4] & 4294967295L));
      aint1[4] = (int)i;
      long j1;
      return (int)(j1 = i >> 32);
   }

   public static int spr_u252F__u2042_/* $VF was: spr┯⁂ */(int i, long j, int[] aint, int k) {
      long l = 0L;
      long i1 = i & 4294967295L;
      l += i1 * (j & 4294967295L) + (aint[k + 0] & 4294967295L);
      aint[k + 0] = (int)l;
      long j1;
      l = (j1 = l >>> 32) + i1 * (j >>> 32) + (aint[k + 1] & 4294967295L);
      aint[k + 1] = (int)l;
      long k1;
      l = (k1 = l >>> 32) + (aint[k + 2] & 4294967295L);
      aint[k + 2] = (int)l;
      long l1;
      return (l1 = l >>> 32) == 0L ? 0 : sprvih.spr_u257B__u203C_/* $VF was: spr╻‼ */(5, aint, k, 3);
   }

   public static void spr_uFE3C__u203B_/* $VF was: spr︼※ */(int[] aint) {
      aint[0] = 0;
      aint[1] = 0;
      aint[2] = 0;
      aint[3] = 0;
      aint[4] = 0;
   }

   public static int spr_u2102__u2042_/* $VF was: sprℂ⁂ */(int[] aint, int i, int[] aint1, int j, int k) {
      long l = (k & 4294967295L) + (aint[i + 0] & 4294967295L) + (aint1[j + 0] & 4294967295L);
      aint1[j + 0] = (int)l;
      long i1;
      l = (i1 = l >>> 32) + (aint[i + 1] & 4294967295L) + (aint1[j + 1] & 4294967295L);
      aint1[j + 1] = (int)l;
      long j1;
      l = (j1 = l >>> 32) + (aint[i + 2] & 4294967295L) + (aint1[j + 2] & 4294967295L);
      aint1[j + 2] = (int)l;
      long k1;
      l = (k1 = l >>> 32) + (aint[i + 3] & 4294967295L) + (aint1[j + 3] & 4294967295L);
      aint1[j + 3] = (int)l;
      long l1;
      l = (l1 = l >>> 32) + (aint[i + 4] & 4294967295L) + (aint1[j + 4] & 4294967295L);
      aint1[j + 4] = (int)l;
      long i2;
      return (int)(i2 = l >>> 32);
   }

   public static BigInteger spr_u2580__u2042_/* $VF was: spr▀⁂ */(int[] aint) {
      byte[] abyte1 = new byte[20];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int k = i = 0; k < 5; k = ++i) {
         int j;
         if ((j = aint[i]) != 0) {
            sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(j, abyte, 4 - i << 2);
         }
      }

      return new BigInteger(1, abyte);
   }

   public static int spr_u232D__u233A_/* $VF was: spr⌭⌺ */(int i, int j, int[] aint, int k) {
      long l = 0L;
      long i1 = i & 4294967295L;
      long j1 = j & 4294967295L;
      long k1;
      long i2 = k1 = l + j1 * i1 + (aint[k + 0] & 4294967295L);
      aint[k + 0] = (int)k1;
      l = (i2 >>> 32) + (aint[k + 1] & 4294967295L);
      aint[k + 1] = (int)l;
      long l1;
      return (l1 = l >>> 32) == 0L ? 0 : sprvih.spr_u257B__u203C_/* $VF was: spr╻‼ */(5, aint, k, 2);
   }

   public static boolean spr_u2519__u203B_/* $VF was: spr┙※ */(int[] aint, int i, int[] aint1, int j) {
      int k;
      for (int j1 = k = 4; j1 >= 0; j1 = --k) {
         int l = aint[i + k] ^ Integer.MIN_VALUE;
         int i1 = aint1[j + k] ^ Integer.MIN_VALUE;
         if (l < i1) {
            return false;
         }

         if (l > i1) {
            return true;
         }
      }

      return true;
   }

   public static boolean spr_u21A1__u203B_/* $VF was: spr↡※ */(int[] aint) {
      if (aint[0] != 1) {
         return false;
      }

      int i;
      for (int j = i = 1; j < 5; j = ++i) {
         if (aint[i] != 0) {
            return false;
         }
      }

      return true;
   }
}
