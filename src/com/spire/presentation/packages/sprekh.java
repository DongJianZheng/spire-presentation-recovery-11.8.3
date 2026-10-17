package com.spire.presentation.packages;

import java.math.BigInteger;

public abstract class sprekh {
   private static final long spr_u2031_ = 4294967295L;

   public static int spr_u258A__u2042_/* $VF was: spr▊⁂ */(int i, int[] aint, int[] aint1, int j) {
      long k = 0L;
      long l = i & 4294967295L;
      int i1 = 0;

      do {
         k += l * (aint[i1] & 4294967295L);
         aint1[j + i1] = (int)k;
         i1++;
         k >>>= 32;
      } while (i1 < 7);

      return (int)k;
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
      return (int)(l1 = i >>> 32);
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
      return (int)(l2 = l >>> 32);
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
      return (int)(j2 = k >>> 32);
   }

   public static int spr_u2513__u2042_/* $VF was: spr┓⁂ */(int[] aint, int[] aint1, int[] aint2) {
      long i = aint1[0] & 4294967295L;
      long j = aint1[1] & 4294967295L;
      long k = aint1[2] & 4294967295L;
      long l = aint1[3] & 4294967295L;
      long i1 = aint1[4] & 4294967295L;
      long j1 = aint1[5] & 4294967295L;
      long k1 = aint1[6] & 4294967295L;
      long l1 = 0L;

      int i2;
      for (int j4 = i2 = 0; j4 < 7; j4 = i2) {
         long j2 = 0L;
         long k2 = aint[i2] & 4294967295L;
         j2 += k2 * i + (aint2[i2 + 0] & 4294967295L);
         aint2[i2 + 0] = (int)j2;
         long l2;
         j2 = (l2 = j2 >>> 32) + k2 * j + (aint2[i2 + 1] & 4294967295L);
         aint2[i2 + 1] = (int)j2;
         long i3;
         j2 = (i3 = j2 >>> 32) + k2 * k + (aint2[i2 + 2] & 4294967295L);
         aint2[i2 + 2] = (int)j2;
         long j3;
         j2 = (j3 = j2 >>> 32) + k2 * l + (aint2[i2 + 3] & 4294967295L);
         aint2[i2 + 3] = (int)j2;
         long k3;
         j2 = (k3 = j2 >>> 32) + k2 * i1 + (aint2[i2 + 4] & 4294967295L);
         aint2[i2 + 4] = (int)j2;
         long l3;
         j2 = (l3 = j2 >>> 32) + k2 * j1 + (aint2[i2 + 5] & 4294967295L);
         aint2[i2 + 5] = (int)j2;
         long i4;
         j2 = (i4 = j2 >>> 32) + k2 * k1 + (aint2[i2 + 6] & 4294967295L);
         aint2[i2 + 6] = (int)j2;
         j2 >>>= 32;
         l1 += j2 + (aint2[i2 + 7] & 4294967295L);
         aint2[i2 + 7] = (int)l1;
         i2++;
         l1 >>>= 32;
      }

      return (int)l1;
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
      return (k2 = l >>> 32) == 0L ? 0 : sprvih.spr_u257B__u203C_/* $VF was: spr╻‼ */(7, aint, k, 4);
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
      return (int)(l1 = i >> 32);
   }

