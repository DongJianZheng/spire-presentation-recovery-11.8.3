package com.spire.presentation.packages;

public class sprxqk {
   public static final int spr_u2031_ = 4;

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
   }

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along1[0];
      long j1 = along1[1];
      long k1 = along1[2];
      long l1 = along1[3];
      long i2 = 0L;
      long j2 = 0L;
      long k2 = 0L;
      long l2 = 0L;
      long i3 = 0L;

      int j3;
      for (int j6 = j3 = 0; j6 < 64; j6 = j3) {
         long k3 = -(i & 1L);
         i >>>= 1;
         i2 ^= i1 & k3;
         j2 ^= j1 & k3;
         k2 ^= k1 & k3;
         l2 ^= l1 & k3;
         long i4 = -(j & 1L);
         j >>>= 1;
         j2 ^= i1 & i4;
         k2 ^= j1 & i4;
         l2 ^= k1 & i4;
         i3 ^= l1 & i4;
         long j4 = l1 >> 63;
         l1 = l1 << 1 | k1 >>> 63;
         k1 = k1 << 1 | j1 >>> 63;
         j1 = j1 << 1 | i1 >>> 63;
         long k5 = i1 << 1;
         j3++;
         i1 = k5 ^ j4 & 1061L;
      }

      long l4 = l1;
      l1 = k1;
      k1 = j1;
      j1 = i1 ^ l4 >>> 62 ^ l4 >>> 59 ^ l4 >>> 54;
      i1 = l4 ^ l4 << 2 ^ l4 << 5 ^ l4 << 10;

      int l3;
      for (int l5 = l3 = 0; l5 < 64; l5 = l3) {
         long i5 = -(k & 1L);
         k >>>= 1;
         i2 ^= i1 & i5;
         j2 ^= j1 & i5;
         k2 ^= k1 & i5;
         l2 ^= l1 & i5;
         long j5 = -(l & 1L);
         l >>>= 1;
         j2 ^= i1 & j5;
         k2 ^= j1 & j5;
         l2 ^= k1 & j5;
         i3 ^= l1 & j5;
         long k4 = l1 >> 63;
         l1 = l1 << 1 | k1 >>> 63;
         k1 = k1 << 1 | j1 >>> 63;
         j1 = j1 << 1 | i1 >>> 63;
         long i6 = i1 << 1;
         l3++;
         i1 = i6 ^ k4 & 1061L;
      }

      i2 ^= i3 ^ i3 << 2 ^ i3 << 5 ^ i3 << 10;
      j2 ^= i3 >>> 62 ^ i3 >>> 59 ^ i3 >>> 54;
      along2[0] = i2;
      along2[1] = j2;
      along2[2] = k2;
      along2[3] = l2;
   }

   public static void spr_u215E__u2446_/* $VF was: spr⅞⑆ */(long[] along) {
      along[0] = 0L;
      along[1] = 0L;
      along[2] = 0L;
      along[3] = 0L;
   }

   public static void spr_u2046__u2326_/* $VF was: spr⁆⌦ */(long[] along, long[] along1) {
      along1[0] = along[0];
      along1[1] = along[1];
      along1[2] = along[2];
      along1[3] = along[3];
   }

   public static void spr_u257F__u2447_/* $VF was: spr╿⑇ */(long[] along) {
      along[0] = 1L;
      along[1] = 0L;
      along[2] = 0L;
      along[3] = 0L;
   }

   public static void spr_u2582__u2447_/* $VF was: spr▂⑇ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l;
      long i1 = (l = along[3]) >>> 56;
      along1[0] = i << 8 ^ i1 ^ i1 << 2 ^ i1 << 5 ^ i1 << 10;
      along1[1] = j << 8 | i >>> 56;
      along1[2] = k << 8 | j >>> 56;
      along1[3] = l << 8 | k >>> 56;
   }

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along3 = new long[8];
      boolean flag = true;
      long[] along2 = along3;

      int i;
      for (int k = i = 0; k < 4; k = i) {
         sprxlh.spr_uFE34__u233B_/* $VF was: spr︴⌻ */(along[i], along2, i++ << 1);
      }

      i = 8;

      while (--i >= 4) {
         long j = along2[i];
         along2[i - 4] = along2[i - 4] ^ j ^ j << 2 ^ j << 5 ^ j << 10;
         along2[i - 4 + 1] = along2[i - 4 + 1] ^ j >>> 62 ^ j >>> 59 ^ j >>> 54;
      }

      spr_u2046__u2326_/* $VF was: spr⁆⌦ */(along2, along1);
   }

   public static void spr_u2042__u2449_/* $VF was: spr⁂⑉ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l;
      long i1 = (l = along[3]) >> 63;
      along1[0] = i << 1 ^ i1 & 1061L;
      along1[1] = j << 1 | i >>> 63;
      along1[2] = k << 1 | j >>> 63;
      along1[3] = l << 1 | k >>> 63;
   }

   public static void spr_u258B__u2447_/* $VF was: spr▋⑇ */(long[] along) {
      along[0] = 2L;
      along[1] = 0L;
      along[2] = 0L;
      along[3] = 0L;
   }

   public static boolean spr_u2516__u2447_/* $VF was: spr┖⑇ */(long[] along, long[] along1) {
      long i = 0L;
      return ((i = 0L | along[0] ^ along1[0]) | along[1] ^ along1[1] | along[2] ^ along1[2] | along[3] ^ along1[3]) == 0L;
   }
}
