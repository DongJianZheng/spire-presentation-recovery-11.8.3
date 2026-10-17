package com.spire.presentation.packages;

public class sprmal {
   public static final int spr_u2031_ = 8;

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long i = along1[0];
      long j = along1[1];
      long k = along1[2];
      long l = along1[3];
      long i1 = along1[4];
      long j1 = along1[5];
      long k1 = along1[6];
      long l1 = along1[7];
      long i2 = 0L;
      long j2 = 0L;
      long k2 = 0L;
      long l2 = 0L;
      long i3 = 0L;
      long j3 = 0L;
      long k3 = 0L;
      long l3 = 0L;
      long i4 = 0L;

      byte b0;
      for (byte b1 = b0 = 0; b1 < 8; b1 = b0) {
         long j4 = along[b0];
         long k4 = along[b0 + 1];

         int l4;
         for (int i6 = l4 = 0; i6 < 64; i6 = l4) {
            long i5 = -(j4 & 1L);
            j4 >>>= 1;
            i2 ^= i & i5;
            j2 ^= j & i5;
            k2 ^= k & i5;
            l2 ^= l & i5;
            i3 ^= i1 & i5;
            j3 ^= j1 & i5;
            k3 ^= k1 & i5;
            l3 ^= l1 & i5;
            long j5 = -(k4 & 1L);
            k4 >>>= 1;
            j2 ^= i & j5;
            k2 ^= j & j5;
            l2 ^= k & j5;
            i3 ^= l & j5;
            j3 ^= i1 & j5;
            k3 ^= j1 & j5;
            l3 ^= k1 & j5;
            i4 ^= l1 & j5;
            long k5 = l1 >> 63;
            l1 = l1 << 1 | k1 >>> 63;
            k1 = k1 << 1 | j1 >>> 63;
            j1 = j1 << 1 | i1 >>> 63;
            i1 = i1 << 1 | l >>> 63;
            l = l << 1 | k >>> 63;
            k = k << 1 | j >>> 63;
            j = j << 1 | i >>> 63;
            long j6 = i << 1;
            l4++;
            i = j6 ^ k5 & 293L;
         }

         long l5 = l1;
         l1 = k1;
         k1 = j1;
         j1 = i1;
         i1 = l;
         l = k;
         k = j;
         j = i ^ l5 >>> 62 ^ l5 >>> 59 ^ l5 >>> 56;
         long k6 = l5 ^ l5 << 2 ^ l5 << 5;
         b0 += 2;
         i = k6 ^ l5 << 8;
      }

      i2 ^= i4 ^ i4 << 2 ^ i4 << 5 ^ i4 << 8;
      j2 ^= i4 >>> 62 ^ i4 >>> 59 ^ i4 >>> 56;
      along2[0] = i2;
      along2[1] = j2;
      along2[2] = k2;
      along2[3] = l2;
      along2[4] = i3;
      along2[5] = j3;
      along2[6] = k3;
      along2[7] = l3;
   }

   public static void spr_u215E__u2446_/* $VF was: spr⅞⑆ */(long[] along) {
      along[0] = 0L;
      along[1] = 0L;
      along[2] = 0L;
      along[3] = 0L;
      along[4] = 0L;
      along[5] = 0L;
      along[6] = 0L;
      along[7] = 0L;
   }

   public static boolean spr_u2516__u2447_/* $VF was: spr┖⑇ */(long[] along, long[] along1) {
      long i = 0L;
      return (
            (i = 0L | along[0] ^ along1[0])
               | along[1] ^ along1[1]
               | along[2] ^ along1[2]
               | along[3] ^ along1[3]
               | along[4] ^ along1[4]
               | along[5] ^ along1[5]
               | along[6] ^ along1[6]
               | along[7] ^ along1[7]
         )
         == 0L;
   }

   public static void spr_u2582__u2447_/* $VF was: spr▂⑇ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      long j1 = along[5];
      long k1 = along[6];
      long l1;
      long i2 = (l1 = along[7]) >>> 56;
      along1[0] = i << 8 ^ i2 ^ i2 << 2 ^ i2 << 5 ^ i2 << 8;
      along1[1] = j << 8 | i >>> 56;
      along1[2] = k << 8 | j >>> 56;
      along1[3] = l << 8 | k >>> 56;
      along1[4] = i1 << 8 | l >>> 56;
      along1[5] = j1 << 8 | i1 >>> 56;
      along1[6] = k1 << 8 | j1 >>> 56;
      along1[7] = l1 << 8 | k1 >>> 56;
   }

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
      along2[4] = along[4] ^ along1[4];
      along2[5] = along[5] ^ along1[5];
      along2[6] = along[6] ^ along1[6];
      along2[7] = along[7] ^ along1[7];
   }

   public static void spr_u258B__u2447_/* $VF was: spr▋⑇ */(long[] along) {
      along[0] = 2L;
      along[1] = 0L;
      along[2] = 0L;
      along[3] = 0L;
      along[4] = 0L;
      along[5] = 0L;
      along[6] = 0L;
      along[7] = 0L;
   }

   public static void spr_u2046__u2326_/* $VF was: spr⁆⌦ */(long[] along, long[] along1) {
      along1[0] = along[0];
      along1[1] = along[1];
      along1[2] = along[2];
      along1[3] = along[3];
      along1[4] = along[4];
      along1[5] = along[5];
      along1[6] = along[6];
      along1[7] = along[7];
   }

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along3 = new long[16];
      boolean flag = true;
      long[] along2 = along3;

      int i;
      for (int k = i = 0; k < 8; k = i) {
         sprxlh.spr_uFE34__u233B_/* $VF was: spr︴⌻ */(along[i], along2, i++ << 1);
      }

      i = 16;

      while (--i >= 8) {
         long j = along2[i];
         along2[i - 8] = along2[i - 8] ^ j ^ j << 2 ^ j << 5 ^ j << 8;
         along2[i - 8 + 1] = along2[i - 8 + 1] ^ j >>> 62 ^ j >>> 59 ^ j >>> 56;
      }

      spr_u2046__u2326_/* $VF was: spr⁆⌦ */(along2, along1);
   }

   public static void spr_u2042__u2449_/* $VF was: spr⁂⑉ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      long j1 = along[5];
      long k1 = along[6];
      long l1;
      long i2 = (l1 = along[7]) >> 63;
      along1[0] = i << 1 ^ i2 & 293L;
      along1[1] = j << 1 | i >>> 63;
      along1[2] = k << 1 | j >>> 63;
      along1[3] = l << 1 | k >>> 63;
      along1[4] = i1 << 1 | l >>> 63;
      along1[5] = j1 << 1 | i1 >>> 63;
      along1[6] = k1 << 1 | j1 >>> 63;
      along1[7] = l1 << 1 | k1 >>> 63;
   }

   public static void spr_u257F__u2447_/* $VF was: spr╿⑇ */(long[] along) {
      along[0] = 1L;
      along[1] = 0L;
      along[2] = 0L;
      along[3] = 0L;
      along[4] = 0L;
      along[5] = 0L;
      along[6] = 0L;
      along[7] = 0L;
   }
}