   public static boolean spr_uFE3B__u203B_/* $VF was: spr︻※ */(int[] aint, int[] aint1) {
      int i;
      for (int l = i = 6; l >= 0; l = --i) {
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

   public static int spr_u2592__u2042_/* $VF was: spr▒⁂ */(int[] aint, int i) {
      if (i == 0) {
         return aint[0] & 1;
      } else {
         int j;
         if ((j = i >> 5) >= 0 && j < 7) {
            int k = i & 31;
            return aint[j] >>> k & 1;
         } else {
            return 0;
         }
      }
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
      return (int)(j2 = j >>> 32);
   }

   public static void spr_u215E__u2042_/* $VF was: spr⅞⁂ */(int[] aint, int[] aint1, int[] aint2) {
      long i = aint1[0] & 4294967295L;
      long j = aint1[1] & 4294967295L;
      long k = aint1[2] & 4294967295L;
      long l = aint1[3] & 4294967295L;
      long i1 = aint1[4] & 4294967295L;
      long j1 = aint1[5] & 4294967295L;
      long k1 = aint1[6] & 4294967295L;
      long l1 = 0L;
      long j2 = aint[0] & 4294967295L;
      l1 += j2 * i;
      aint2[0] = (int)l1;
      long l2;
      l1 = (l2 = l1 >>> 32) + j2 * j;
      aint2[1] = (int)l1;
      long i3;
      l1 = (i3 = l1 >>> 32) + j2 * k;
      aint2[2] = (int)l1;
      long j3;
      l1 = (j3 = l1 >>> 32) + j2 * l;
      aint2[3] = (int)l1;
      long k3;
      l1 = (k3 = l1 >>> 32) + j2 * i1;
      aint2[4] = (int)l1;
      long l3;
      l1 = (l3 = l1 >>> 32) + j2 * j1;
      aint2[5] = (int)l1;
      long i4;
      l1 = (i4 = l1 >>> 32) + j2 * k1;
      aint2[6] = (int)l1;
      l1 >>>= 32;
      aint2[7] = (int)l1;

      for (int j4 = 1; j4 < 7; ) {
         long i2 = 0L;
         long k2 = aint[j4] & 4294967295L;
         i2 += k2 * i + (aint2[j4 + 0] & 4294967295L);
         aint2[j4 + 0] = (int)i2;
         long k4;
         i2 = (k4 = i2 >>> 32) + k2 * j + (aint2[j4 + 1] & 4294967295L);
         aint2[j4 + 1] = (int)i2;
         long l4;
         i2 = (l4 = i2 >>> 32) + k2 * k + (aint2[j4 + 2] & 4294967295L);
         aint2[j4 + 2] = (int)i2;
         long i5;
         i2 = (i5 = i2 >>> 32) + k2 * l + (aint2[j4 + 3] & 4294967295L);
         aint2[j4 + 3] = (int)i2;
         long j5;
         i2 = (j5 = i2 >>> 32) + k2 * i1 + (aint2[j4 + 4] & 4294967295L);
         aint2[j4 + 4] = (int)i2;
         long k5;
         i2 = (k5 = i2 >>> 32) + k2 * j1 + (aint2[j4 + 5] & 4294967295L);
         aint2[j4 + 5] = (int)i2;
         long l5;
         i2 = (l5 = i2 >>> 32) + k2 * k1 + (aint2[j4 + 6] & 4294967295L);
         aint2[j4 + 6] = (int)i2;
         i2 >>>= 32;
         int j6 = j4 + 7;
         int k6 = (int)i2;
         j4++;
         aint2[j6] = k6;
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
      return (i2 = l >>> 32) == 0L ? 0 : sprvih.spr_u257B__u203C_/* $VF was: spr╻‼ */(7, aint, k, 3);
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
      return (int)(j2 = k >> 32);
   }

   public static void spr_uFE3C__u203B_/* $VF was: spr︼※ */(int[] aint) {
      aint[0] = 0;
      aint[1] = 0;
      aint[2] = 0;
      aint[3] = 0;
      aint[4] = 0;
      aint[5] = 0;
      aint[6] = 0;
   }

   public static boolean spr_u251F__u2042_/* $VF was: spr┟⁂ */(int[] aint, int[] aint1) {
      int i;
      for (int j = i = 6; j >= 0; j = --i) {
         if (aint[i] != aint1[i]) {
            return false;
         }
      }

      return true;
   }

   public static void spr_u2594__u233A_/* $VF was: spr▔⌺ */(int[] aint, int i, int[] aint1, int j) {
      aint1[j + 0] = aint[i + 0];
      aint1[j + 1] = aint[i + 1];
      aint1[j + 2] = aint[i + 2];
      aint1[j + 3] = aint[i + 3];
      aint1[j + 4] = aint[i + 4];
      aint1[j + 5] = aint[i + 5];
      aint1[j + 6] = aint[i + 6];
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
      return (l1 = l >>> 32) == 0L ? 0 : sprvih.spr_u257B__u203C_/* $VF was: spr╻‼ */(7, aint, k, 3);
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
      return (int)(l1 = i >>> 32);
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
      return (int)(k2 = l >>> 32);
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
      return (int)(k2 = l >> 32);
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
      return (int)(k2 = l >>> 32);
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
      return (int)(j2 = j >>> 32);
   }

   public static boolean spr_u21A1__u203B_/* $VF was: spr↡※ */(int[] aint) {
      if (aint[0] != 1) {
         return false;
      }

      int i;
      for (int j = i = 1; j < 7; j = ++i) {
         if (aint[i] != 0) {
            return false;
         }
      }

      return true;
   }

   public static BigInteger spr_u2580__u2042_/* $VF was: spr▀⁂ */(int[] aint) {
      byte[] abyte1 = new byte[28];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int k = i = 0; k < 7; k = ++i) {
         int j;
         if ((j = aint[i]) != 0) {
            sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(j, abyte, 6 - i << 2);
         }
      }

      return new BigInteger(1, abyte);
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
      return (int)(k2 = l >>> 32);
   }

   public static int[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      if (biginteger.signum() >= 0 && biginteger.bitLength() <= 224) {
         int[] aint = spr_u2447__u203B_/* $VF was: spr⑇※ */();

         int i;
         for (int j = i = 0; j < 7; j = i) {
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

   public static boolean spr_u2526__u2042_/* $VF was: spr┦⁂ */(int[] aint) {
      int i;
      for (int j = i = 0; j < 7; j = ++i) {
         if (aint[i] != 0) {
            return false;
         }
      }

      return true;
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
      long j3;
      return (j3 = i1 >>> 32) + i3;
   }

   public static int[] spr_u00B6__u203B_/* $VF was: spr¶※ */() {
      int[] aint = new int[14];
      boolean flag = true;
      return aint;
   }

   public static int spr_u252A__u2042_/* $VF was: spr┪⁂ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k) {
      long l = aint1[j + 0] & 4294967295L;
      long i1 = aint1[j + 1] & 4294967295L;
      long j1 = aint1[j + 2] & 4294967295L;
      long k1 = aint1[j + 3] & 4294967295L;
      long l1 = aint1[j + 4] & 4294967295L;
      long i2 = aint1[j + 5] & 4294967295L;
      long j2 = aint1[j + 6] & 4294967295L;
      long k2 = 0L;

      int l2;
      for (int i5 = l2 = 0; i5 < 7; i5 = ++l2) {
         long i3 = 0L;
         long j3 = aint[i + l2] & 4294967295L;
         i3 += j3 * l + (aint2[k + 0] & 4294967295L);
         aint2[k + 0] = (int)i3;
         long k3;
         i3 = (k3 = i3 >>> 32) + j3 * i1 + (aint2[k + 1] & 4294967295L);
         aint2[k + 1] = (int)i3;
         long l3;
         i3 = (l3 = i3 >>> 32) + j3 * j1 + (aint2[k + 2] & 4294967295L);
         aint2[k + 2] = (int)i3;
         long i4;
         i3 = (i4 = i3 >>> 32) + j3 * k1 + (aint2[k + 3] & 4294967295L);
         aint2[k + 3] = (int)i3;
         long j4;
         i3 = (j4 = i3 >>> 32) + j3 * l1 + (aint2[k + 4] & 4294967295L);
         aint2[k + 4] = (int)i3;
         long k4;
         i3 = (k4 = i3 >>> 32) + j3 * i2 + (aint2[k + 5] & 4294967295L);
         aint2[k + 5] = (int)i3;
         long l4;
         i3 = (l4 = i3 >>> 32) + j3 * j2 + (aint2[k + 6] & 4294967295L);
         aint2[k + 6] = (int)i3;
         i3 >>>= 32;
         k2 += i3 + (aint2[k + 7] & 4294967295L);
         aint2[k + 7] = (int)k2;
         k++;
         k2 >>>= 32;
      }

      return (int)k2;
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
      return (int)(l1 = i >> 32);
   }

   public static void spr_u2242__u203B_/* $VF was: spr≂※ */(int[] aint, int[] aint1) {
      aint1[0] = aint[0];
      aint1[1] = aint[1];
      aint1[2] = aint[2];
      aint1[3] = aint[3];
      aint1[4] = aint[4];
      aint1[5] = aint[5];
      aint1[6] = aint[6];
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
      return (int)(i2 = j >>> 32);
   }

   public static boolean spr_u2519__u203B_/* $VF was: spr┙※ */(int[] aint, int i, int[] aint1, int j) {
      int k;
      for (int j1 = k = 6; j1 >= 0; j1 = --k) {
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
      return (int)(l1 = i >>> 32);
   }

   public static void spr_u25A6__u2042_/* $VF was: spr▦⁂ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k) {
      long l = aint1[j + 0] & 4294967295L;
      long i1 = aint1[j + 1] & 4294967295L;
      long j1 = aint1[j + 2] & 4294967295L;
      long k1 = aint1[j + 3] & 4294967295L;
      long l1 = aint1[j + 4] & 4294967295L;
      long i2 = aint1[j + 5] & 4294967295L;
      long j2 = aint1[j + 6] & 4294967295L;
      long k2 = 0L;
      long i3 = aint[i + 0] & 4294967295L;
      k2 += i3 * l;
      aint2[k + 0] = (int)k2;
      long k3;
      k2 = (k3 = k2 >>> 32) + i3 * i1;
      aint2[k + 1] = (int)k2;
      long l3;
      k2 = (l3 = k2 >>> 32) + i3 * j1;
      aint2[k + 2] = (int)k2;
      long i4;
      k2 = (i4 = k2 >>> 32) + i3 * k1;
      aint2[k + 3] = (int)k2;
      long j4;
      k2 = (j4 = k2 >>> 32) + i3 * l1;
      aint2[k + 4] = (int)k2;
      long k4;
      k2 = (k4 = k2 >>> 32) + i3 * i2;
      aint2[k + 5] = (int)k2;
      long l4;
      k2 = (l4 = k2 >>> 32) + i3 * j2;
      aint2[k + 6] = (int)k2;
      k2 >>>= 32;
      aint2[k + 7] = (int)k2;

      for (int i5 = 1; i5 < 7; ) {
         long l2 = 0L;
         k++;
         long j3 = aint[i + i5] & 4294967295L;
         l2 += j3 * l + (aint2[k + 0] & 4294967295L);
         aint2[k + 0] = (int)l2;
         long j5;
         l2 = (j5 = l2 >>> 32) + j3 * i1 + (aint2[k + 1] & 4294967295L);
         aint2[k + 1] = (int)l2;
         long k5;
         l2 = (k5 = l2 >>> 32) + j3 * j1 + (aint2[k + 2] & 4294967295L);
         aint2[k + 2] = (int)l2;
         long l5;
         l2 = (l5 = l2 >>> 32) + j3 * k1 + (aint2[k + 3] & 4294967295L);
         aint2[k + 3] = (int)l2;
         long i6;
         l2 = (i6 = l2 >>> 32) + j3 * l1 + (aint2[k + 4] & 4294967295L);
         aint2[k + 4] = (int)l2;
         long j6;
         l2 = (j6 = l2 >>> 32) + j3 * i2 + (aint2[k + 5] & 4294967295L);
         aint2[k + 5] = (int)l2;
         long k6;
         l2 = (k6 = l2 >>> 32) + j3 * j2 + (aint2[k + 6] & 4294967295L);
         aint2[k + 6] = (int)l2;
         l2 >>>= 32;
         int i7 = k + 7;
         int j7 = (int)l2;
         i5++;
         aint2[i7] = j7;
      }
   }

   public static int[] spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      int[] aint = new int[7];
      boolean flag = true;
      return aint;
   }

   public static void spr_u2327__u203B_/* $VF was: spr⌧※ */(int[] aint, int[] aint1) {
      long i = aint[0] & 4294967295L;
      int k = 0;
      int i1 = 6;
      int j1 = 14;

      do {
         long k7 = aint[i1];
         i1--;
         k7 = (k7 & 4294967295L) * (k7 & 4294967295L);
         j1--;
         long l1 = k7;
         int l7 = j1;
         int i8 = k << 31 | (int)(l1 >>> 33);
         j1--;
         aint1[l7] = i8;
         aint1[j1] = (int)(l1 >>> 1);
         k = (int)l1;
      } while (i1 > 0);

      long k1 = i * i;
      long j = k << 31 & 4294967295L | k1 >>> 33;
      aint1[0] = (int)k1;
      k = (int)(k1 >>> 32) & 1;
      long l5 = aint[1] & 4294967295L;
      k1 = aint1[2] & 4294967295L;
      int l;
      long k5;
      aint1[1] = (l = (int)(k5 = j + l5 * i)) << 1 | k;
      k = l >>> 31;
      k1 += k5 >>> 32;
      long j6 = aint[2] & 4294967295L;
      long i2 = aint1[3] & 4294967295L;
      long j2 = aint1[4] & 4294967295L;
      long i6;
      l = (int)(i6 = k1 + j6 * i);
      aint1[2] = l << 1 | k;
      k = l >>> 31;
      i2 += (i6 >>> 32) + j6 * l5;
      j2 += i2 >>> 32;
      i2 &= 4294967295L;
      long k2 = aint[3] & 4294967295L;
      long l2 = (aint1[5] & 4294967295L) + (j2 >>> 32);
      j2 &= 4294967295L;
      long i3 = (aint1[6] & 4294967295L) + (l2 >>> 32);
      l2 &= 4294967295L;
      long k6;
      l = (int)(k6 = i2 + k2 * i);
      aint1[3] = l << 1 | k;
      k = l >>> 31;
      j2 += (k6 >>> 32) + k2 * l5;
      l2 += (j2 >>> 32) + k2 * j6;
      j2 &= 4294967295L;
      i3 += l2 >>> 32;
      l2 &= 4294967295L;
      long j3 = aint[4] & 4294967295L;
      long k3 = (aint1[7] & 4294967295L) + (i3 >>> 32);
      i3 &= 4294967295L;
      long l3 = (aint1[8] & 4294967295L) + (k3 >>> 32);
      k3 &= 4294967295L;
      long l6;
      l = (int)(l6 = j2 + j3 * i);
      aint1[4] = l << 1 | k;
      k = l >>> 31;
      l2 += (l6 >>> 32) + j3 * l5;
      i3 += (l2 >>> 32) + j3 * j6;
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
      long i7;
      l = (int)(i7 = l2 + i4 * i);
      aint1[5] = l << 1 | k;
      k = l >>> 31;
      i3 += (i7 >>> 32) + i4 * l5;
      k3 += (i3 >>> 32) + i4 * j6;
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
      long j7;
      l = (int)(j7 = i3 + l4 * i);
      aint1[6] = l << 1 | k;
      k = l >>> 31;
      k3 += (j7 >>> 32) + l4 * l5;
      l3 += (k3 >>> 32) + l4 * j6;
      j4 += (l3 >>> 32) + l4 * k2;
      k4 += (j4 >>> 32) + l4 * j3;
      i5 += (k4 >>> 32) + l4 * i4;
      j5 += i5 >>> 32;
      l = (int)k3;
      aint1[7] = l << 1 | k;
      k = l >>> 31;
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
      l = aint1[13] + (int)(j5 >>> 32);
      aint1[13] = l << 1 | k;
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
      return (int)(l1 = i >> 32);
   }

   public static void spr_u2521__u2042_/* $VF was: spr┡⁂ */(int[] aint, int i, int[] aint1, int j) {
      long k = aint[i + 0] & 4294967295L;
      int i1 = 0;
      int k1 = 6;
      int l1 = 14;

      do {
         int i8 = i + k1;
         k1--;
         long j2 = (aint[i8] & 4294967295L) * (aint[i8] & 4294967295L);
         int j8 = j + --l1;
         int k8 = i1 << 31 | (int)(j2 >>> 33);
         l1--;
         aint1[j8] = k8;
         aint1[j + l1] = (int)(j2 >>> 1);
         i1 = (int)j2;
      } while (k1 > 0);

      long i2 = k * k;
      long l = i1 << 31 & 4294967295L | i2 >>> 33;
      aint1[j + 0] = (int)i2;
      i1 = (int)(i2 >>> 32) & 1;
      long j6 = aint[i + 1] & 4294967295L;
      i2 = aint1[j + 2] & 4294967295L;
      long i6;
      int j1 = (int)(i6 = l + j6 * k);
      aint1[j + 1] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      i2 += i6 >>> 32;
      long l6 = aint[i + 2] & 4294967295L;
      long k2 = aint1[j + 3] & 4294967295L;
      long l2 = aint1[j + 4] & 4294967295L;
      long k6;
      j1 = (int)(k6 = i2 + l6 * k);
      aint1[j + 2] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      k2 += (k6 >>> 32) + l6 * j6;
      l2 += k2 >>> 32;
      k2 &= 4294967295L;
      long i3 = aint[i + 3] & 4294967295L;
      long j3 = (aint1[j + 5] & 4294967295L) + (l2 >>> 32);
      l2 &= 4294967295L;
      long k3 = (aint1[j + 6] & 4294967295L) + (j3 >>> 32);
      j3 &= 4294967295L;
      long i7;
      j1 = (int)(i7 = k2 + i3 * k);
      aint1[j + 3] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      l2 += (i7 >>> 32) + i3 * j6;
      j3 += (l2 >>> 32) + i3 * l6;
      l2 &= 4294967295L;
      k3 += j3 >>> 32;
      j3 &= 4294967295L;
      long l3 = aint[i + 4] & 4294967295L;
      long i4 = (aint1[j + 7] & 4294967295L) + (k3 >>> 32);
      k3 &= 4294967295L;
      long j4 = (aint1[j + 8] & 4294967295L) + (i4 >>> 32);
      i4 &= 4294967295L;
      long j7;
      j1 = (int)(j7 = l2 + l3 * k);
      aint1[j + 4] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      j3 += (j7 >>> 32) + l3 * j6;
      k3 += (j3 >>> 32) + l3 * l6;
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
      long k7;
      j1 = (int)(k7 = j3 + k4 * k);
      aint1[j + 5] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      k3 += (k7 >>> 32) + k4 * j6;
      i4 += (k3 >>> 32) + k4 * l6;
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
      long l7;
      j1 = (int)(l7 = k3 + j5 * k);
      aint1[j + 6] = j1 << 1 | i1;
      i1 = j1 >>> 31;
      i4 += (l7 >>> 32) + j5 * j6;
      j4 += (i4 >>> 32) + j5 * l6;
      l4 += (j4 >>> 32) + j5 * i3;
      i5 += (l4 >>> 32) + j5 * l3;
      k5 += (i5 >>> 32) + j5 * k4;
      l5 += k5 >>> 32;
      j1 = (int)i4;
      aint1[j + 7] = j1 << 1 | i1;
      i1 = j1 >>> 31;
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
      j1 = aint1[j + 13] + (int)(l5 >>> 32);
      aint1[j + 13] = j1 << 1 | i1;
   }
}
