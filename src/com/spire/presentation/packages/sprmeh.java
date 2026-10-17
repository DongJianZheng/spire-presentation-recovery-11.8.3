package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprmeh {
   private static final long spr_u2031_ = 4294967295L;

   public static long[] spr_u2328__u233A_/* $VF was: spr⌨⌺ */() {
      long[] along = new long[4];
      boolean flag = true;
      return along;
   }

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
      k = (l1 = k >> 32) + ((aint1[j + 5] & 4294967295L) - (aint[i + 5] & 4294967295L));
      aint1[j + 5] = (int)k;
      long i2;
      k = (i2 = k >> 32) + ((aint1[j + 6] & 4294967295L) - (aint[i + 6] & 4294967295L));
      aint1[j + 6] = (int)k;
      long j2;
      k = (j2 = k >> 32) + ((aint1[j + 7] & 4294967295L) - (aint[i + 7] & 4294967295L));
      aint1[j + 7] = (int)k;
      long k2;
      return (int)(k2 = k >> 32);
   }

   public static void spr_u215E__u2042_/* $VF was: spr⅞⁂ */(int[] aint, int[] aint1, int[] aint2) {
      long i = aint1[0] & 4294967295L;
      long j = aint1[1] & 4294967295L;
      long k = aint1[2] & 4294967295L;
      long l = aint1[3] & 4294967295L;
      long i1 = aint1[4] & 4294967295L;
      long j1 = aint1[5] & 4294967295L;
      long k1 = aint1[6] & 4294967295L;
      long l1 = aint1[7] & 4294967295L;
      long i2 = 0L;
      long k2 = aint[0] & 4294967295L;
      i2 += k2 * i;
      aint2[0] = (int)i2;
      long i3;
      i2 = (i3 = i2 >>> 32) + k2 * j;
      aint2[1] = (int)i2;
      long j3;
      i2 = (j3 = i2 >>> 32) + k2 * k;
      aint2[2] = (int)i2;
      long k3;
      i2 = (k3 = i2 >>> 32) + k2 * l;
      aint2[3] = (int)i2;
      long l3;
      i2 = (l3 = i2 >>> 32) + k2 * i1;
      aint2[4] = (int)i2;
      long i4;
      i2 = (i4 = i2 >>> 32) + k2 * j1;
      aint2[5] = (int)i2;
      long j4;
      i2 = (j4 = i2 >>> 32) + k2 * k1;
      aint2[6] = (int)i2;
      long k4;
      i2 = (k4 = i2 >>> 32) + k2 * l1;
      aint2[7] = (int)i2;
      i2 >>>= 32;
      aint2[8] = (int)i2;

      for (int l4 = 1; l4 < 8; ) {
         long j2 = 0L;
         long l2 = aint[l4] & 4294967295L;
         j2 += l2 * i + (aint2[l4 + 0] & 4294967295L);
         aint2[l4 + 0] = (int)j2;
         long i5;
         j2 = (i5 = j2 >>> 32) + l2 * j + (aint2[l4 + 1] & 4294967295L);
         aint2[l4 + 1] = (int)j2;
         long j5;
         j2 = (j5 = j2 >>> 32) + l2 * k + (aint2[l4 + 2] & 4294967295L);
         aint2[l4 + 2] = (int)j2;
         long k5;
         j2 = (k5 = j2 >>> 32) + l2 * l + (aint2[l4 + 3] & 4294967295L);
         aint2[l4 + 3] = (int)j2;
         long l5;
         j2 = (l5 = j2 >>> 32) + l2 * i1 + (aint2[l4 + 4] & 4294967295L);
         aint2[l4 + 4] = (int)j2;
         long i6;
         j2 = (i6 = j2 >>> 32) + l2 * j1 + (aint2[l4 + 5] & 4294967295L);
         aint2[l4 + 5] = (int)j2;
         long j6;
         j2 = (j6 = j2 >>> 32) + l2 * k1 + (aint2[l4 + 6] & 4294967295L);
         aint2[l4 + 6] = (int)j2;
         long k6;
         j2 = (k6 = j2 >>> 32) + l2 * l1 + (aint2[l4 + 7] & 4294967295L);
         aint2[l4 + 7] = (int)j2;
         j2 >>>= 32;
         int i7 = l4 + 8;
         int j7 = (int)j2;
         l4++;
         aint2[i7] = j7;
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
      i1 >>>= 32;
      long l2 = aint[j + 5] & 4294967295L;
      i1 += j1 * l2 + k2 + (aint1[k + 5] & 4294967295L);
      aint2[l + 5] = (int)i1;
      i1 >>>= 32;
      long i3 = aint[j + 6] & 4294967295L;
      i1 += j1 * i3 + l2 + (aint1[k + 6] & 4294967295L);
      aint2[l + 6] = (int)i1;
      i1 >>>= 32;
      long j3 = aint[j + 7] & 4294967295L;
      i1 += j1 * j3 + i3 + (aint1[k + 7] & 4294967295L);
      aint2[l + 7] = (int)i1;
      long k3;
      return (k3 = i1 >>> 32) + j3;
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

   public static long[] spr_u250C__u233A_/* $VF was: spr┌⌺ */() {
      long[] along = new long[8];
      boolean flag = true;
      return along;
   }

   public static int spr_u2328__u203B_/* $VF was: spr⌨※ */(int i, int[] aint, int[] aint1) {
      long j = 0L;
      long k = i & 4294967295L;
      j += k * (aint1[0] & 4294967295L) + (aint[0] & 4294967295L);
      aint1[0] = (int)j;
      long l;
      j = (l = j >>> 32) + k * (aint1[1] & 4294967295L) + (aint[1] & 4294967295L);
      aint1[1] = (int)j;
      long i1;
      j = (i1 = j >>> 32) + k * (aint1[2] & 4294967295L) + (aint[2] & 4294967295L);
      aint1[2] = (int)j;
      long j1;
      j = (j1 = j >>> 32) + k * (aint1[3] & 4294967295L) + (aint[3] & 4294967295L);
      aint1[3] = (int)j;
      long k1;
      j = (k1 = j >>> 32) + k * (aint1[4] & 4294967295L) + (aint[4] & 4294967295L);
      aint1[4] = (int)j;
      long l1;
      j = (l1 = j >>> 32) + k * (aint1[5] & 4294967295L) + (aint[5] & 4294967295L);
      aint1[5] = (int)j;
      long i2;
      j = (i2 = j >>> 32) + k * (aint1[6] & 4294967295L) + (aint[6] & 4294967295L);
      aint1[6] = (int)j;
      long j2;
      j = (j2 = j >>> 32) + k * (aint1[7] & 4294967295L) + (aint[7] & 4294967295L);
      aint1[7] = (int)j;
      long k2;
      return (int)(k2 = j >>> 32);
   }

   public static int spr_u2103__u2042_/* $VF was: spr℃⁂ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k) {
      long l = 0L;
      l = 0L + (aint[i + 0] & 4294967295L) + (aint1[j + 0] & 4294967295L) + (aint2[k + 0] & 4294967295L);
      aint2[k + 0] = (int)l;
      long i1;
      l = (i1 = l >>> 32) + (aint[i + 1] & 4294967295L) + (aint1[j + 1] & 4294967295L) + (aint2[k + 1] & 4294967295L);
      aint2[k + 1] = (int)l;
      long j1;
      l = (j1 = l >>> 32) + (aint[i + 2] & 4294967295L) + (aint1[j + 2] & 4294967295L) + (aint2[k + 2] & 4294967295L);
      aint2[k + 2] = (int)l;
      long k1;
      l = (k1 = l >>> 32) + (aint[i + 3] & 4294967295L) + (aint1[j + 3] & 4294967295L) + (aint2[k + 3] & 4294967295L);
      aint2[k + 3] = (int)l;
      long l1;
      l = (l1 = l >>> 32) + (aint[i + 4] & 4294967295L) + (aint1[j + 4] & 4294967295L) + (aint2[k + 4] & 4294967295L);
      aint2[k + 4] = (int)l;
      long i2;
      l = (i2 = l >>> 32) + (aint[i + 5] & 4294967295L) + (aint1[j + 5] & 4294967295L) + (aint2[k + 5] & 4294967295L);
      aint2[k + 5] = (int)l;
      long j2;
      l = (j2 = l >>> 32) + (aint[i + 6] & 4294967295L) + (aint1[j + 6] & 4294967295L) + (aint2[k + 6] & 4294967295L);
      aint2[k + 6] = (int)l;
      long k2;
      l = (k2 = l >>> 32) + (aint[i + 7] & 4294967295L) + (aint1[j + 7] & 4294967295L) + (aint2[k + 7] & 4294967295L);
      aint2[k + 7] = (int)l;
      long l2;
      return (int)(l2 = l >>> 32);
   }

   public static void spr_u2026__u233A_/* $VF was: spr…⌺ */(int[] aint, int[] aint1, int[] aint2) {
      long i = aint[0] & 4294967295L;
      long j = aint[1] & 4294967295L;
      long k = aint[2] & 4294967295L;
      long l = aint[3] & 4294967295L;
      long i1 = aint[4] & 4294967295L;
      long j1 = aint[5] & 4294967295L;
      long k1 = aint[6] & 4294967295L;
      long l1 = aint[7] & 4294967295L;
      long i2 = 0L;
      long k2 = aint1[0] & 4294967295L;
      i2 += k2 * i;
      aint2[0] = (int)i2;
      long i3;
      i2 = (i3 = i2 >>> 32) + k2 * j;
      aint2[1] = (int)i2;
      long j3;
      i2 = (j3 = i2 >>> 32) + k2 * k;
      aint2[2] = (int)i2;
      long k3;
      i2 = (k3 = i2 >>> 32) + k2 * l;
      aint2[3] = (int)i2;
      long l3;
      i2 = (l3 = i2 >>> 32) + k2 * i1;
      aint2[4] = (int)i2;
      long i4;
      i2 = (i4 = i2 >>> 32) + k2 * j1;
      aint2[5] = (int)i2;
      long j4;
      i2 = (j4 = i2 >>> 32) + k2 * k1;
      aint2[6] = (int)i2;
      long k4;
      i2 = (k4 = i2 >>> 32) + k2 * l1;
      aint2[7] = (int)i2;
      i2 >>>= 32;
      aint2[8] = (int)i2;

      for (int l4 = 1; l4 < 4; ) {
         long j2 = 0L;
         long l2 = aint1[l4] & 4294967295L;
         j2 += l2 * i + (aint2[l4 + 0] & 4294967295L);
         aint2[l4 + 0] = (int)j2;
         long i5;
         j2 = (i5 = j2 >>> 32) + l2 * j + (aint2[l4 + 1] & 4294967295L);
         aint2[l4 + 1] = (int)j2;
         long j5;
         j2 = (j5 = j2 >>> 32) + l2 * k + (aint2[l4 + 2] & 4294967295L);
         aint2[l4 + 2] = (int)j2;
         long k5;
         j2 = (k5 = j2 >>> 32) + l2 * l + (aint2[l4 + 3] & 4294967295L);
         aint2[l4 + 3] = (int)j2;
         long l5;
         j2 = (l5 = j2 >>> 32) + l2 * i1 + (aint2[l4 + 4] & 4294967295L);
         aint2[l4 + 4] = (int)j2;
         long i6;
         j2 = (i6 = j2 >>> 32) + l2 * j1 + (aint2[l4 + 5] & 4294967295L);
         aint2[l4 + 5] = (int)j2;
         long j6;
         j2 = (j6 = j2 >>> 32) + l2 * k1 + (aint2[l4 + 6] & 4294967295L);
         aint2[l4 + 6] = (int)j2;
         long k6;
         j2 = (k6 = j2 >>> 32) + l2 * l1 + (aint2[l4 + 7] & 4294967295L);
         aint2[l4 + 7] = (int)j2;
         j2 >>>= 32;
         int i7 = l4 + 8;
         int j7 = (int)j2;
         l4++;
         aint2[i7] = j7;
      }
   }

   public static int spr_u2122__u2339_/* $VF was: spr™⌹ */(int[] aint, int i, int[] aint1, int j, int k) {
      long l = (k & 4294967295L) + ((aint1[j + 0] & 4294967295L) - (aint[i + 0] & 4294967295L));
      aint1[j + 0] = (int)l;
      long i1;
      l = (i1 = l >> 32) + ((aint1[j + 1] & 4294967295L) - (aint[i + 1] & 4294967295L));
      aint1[j + 1] = (int)l;
      long j1;
      l = (j1 = l >> 32) + ((aint1[j + 2] & 4294967295L) - (aint[i + 2] & 4294967295L));
      aint1[j + 2] = (int)l;
      long k1;
      l = (k1 = l >> 32) + ((aint1[j + 3] & 4294967295L) - (aint[i + 3] & 4294967295L));
      aint1[j + 3] = (int)l;
      long l1;
      l = (l1 = l >> 32) + ((aint1[j + 4] & 4294967295L) - (aint[i + 4] & 4294967295L));
      aint1[j + 4] = (int)l;
      long i2;
      l = (i2 = l >> 32) + ((aint1[j + 5] & 4294967295L) - (aint[i + 5] & 4294967295L));
      aint1[j + 5] = (int)l;
      long j2;
      l = (j2 = l >> 32) + ((aint1[j + 6] & 4294967295L) - (aint[i + 6] & 4294967295L));
      aint1[j + 6] = (int)l;
      long k2;
      l = (k2 = l >> 32) + ((aint1[j + 7] & 4294967295L) - (aint[i + 7] & 4294967295L));
      aint1[j + 7] = (int)l;
      long l2;
      return (int)(l2 = l >> 32);
   }

   public static int spr_u25A7__u2339_/* $VF was: spr▧⌹ */(int[] aint, int[] aint1, int i) {
      long j = (i & 4294967295L) + (aint[0] & 4294967295L) + (aint1[0] & 4294967295L);
      aint1[0] = (int)j;
      long k;
      j = (k = j >>> 32) + (aint[1] & 4294967295L) + (aint1[1] & 4294967295L);
      aint1[1] = (int)j;
      long l;
      j = (l = j >>> 32) + (aint[2] & 4294967295L) + (aint1[2] & 4294967295L);
      aint1[2] = (int)j;
      long i1;
      j = (i1 = j >>> 32) + (aint[3] & 4294967295L) + (aint1[3] & 4294967295L);
      aint1[3] = (int)j;
      long j1;
      j = (j1 = j >>> 32) + (aint[4] & 4294967295L) + (aint1[4] & 4294967295L);
      aint1[4] = (int)j;
      long k1;
      j = (k1 = j >>> 32) + (aint[5] & 4294967295L) + (aint1[5] & 4294967295L);
      aint1[5] = (int)j;
      long l1;
      j = (l1 = j >>> 32) + (aint[6] & 4294967295L) + (aint1[6] & 4294967295L);
      aint1[6] = (int)j;
      long i2;
      j = (i2 = j >>> 32) + (aint[7] & 4294967295L) + (aint1[7] & 4294967295L);
      aint1[7] = (int)j;
      long j2;
      return (int)(j2 = j >>> 32);
   }

   public static BigInteger spr_u2580__u2042_/* $VF was: spr▀⁂ */(int[] aint) {
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int k = i = 0; k < 8; k = ++i) {
         int j;
         if ((j = aint[i]) != 0) {
            sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(j, abyte, 7 - i << 2);
         }
      }

      return new BigInteger(1, abyte);
   }

   public static void spr_u2242__u203B_/* $VF was: spr≂※ */(int[] aint, int[] aint1) {
      aint1[0] = aint[0];
      aint1[1] = aint[1];
      aint1[2] = aint[2];
      aint1[3] = aint[3];
      aint1[4] = aint[4];
      aint1[5] = aint[5];
      aint1[6] = aint[6];
      aint1[7] = aint[7];
   }

   public static int[] spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      int[] aint = new int[8];
      boolean flag = true;
      return aint;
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
      k = (l1 = k >>> 32) + (aint[i + 5] & 4294967295L) + (aint1[j + 5] & 4294967295L);
      aint[i + 5] = (int)k;
      aint1[j + 5] = (int)k;
      long i2;
      k = (i2 = k >>> 32) + (aint[i + 6] & 4294967295L) + (aint1[j + 6] & 4294967295L);
      aint[i + 6] = (int)k;
      aint1[j + 6] = (int)k;
      long j2;
      k = (j2 = k >>> 32) + (aint[i + 7] & 4294967295L) + (aint1[j + 7] & 4294967295L);
      aint[i + 7] = (int)k;
      aint1[j + 7] = (int)k;
      long k2;
      return (int)(k2 = k >>> 32);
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
      i = (j1 = i >>> 32) + (aint[5] & 4294967295L) + (aint1[5] & 4294967295L);
      aint1[5] = (int)i;
      long k1;
      i = (k1 = i >>> 32) + (aint[6] & 4294967295L) + (aint1[6] & 4294967295L);
      aint1[6] = (int)i;
      long l1;
      i = (l1 = i >>> 32) + (aint[7] & 4294967295L) + (aint1[7] & 4294967295L);
      aint1[7] = (int)i;
      long i2;
      return (int)(i2 = i >>> 32);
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
      return (k2 = l >>> 32) == 0L ? 0 : sprvih.spr_u257B__u203C_/* $VF was: spr╻‼ */(8, aint, k, 4);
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
      l = (i2 = l >> 32) + ((aint[i + 5] & 4294967295L) - (aint1[j + 5] & 4294967295L));
      aint2[k + 5] = (int)l;
      long j2;
      l = (j2 = l >> 32) + ((aint[i + 6] & 4294967295L) - (aint1[j + 6] & 4294967295L));
      aint2[k + 6] = (int)l;
      long k2;
      l = (k2 = l >> 32) + ((aint[i + 7] & 4294967295L) - (aint1[j + 7] & 4294967295L));
      aint2[k + 7] = (int)l;
      long l2;
      return (int)(l2 = l >> 32);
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
      } while (i1 < 8);

      return (int)k;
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
      i = (j1 = i >> 32) + ((aint[5] & 4294967295L) - (aint1[5] & 4294967295L));
      aint2[5] = (int)i;
      long k1;
      i = (k1 = i >> 32) + ((aint[6] & 4294967295L) - (aint1[6] & 4294967295L));
      aint2[6] = (int)i;
      long l1;
      i = (l1 = i >> 32) + ((aint[7] & 4294967295L) - (aint1[7] & 4294967295L));
      aint2[7] = (int)i;
      long i2;
      return (int)(i2 = i >> 32);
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
      i = (j1 = i >> 32) + ((aint2[5] & 4294967295L) - (aint[5] & 4294967295L) - (aint1[5] & 4294967295L));
      aint2[5] = (int)i;
      long k1;
      i = (k1 = i >> 32) + ((aint2[6] & 4294967295L) - (aint[6] & 4294967295L) - (aint1[6] & 4294967295L));
      aint2[6] = (int)i;
      long l1;
      i = (l1 = i >> 32) + ((aint2[7] & 4294967295L) - (aint[7] & 4294967295L) - (aint1[7] & 4294967295L));
      aint2[7] = (int)i;
      long i2;
      return (int)(i2 = i >> 32);
   }

   public static void spr_u2019__u233A_/* $VF was: spr’⌺ */(long[] along, int i, long[] along1, int j) {
      along1[j + 0] = along[i + 0];
      along1[j + 1] = along[i + 1];
      along1[j + 2] = along[i + 2];
      along1[j + 3] = along[i + 3];
   }

   public static void spr_u251E__u233A_/* $VF was: spr┞⌺ */(long[] along, long[] along1) {
      along1[0] = along[0];
      along1[1] = along[1];
      along1[2] = along[2];
      along1[3] = along[3];
   }

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      if (biginteger.signum() >= 0 && biginteger.bitLength() <= 256) {
         int[] aint = spr_u2447__u203B_/* $VF was: spr⑇※ */();

         int i;
         for (int j = i = 0; j < 8; j = i) {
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

   public static int spr_u2158__u2339_/* $VF was: spr⅘⌹ */(int[] aint, int[] aint1, int i) {
      long j = (i & 4294967295L) + ((aint1[0] & 4294967295L) - (aint[0] & 4294967295L));
      aint1[0] = (int)j;
      long k;
      j = (k = j >> 32) + ((aint1[1] & 4294967295L) - (aint[1] & 4294967295L));
      aint1[1] = (int)j;
      long l;
      j = (l = j >> 32) + ((aint1[2] & 4294967295L) - (aint[2] & 4294967295L));
      aint1[2] = (int)j;
      long i1;
      j = (i1 = j >> 32) + ((aint1[3] & 4294967295L) - (aint[3] & 4294967295L));
      aint1[3] = (int)j;
      long j1;
      j = (j1 = j >> 32) + ((aint1[4] & 4294967295L) - (aint[4] & 4294967295L));
      aint1[4] = (int)j;
      long k1;
      j = (k1 = j >> 32) + ((aint1[5] & 4294967295L) - (aint[5] & 4294967295L));
      aint1[5] = (int)j;
      long l1;
      j = (l1 = j >> 32) + ((aint1[6] & 4294967295L) - (aint[6] & 4294967295L));
      aint1[6] = (int)j;
      long i2;
      j = (i2 = j >> 32) + ((aint1[7] & 4294967295L) - (aint[7] & 4294967295L));
      aint1[7] = (int)j;
      long j2;
      return (int)(j2 = j >> 32);
   }

   public static boolean spr_uFE3B__u203B_/* $VF was: spr︻※ */(int[] aint, int[] aint1) {
      int i;
      for (int l = i = 7; l >= 0; l = --i) {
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

   public static int[] spr_u00B6__u203B_/* $VF was: spr¶※ */() {
      int[] aint = new int[16];
      boolean flag = true;
      return aint;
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
      l = (i2 = l >>> 32) + (aint[i + 5] & 4294967295L) + (aint1[j + 5] & 4294967295L);
      aint1[j + 5] = (int)l;
      long j2;
      l = (j2 = l >>> 32) + (aint[i + 6] & 4294967295L) + (aint1[j + 6] & 4294967295L);
      aint1[j + 6] = (int)l;
      long k2;
      l = (k2 = l >>> 32) + (aint[i + 7] & 4294967295L) + (aint1[j + 7] & 4294967295L);
      aint1[j + 7] = (int)l;
      long l2;
      return (int)(l2 = l >>> 32);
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
      return (l1 = l >>> 32) == 0L ? 0 : sprvih.spr_u257B__u203C_/* $VF was: spr╻‼ */(8, aint, k, 3);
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
      i = (j1 = i >> 32) + ((aint1[5] & 4294967295L) - (aint[5] & 4294967295L));
      aint1[5] = (int)i;
      long k1;
      i = (k1 = i >> 32) + ((aint1[6] & 4294967295L) - (aint[6] & 4294967295L));
      aint1[6] = (int)i;
      long l1;
      i = (l1 = i >> 32) + ((aint1[7] & 4294967295L) - (aint[7] & 4294967295L));
      aint1[7] = (int)i;
      long i2;
      return (int)(i2 = i >> 32);
   }

   public static void spr_u25A6__u2042_/* $VF was: spr▦⁂ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k) {
      long l = aint1[j + 0] & 4294967295L;
      long i1 = aint1[j + 1] & 4294967295L;
      long j1 = aint1[j + 2] & 4294967295L;
      long k1 = aint1[j + 3] & 4294967295L;
      long l1 = aint1[j + 4] & 4294967295L;
      long i2 = aint1[j + 5] & 4294967295L;
      long j2 = aint1[j + 6] & 4294967295L;
      long k2 = aint1[j + 7] & 4294967295L;
      long l2 = 0L;
      long j3 = aint[i + 0] & 4294967295L;
      l2 += j3 * l;
      aint2[k + 0] = (int)l2;
      long l3;
      l2 = (l3 = l2 >>> 32) + j3 * i1;
      aint2[k + 1] = (int)l2;
      long i4;
      l2 = (i4 = l2 >>> 32) + j3 * j1;
      aint2[k + 2] = (int)l2;
      long j4;
      l2 = (j4 = l2 >>> 32) + j3 * k1;
      aint2[k + 3] = (int)l2;
      long k4;
      l2 = (k4 = l2 >>> 32) + j3 * l1;
      aint2[k + 4] = (int)l2;
      long l4;
      l2 = (l4 = l2 >>> 32) + j3 * i2;
      aint2[k + 5] = (int)l2;
      long i5;
      l2 = (i5 = l2 >>> 32) + j3 * j2;
      aint2[k + 6] = (int)l2;
      long j5;
      l2 = (j5 = l2 >>> 32) + j3 * k2;
      aint2[k + 7] = (int)l2;
      l2 >>>= 32;
      aint2[k + 8] = (int)l2;

      for (int k5 = 1; k5 < 8; ) {
         long i3 = 0L;
         k++;
         long k3 = aint[i + k5] & 4294967295L;
         i3 += k3 * l + (aint2[k + 0] & 4294967295L);
         aint2[k + 0] = (int)i3;
         long l5;
         i3 = (l5 = i3 >>> 32) + k3 * i1 + (aint2[k + 1] & 4294967295L);
         aint2[k + 1] = (int)i3;
         long i6;
         i3 = (i6 = i3 >>> 32) + k3 * j1 + (aint2[k + 2] & 4294967295L);
         aint2[k + 2] = (int)i3;
         long j6;
         i3 = (j6 = i3 >>> 32) + k3 * k1 + (aint2[k + 3] & 4294967295L);
         aint2[k + 3] = (int)i3;
         long k6;
         i3 = (k6 = i3 >>> 32) + k3 * l1 + (aint2[k + 4] & 4294967295L);
         aint2[k + 4] = (int)i3;
         long l6;
         i3 = (l6 = i3 >>> 32) + k3 * i2 + (aint2[k + 5] & 4294967295L);
         aint2[k + 5] = (int)i3;
         long i7;
         i3 = (i7 = i3 >>> 32) + k3 * j2 + (aint2[k + 6] & 4294967295L);
         aint2[k + 6] = (int)i3;
         long j7;
         i3 = (j7 = i3 >>> 32) + k3 * k2 + (aint2[k + 7] & 4294967295L);
         aint2[k + 7] = (int)i3;
         i3 >>>= 32;
         int l7 = k + 8;
         int i8 = (int)i3;
         k5++;
         aint2[l7] = i8;
      }
   }

   public static boolean spr_u21A1__u203B_/* $VF was: spr↡※ */(int[] aint) {
      if (aint[0] != 1) {
         return false;
      }

      int i;
      for (int j = i = 1; j < 8; j = ++i) {
         if (aint[i] != 0) {
            return false;
         }
      }

      return true;
   }

   public static int spr_u21C6__u203B_/* $VF was: spr⇆※ */(int i, int[] aint, int j, int[] aint1, int k) {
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
      l = (j2 = l >>> 32) + i1 * (aint[j + 5] & 4294967295L) + (aint1[k + 5] & 4294967295L);
      aint1[k + 5] = (int)l;
      long k2;
      l = (k2 = l >>> 32) + i1 * (aint[j + 6] & 4294967295L) + (aint1[k + 6] & 4294967295L);
      aint1[k + 6] = (int)l;
      long l2;
      l = (l2 = l >>> 32) + i1 * (aint[j + 7] & 4294967295L) + (aint1[k + 7] & 4294967295L);
      aint1[k + 7] = (int)l;
      long i3;
      return (int)(i3 = l >>> 32);
   }

   public static boolean spr_u2519__u203B_/* $VF was: spr┙※ */(int[] aint, int i, int[] aint1, int j) {
      int k;
      for (int j1 = k = 7; j1 >= 0; j1 = --k) {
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
      i = (j1 = i >>> 32) + (aint[5] & 4294967295L) + (aint1[5] & 4294967295L);
      aint2[5] = (int)i;
      long k1;
      i = (k1 = i >>> 32) + (aint[6] & 4294967295L) + (aint1[6] & 4294967295L);
      aint2[6] = (int)i;
      long l1;
      i = (l1 = i >>> 32) + (aint[7] & 4294967295L) + (aint1[7] & 4294967295L);
      aint2[7] = (int)i;
      long i2;
      return (int)(i2 = i >>> 32);
   }

   public static boolean spr_u2580__u233A_/* $VF was: spr▀⌺ */(long[] along) {
      int i;
      for (int j = i = 0; j < 4; j = ++i) {
         if (along[i] != 0L) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u251F__u2042_/* $VF was: spr┟⁂ */(int[] aint, int[] aint1) {
      int i;
      for (int j = i = 7; j >= 0; j = --i) {
         if (aint[i] != aint1[i]) {
            return false;
         }
      }

      return true;
   }

   public static void spr_uFE3C__u203B_/* $VF was: spr︼※ */(int[] aint) {
      aint[0] = 0;
      aint[1] = 0;
      aint[2] = 0;
      aint[3] = 0;
      aint[4] = 0;
      aint[5] = 0;
      aint[6] = 0;
      aint[7] = 0;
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
      return (i2 = l >>> 32) == 0L ? 0 : sprvih.spr_u257B__u203C_/* $VF was: spr╻‼ */(8, aint, k, 3);
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      long i = aint[0] & 4294967295L;
      int k = 0;
      int i1 = 7;
      int j1 = 16;

      do {
         long l8 = aint[i1];
         i1--;
         l8 = (l8 & 4294967295L) * (l8 & 4294967295L);
         j1--;
         long l1 = l8;
         int i9 = j1;
         int j9 = k << 31 | (int)(l1 >>> 33);
         j1--;
         aint1[i9] = j9;
         aint1[j1] = (int)(l1 >>> 1);
         k = (int)l1;
      } while (i1 > 0);

      long k1 = i * i;
      long j = k << 31 & 4294967295L | k1 >>> 33;
      aint1[0] = (int)k1;
      k = (int)(k1 >>> 32) & 1;
      long k6 = aint[1] & 4294967295L;
      k1 = aint1[2] & 4294967295L;
      int l;
      long j6;
      aint1[1] = (l = (int)(j6 = j + k6 * i)) << 1 | k;
      k = l >>> 31;
      k1 += j6 >>> 32;
      long i7 = aint[2] & 4294967295L;
      long i2 = aint1[3] & 4294967295L;
      long j2 = aint1[4] & 4294967295L;
      long l6;
      l = (int)(l6 = k1 + i7 * i);
      aint1[2] = l << 1 | k;
      k = l >>> 31;
      i2 += (l6 >>> 32) + i7 * k6;
      j2 += i2 >>> 32;
      i2 &= 4294967295L;
      long k2 = aint[3] & 4294967295L;
      long l2 = (aint1[5] & 4294967295L) + (j2 >>> 32);
      j2 &= 4294967295L;
      long i3 = (aint1[6] & 4294967295L) + (l2 >>> 32);
      l2 &= 4294967295L;
      long j7;
      l = (int)(j7 = i2 + k2 * i);
      aint1[3] = l << 1 | k;
      k = l >>> 31;
      j2 += (j7 >>> 32) + k2 * k6;
      l2 += (j2 >>> 32) + k2 * i7;
      j2 &= 4294967295L;
      i3 += l2 >>> 32;
      l2 &= 4294967295L;
      long j3 = aint[4] & 4294967295L;
      long k3 = (aint1[7] & 4294967295L) + (i3 >>> 32);
      i3 &= 4294967295L;
      long l3 = (aint1[8] & 4294967295L) + (k3 >>> 32);
      k3 &= 4294967295L;
      long k7;
      l = (int)(k7 = j2 + j3 * i);
      aint1[4] = l << 1 | k;
      k = l >>> 31;
      l2 += (k7 >>> 32) + j3 * k6;
      i3 += (l2 >>> 32) + j3 * i7;
      l2 &= 4294967295L;
      k3 += (i3 >>> 32) + j3 * k2;
      i3 &= 4294967295L;
      l3 += k3 >>> 32;
      k3 &= 4294967295L;
      long i4 = aint[5] & 4294967295L;
      long j4 = (aint1[9] & 4294967295L) + (l3 >>> 32);
      l3 &= 4294967295L;
      long k4 = (aint1[10] & 4294967295L) + (j4 >>> 32);
      j4 &= 4294967295L;
      long l7;
      l = (int)(l7 = l2 + i4 * i);
      aint1[5] = l << 1 | k;
      k = l >>> 31;
      i3 += (l7 >>> 32) + i4 * k6;
      k3 += (i3 >>> 32) + i4 * i7;
      i3 &= 4294967295L;
      l3 += (k3 >>> 32) + i4 * k2;
      k3 &= 4294967295L;
      j4 += (l3 >>> 32) + i4 * j3;
      l3 &= 4294967295L;
      k4 += j4 >>> 32;
      j4 &= 4294967295L;
      long l4 = aint[6] & 4294967295L;
      long i5 = (aint1[11] & 4294967295L) + (k4 >>> 32);
      k4 &= 4294967295L;
      long j5 = (aint1[12] & 4294967295L) + (i5 >>> 32);
      i5 &= 4294967295L;
      long i8;
      l = (int)(i8 = i3 + l4 * i);
      aint1[6] = l << 1 | k;
      k = l >>> 31;
      k3 += (i8 >>> 32) + l4 * k6;
      l3 += (k3 >>> 32) + l4 * i7;
      k3 &= 4294967295L;
      j4 += (l3 >>> 32) + l4 * k2;
      l3 &= 4294967295L;
      k4 += (j4 >>> 32) + l4 * j3;
      j4 &= 4294967295L;
      i5 += (k4 >>> 32) + l4 * i4;
      k4 &= 4294967295L;
      j5 += i5 >>> 32;
      i5 &= 4294967295L;
      long k5 = aint[7] & 4294967295L;
      long l5 = (aint1[13] & 4294967295L) + (j5 >>> 32);
      j5 &= 4294967295L;
      long i6 = (aint1[14] & 4294967295L) + (l5 >>> 32);
      l5 &= 4294967295L;
      long j8;
      l = (int)(j8 = k3 + k5 * i);
      aint1[7] = l << 1 | k;
      k = l >>> 31;
      l3 += (j8 >>> 32) + k5 * k6;
      j4 += (l3 >>> 32) + k5 * i7;
      k4 += (j4 >>> 32) + k5 * k2;
      i5 += (k4 >>> 32) + k5 * j3;
      j5 += (i5 >>> 32) + k5 * i4;
      l5 += (j5 >>> 32) + k5 * l4;
      i6 += l5 >>> 32;
      l = (int)l3;
      aint1[8] = l << 1 | k;
      k = l >>> 31;
      l = (int)j4;
      aint1[9] = l << 1 | k;
      k = l >>> 31;
      l = (int)k4;
      aint1[10] = l << 1 | k;
      k = l >>> 31;
      l = (int)i5;
      aint1[11] = l << 1 | k;
      k = l >>> 31;
      l = (int)j5;
      aint1[12] = l << 1 | k;
      k = l >>> 31;
      l = (int)l5;
      aint1[13] = l << 1 | k;
      k = l >>> 31;
      int k8 = l = (int)i6;
      aint1[14] = l << 1 | k;
      k = k8 >>> 31;
      l = aint1[15] + (int)(i6 >>> 32);
      aint1[15] = l << 1 | k;
   }

   public static int spr_u257D__u2042_/* $VF was: spr╽⁂ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k) {
      long l = 0L;
      l = 0L + (aint[i + 0] & 4294967295L) + (aint1[j + 0] & 4294967295L);
      aint2[k + 0] = (int)l;
      long i1;
      l = (i1 = l >>> 32) + (aint[i + 1] & 4294967295L) + (aint1[j + 1] & 4294967295L);
      aint2[k + 1] = (int)l;
      long j1;
      l = (j1 = l >>> 32) + (aint[i + 2] & 4294967295L) + (aint1[j + 2] & 4294967295L);
      aint2[k + 2] = (int)l;
      long k1;
      l = (k1 = l >>> 32) + (aint[i + 3] & 4294967295L) + (aint1[j + 3] & 4294967295L);
      aint2[k + 3] = (int)l;
      long l1;
      l = (l1 = l >>> 32) + (aint[i + 4] & 4294967295L) + (aint1[j + 4] & 4294967295L);
      aint2[k + 4] = (int)l;
      long i2;
      l = (i2 = l >>> 32) + (aint[i + 5] & 4294967295L) + (aint1[j + 5] & 4294967295L);
      aint2[k + 5] = (int)l;
      long j2;
      l = (j2 = l >>> 32) + (aint[i + 6] & 4294967295L) + (aint1[j + 6] & 4294967295L);
      aint2[k + 6] = (int)l;
      long k2;
      l = (k2 = l >>> 32) + (aint[i + 7] & 4294967295L) + (aint1[j + 7] & 4294967295L);
      aint2[k + 7] = (int)l;
      long l2;
      return (int)(l2 = l >>> 32);
   }

   public static int spr_u252A__u2042_/* $VF was: spr┪⁂ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k) {
      long l = aint1[j + 0] & 4294967295L;
      long i1 = aint1[j + 1] & 4294967295L;
      long j1 = aint1[j + 2] & 4294967295L;
      long k1 = aint1[j + 3] & 4294967295L;
      long l1 = aint1[j + 4] & 4294967295L;
      long i2 = aint1[j + 5] & 4294967295L;
      long j2 = aint1[j + 6] & 4294967295L;
      long k2 = aint1[j + 7] & 4294967295L;
      long l2 = 0L;

      int i3;
      for (int k5 = i3 = 0; k5 < 8; k5 = ++i3) {
         long j3 = 0L;
         long k3 = aint[i + i3] & 4294967295L;
         j3 += k3 * l + (aint2[k + 0] & 4294967295L);
         aint2[k + 0] = (int)j3;
         long l3;
         j3 = (l3 = j3 >>> 32) + k3 * i1 + (aint2[k + 1] & 4294967295L);
         aint2[k + 1] = (int)j3;
         long i4;
         j3 = (i4 = j3 >>> 32) + k3 * j1 + (aint2[k + 2] & 4294967295L);
         aint2[k + 2] = (int)j3;
         long j4;
         j3 = (j4 = j3 >>> 32) + k3 * k1 + (aint2[k + 3] & 4294967295L);
         aint2[k + 3] = (int)j3;
         long k4;
         j3 = (k4 = j3 >>> 32) + k3 * l1 + (aint2[k + 4] & 4294967295L);
         aint2[k + 4] = (int)j3;
         long l4;
         j3 = (l4 = j3 >>> 32) + k3 * i2 + (aint2[k + 5] & 4294967295L);
         aint2[k + 5] = (int)j3;
         long i5;
         j3 = (i5 = j3 >>> 32) + k3 * j2 + (aint2[k + 6] & 4294967295L);
         aint2[k + 6] = (int)j3;
         long j5;
         j3 = (j5 = j3 >>> 32) + k3 * k2 + (aint2[k + 7] & 4294967295L);
         aint2[k + 7] = (int)j3;
         j3 >>>= 32;
         l2 += j3 + (aint2[k + 8] & 4294967295L);
         aint2[k + 8] = (int)l2;
         k++;
         l2 >>>= 32;
      }

      return (int)l2;
   }

   public static boolean spr_u2526__u2042_/* $VF was: spr┦⁂ */(int[] aint) {
      int i;
      for (int j = i = 0; j < 8; j = ++i) {
         if (aint[i] != 0) {
            return false;
         }
      }

      return true;
   }

   public static int spr_u2020__u203B_/* $VF was: spr†※ */(int i, int[] aint) {
      long j = 0L;
      long k = i & 4294967295L;
      j += k * (aint[0] & 4294967295L);
      aint[0] = (int)j;
      long l;
      j = (l = j >>> 32) + k * (aint[1] & 4294967295L);
      aint[1] = (int)j;
      long i1;
      j = (i1 = j >>> 32) + k * (aint[2] & 4294967295L);
      aint[2] = (int)j;
      long j1;
      j = (j1 = j >>> 32) + k * (aint[3] & 4294967295L);
      aint[3] = (int)j;
      long k1;
      j = (k1 = j >>> 32) + k * (aint[4] & 4294967295L);
      aint[4] = (int)j;
      long l1;
      j = (l1 = j >>> 32) + k * (aint[5] & 4294967295L);
      aint[5] = (int)j;
      long i2;
      j = (i2 = j >>> 32) + k * (aint[6] & 4294967295L);
      aint[6] = (int)j;
      long j2;
      j = (j2 = j >>> 32) + k * (aint[7] & 4294967295L);
      aint[7] = (int)j;
      long k2;
      return (int)(k2 = j >>> 32);
   }

   public static boolean spr_u2242__u233B_/* $VF was: spr≂⌻ */(long[] along, long[] along1) {
      int i;
      for (int j = i = 3; j >= 0; j = --i) {
         if (along[i] != along1[i]) {
            return false;
         }
      }

      return true;
   }

   public static BigInteger spr_u233B__u233A_/* $VF was: spr⌻⌺ */(long[] along) {
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int k = i = 0; k < 4; k = ++i) {
         long j;
         if ((j = along[i]) != 0L) {
            sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(j, abyte, 3 - i << 3);
         }
      }

      return new BigInteger(1, abyte);
   }

   public static long[] spr_uFE3C__u233A_/* $VF was: spr︼⌺ */(BigInteger biginteger) {
      if (biginteger.signum() >= 0 && biginteger.bitLength() <= 256) {
         long[] along = spr_u2328__u233A_/* $VF was: spr⌨⌺ */();

         int i;
         for (int j = i = 0; j < 4; j = i) {
            int k = i;
            long l = biginteger.longValue();
            i++;
            along[k] = l;
            biginteger = biginteger.shiftRight(64);
         }

         return along;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static void spr_u2594__u233A_/* $VF was: spr▔⌺ */(int[] aint, int i, int[] aint1, int j) {
      aint1[j + 0] = aint[i + 0];
      aint1[j + 1] = aint[i + 1];
      aint1[j + 2] = aint[i + 2];
      aint1[j + 3] = aint[i + 3];
      aint1[j + 4] = aint[i + 4];
      aint1[j + 5] = aint[i + 5];
      aint1[j + 6] = aint[i + 6];
      aint1[j + 7] = aint[i + 7];
   }

   public static int spr_u2592__u2042_/* $VF was: spr▒⁂ */(int[] aint, int i) {
      if (i == 0) {
         return aint[0] & 1;
      }

      if ((i & 0xFF) != i) {
         return 0;
      }

      int j = i >>> 5;
      int k = i & 31;
      return aint[j] >>> k & 1;
   }

   public static boolean spr_u25D0__u233A_/* $VF was: spr◐⌺ */(long[] along) {
      if (along[0] != 1L) {
         return false;
      }

      int i;
      for (int j = i = 1; j < 4; j = ++i) {
         if (along[i] != 0L) {
            return false;
         }
      }

      return true;
   }

   public static void spr_u2521__u2042_/* $VF was: spr┡⁂ */(int[] aint, int i, int[] aint1, int j) {
      long k = aint[i + 0] & 4294967295L;
      int i1 = 0;
      int k1 = 7;
      int l1 = 16;

      do {
         int i9 = i + k1;
         k1--;
         long j2 = (aint[i9] & 4294967295L) * (aint[i9] & 4294967295L);
         int j9 = j + --l1;
         int k9 = i1 << 31 | (int)(j2 >>> 33);
         l1--;
         aint1[j9] = k9;
         aint1[j + l1] = (int)(j2 >>> 1);
         i1 = (int)j2;
      } while (k1 > 0);

      long i2 = k * k;
      long l = i1 << 31 & 4294967295L | i2 >>> 33;
      aint1[j + 0] = (int)i2;
      i1 = (int)(i2 >>> 32) & 1;
      long i7 = aint[i + 1] & 4294967295L;
      i2 = aint1[j + 2] & 4294967295L;
      long l6;
      int j1 = (int)(l6 = l + i7 * k);
      aint1[j + 1] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      i2 += l6 >>> 32;
      long k7 = aint[i + 2] & 4294967295L;
      long k2 = aint1[j + 3] & 4294967295L;
      long l2 = aint1[j + 4] & 4294967295L;
      long j7;
      j1 = (int)(j7 = i2 + k7 * k);
      aint1[j + 2] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      k2 += (j7 >>> 32) + k7 * i7;
      l2 += k2 >>> 32;
      k2 &= 4294967295L;
      long i3 = aint[i + 3] & 4294967295L;
      long j3 = (aint1[j + 5] & 4294967295L) + (l2 >>> 32);
      l2 &= 4294967295L;
      long k3 = (aint1[j + 6] & 4294967295L) + (j3 >>> 32);
      j3 &= 4294967295L;
      long l7;
      j1 = (int)(l7 = k2 + i3 * k);
      aint1[j + 3] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      l2 += (l7 >>> 32) + i3 * i7;
      j3 += (l2 >>> 32) + i3 * k7;
      l2 &= 4294967295L;
      k3 += j3 >>> 32;
      j3 &= 4294967295L;
      long l3 = aint[i + 4] & 4294967295L;
      long i4 = (aint1[j + 7] & 4294967295L) + (k3 >>> 32);
      k3 &= 4294967295L;
      long j4 = (aint1[j + 8] & 4294967295L) + (i4 >>> 32);
      i4 &= 4294967295L;
      long i8;
      j1 = (int)(i8 = l2 + l3 * k);
      aint1[j + 4] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j3 += (i8 >>> 32) + l3 * i7;
      k3 += (j3 >>> 32) + l3 * k7;
      j3 &= 4294967295L;
      i4 += (k3 >>> 32) + l3 * i3;
      k3 &= 4294967295L;
      j4 += i4 >>> 32;
      i4 &= 4294967295L;
      long k4 = aint[i + 5] & 4294967295L;
      long l4 = (aint1[j + 9] & 4294967295L) + (j4 >>> 32);
      j4 &= 4294967295L;
      long i5 = (aint1[j + 10] & 4294967295L) + (l4 >>> 32);
      l4 &= 4294967295L;
      long j8;
      j1 = (int)(j8 = j3 + k4 * k);
      aint1[j + 5] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      k3 += (j8 >>> 32) + k4 * i7;
      i4 += (k3 >>> 32) + k4 * k7;
      k3 &= 4294967295L;
      j4 += (i4 >>> 32) + k4 * i3;
      i4 &= 4294967295L;
      l4 += (j4 >>> 32) + k4 * l3;
      j4 &= 4294967295L;
      i5 += l4 >>> 32;
      l4 &= 4294967295L;
      long j5 = aint[i + 6] & 4294967295L;
      long k5 = (aint1[j + 11] & 4294967295L) + (i5 >>> 32);
      i5 &= 4294967295L;
      long l5 = (aint1[j + 12] & 4294967295L) + (k5 >>> 32);
      k5 &= 4294967295L;
      long k8;
      j1 = (int)(k8 = k3 + j5 * k);
      aint1[j + 6] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      i4 += (k8 >>> 32) + j5 * i7;
      j4 += (i4 >>> 32) + j5 * k7;
      i4 &= 4294967295L;
      l4 += (j4 >>> 32) + j5 * i3;
      j4 &= 4294967295L;
      i5 += (l4 >>> 32) + j5 * l3;
      l4 &= 4294967295L;
      k5 += (i5 >>> 32) + j5 * k4;
      i5 &= 4294967295L;
      l5 += k5 >>> 32;
      k5 &= 4294967295L;
      long i6 = aint[i + 7] & 4294967295L;
      long j6 = (aint1[j + 13] & 4294967295L) + (l5 >>> 32);
      l5 &= 4294967295L;
      long k6 = (aint1[j + 14] & 4294967295L) + (j6 >>> 32);
      j6 &= 4294967295L;
      long l8;
      j1 = (int)(l8 = i4 + i6 * k);
      aint1[j + 7] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j4 += (l8 >>> 32) + i6 * i7;
      l4 += (j4 >>> 32) + i6 * k7;
      i5 += (l4 >>> 32) + i6 * i3;
      k5 += (i5 >>> 32) + i6 * l3;
      l5 += (k5 >>> 32) + i6 * k4;
      j6 += (l5 >>> 32) + i6 * j5;
      k6 += j6 >>> 32;
      j1 = (int)j4;
      aint1[j + 8] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = (int)l4;
      aint1[j + 9] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = (int)i5;
      aint1[j + 10] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = (int)k5;
      aint1[j + 11] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = (int)l5;
      aint1[j + 12] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = (int)j6;
      aint1[j + 13] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = (int)k6;
      aint1[j + 14] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j1 = aint1[j + 15] + (int)(k6 >>> 32);
      aint1[j + 15] = j1 << 1 | i1;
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
      i = (j1 = i >>> 32) + (aint[5] & 4294967295L) + (aint1[5] & 4294967295L) + (aint2[5] & 4294967295L);
      aint2[5] = (int)i;
      long k1;
      i = (k1 = i >>> 32) + (aint[6] & 4294967295L) + (aint1[6] & 4294967295L) + (aint2[6] & 4294967295L);
      aint2[6] = (int)i;
      long l1;
      i = (l1 = i >>> 32) + (aint[7] & 4294967295L) + (aint1[7] & 4294967295L) + (aint2[7] & 4294967295L);
      aint2[7] = (int)i;
      long i2;
      return (int)(i2 = i >>> 32);
   }

   public static int spr_u2513__u2042_/* $VF was: spr┓⁂ */(int[] aint, int[] aint1, int[] aint2) {
      long i = aint1[0] & 4294967295L;
      long j = aint1[1] & 4294967295L;
      long k = aint1[2] & 4294967295L;
      long l = aint1[3] & 4294967295L;
      long i1 = aint1[4] & 4294967295L;
      long j1 = aint1[5] & 4294967295L;
      long k1 = aint1[6] & 4294967295L;
      long l1 = aint1[7] & 4294967295L;
      long i2 = 0L;

      int j2;
      for (int l4 = j2 = 0; l4 < 8; l4 = j2) {
         long k2 = 0L;
         long l2 = aint[j2] & 4294967295L;
         k2 += l2 * i + (aint2[j2 + 0] & 4294967295L);
         aint2[j2 + 0] = (int)k2;
         long i3;
         k2 = (i3 = k2 >>> 32) + l2 * j + (aint2[j2 + 1] & 4294967295L);
         aint2[j2 + 1] = (int)k2;
         long j3;
         k2 = (j3 = k2 >>> 32) + l2 * k + (aint2[j2 + 2] & 4294967295L);
         aint2[j2 + 2] = (int)k2;
         long k3;
         k2 = (k3 = k2 >>> 32) + l2 * l + (aint2[j2 + 3] & 4294967295L);
         aint2[j2 + 3] = (int)k2;
         long l3;
         k2 = (l3 = k2 >>> 32) + l2 * i1 + (aint2[j2 + 4] & 4294967295L);
         aint2[j2 + 4] = (int)k2;
         long i4;
         k2 = (i4 = k2 >>> 32) + l2 * j1 + (aint2[j2 + 5] & 4294967295L);
         aint2[j2 + 5] = (int)k2;
         long j4;
         k2 = (j4 = k2 >>> 32) + l2 * k1 + (aint2[j2 + 6] & 4294967295L);
         aint2[j2 + 6] = (int)k2;
         long k4;
         k2 = (k4 = k2 >>> 32) + l2 * l1 + (aint2[j2 + 7] & 4294967295L);
         aint2[j2 + 7] = (int)k2;
         k2 >>>= 32;
         i2 += k2 + (aint2[j2 + 8] & 4294967295L);
         aint2[j2 + 8] = (int)i2;
         j2++;
         i2 >>>= 32;
      }

      return (int)i2;
   }
}
