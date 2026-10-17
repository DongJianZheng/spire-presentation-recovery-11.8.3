package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfsh {
   private static final long spr_u203C_ = 34359738367L;
   private static final long[] spr_u201D_;
   private static final long spr_u2031_ = 36028797018963967L;

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along2 = sprinh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
   }

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long[] along4 = new long[8];
      boolean flag = true;
      long[] along3 = along4;
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along4, along2);
   }

   public static void spr_u2327__u2247_/* $VF was: spr⌧≇ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      long j1 = along[5];
      k ^= j1 << 29 ^ j1 << 32 ^ j1 << 35 ^ j1 << 36;
      l ^= j1 >>> 35 ^ j1 >>> 32 ^ j1 >>> 29 ^ j1 >>> 28;
      j ^= i1 << 29 ^ i1 << 32 ^ i1 << 35 ^ i1 << 36;
      k ^= i1 >>> 35 ^ i1 >>> 32 ^ i1 >>> 29 ^ i1 >>> 28;
      i ^= l << 29 ^ l << 32 ^ l << 35 ^ l << 36;
      j ^= l >>> 35 ^ l >>> 32 ^ l >>> 29 ^ l >>> 28;
      long k1 = k >>> 35;
      along1[0] = i ^ k1 ^ k1 << 3 ^ k1 << 6 ^ k1 << 7;
      along1[1] = j;
      along1[2] = k & 34359738367L;
   }

   public static void spr_u2504__u233B_/* $VF was: spr┄⌻ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
      along2[4] = along[4] ^ along1[4];
      along2[5] = along[5] ^ along1[5];
   }

   public static void spr_u2525__u233C_/* $VF was: spr┥⌼ */(long[] along, long[] along1) {
      long[] along2;
      long[] along3 = along2 = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[0]);
      long j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[1]);
      long k = i & 4294967295L | j << 32;
      along3[0] = i >>> 32 | j & -4294967296L;
      long l = (i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[2])) & 4294967295L;
      along2[1] = i >>> 32;
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, spr_u201D_, along1);
      along1[0] ^= k;
      along1[1] ^= l;
   }

   public static void spr_u25A8__u233B_/* $VF was: spr▨⌻ */(long[] along, long[] along1) {
      along1[0] = along[0] ^ 1L;
      along1[1] = along[1];
      along1[2] = along[2];
   }

   public static void spr_u257E__u233B_/* $VF was: spr╾⌻ */(long[] along, int i) {
      long j;
      long k = (j = along[i + 2]) >>> 35;
      along[i] ^= k ^ k << 3 ^ k << 6 ^ k << 7;
      along[i + 2] = j & 34359738367L;
   }

   public static void spr_u253E__u233C_/* $VF was: spr┾⌼ */(long[] along) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      long j1 = along[5];
      along[0] = i ^ j << 55;
      along[1] = j >>> 9 ^ k << 46;
      along[2] = k >>> 18 ^ l << 37;
      along[3] = l >>> 27 ^ i1 << 28;
      along[4] = i1 >>> 36 ^ j1 << 19;
      along[5] = j1 >>> 45;
   }

   public static void spr_u2531__u233C_/* $VF was: spr┱⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along4 = new long[8];
      boolean flag = true;
      long[] along3 = along4;
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along2, along3, along2);
   }

   public static void spr_u2022__u233C_/* $VF was: spr•⌼ */(long[] along, long[] along1) {
      if (sprinh.spr_u2580__u233A_/* $VF was: spr▀⌺ */(along)) {
         throw new IllegalStateException();
      }

      long[] along2 = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along3;
      long[] along4 = along3 = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 1, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 1, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 3, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 3, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 9, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 9, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 27, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 27, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 81, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along4, along1);
   }

   public static void spr_u2516__u233C_/* $VF was: spr┖⌼ */(long[] along, long[] along1) {
      long[] along2 = sprinh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along1, along2, along1);
   }

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
   }

   public static long[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return sprvih.spr_u253C__u233A_/* $VF was: spr┼⌺ */(163, biginteger);
   }

   public static void spr_u2520__u233C_/* $VF was: spr┠⌼ */(long[] along, long i, long j, long[] along1, int k) {
      along[1] = j;
      along[2] = along[1] << 1;
      along[3] = along[2] ^ j;
      along[4] = along[2] << 1;
      along[5] = along[4] ^ j;
      along[6] = along[3] << 1;
      along[7] = along[6] ^ j;
      int l = (int)i;
      long j1 = 0L;
      long k1 = along[l & 3];
      byte b0 = 47;

      do {
         l = (int)(i >>> b0);
         long i1 = along[l & 7] ^ along[l >>> 3 & 7] << 3 ^ along[l >>> 6 & 7] << 6;
         k1 ^= i1 << b0;
         int l1 = -b0;
         b0 -= 9;
         j1 ^= i1 >>> l1;
      } while (b0 > 0);

      along1[k] = k1 & 36028797018963967L;
      along1[k + 1] = k1 >>> 55 ^ j1 << 9;
   }

   static {
      long[] along = new long[3];
      boolean flag = true;
      along[0] = -5270498306774157648L;
      along[1] = 5270498306774195053L;
      along[2] = 19634136210L;
      spr_u201D_ = along;
   }

   public static void spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(long[] along, int i, long[] along1) {
      long[] along2 = sprinh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);

      while (--i > 0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
      }
   }

   public static void spr_u224C__u233C_/* $VF was: spr≌⌼ */(long[] along, long[] along1, long[] along2) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      k = j >>> 46 ^ k << 18;
      j = (i >>> 55 ^ j << 9) & 36028797018963967L;
      i &= 36028797018963967L;
      long l = along1[0];
      long i1 = along1[1];
      long j1 = along1[2];
      j1 = i1 >>> 46 ^ j1 << 18;
      i1 = (l >>> 55 ^ i1 << 9) & 36028797018963967L;
      l &= 36028797018963967L;
      long[] along3 = along2;
      long[] along5 = new long[10];
      boolean flag = true;
      long[] along4 = along5;
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along3, i, l, along4, 0);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along3, k, j1, along4, 2);
      long k1 = i ^ j ^ k;
      long l1 = l ^ i1 ^ j1;
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along3, k1, l1, along4, 4);
      long i2 = j << 1 ^ k << 2;
      long j2 = i1 << 1 ^ j1 << 2;
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along3, i ^ i2, l ^ j2, along4, 6);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along3, k1 ^ i2, l1 ^ j2, along4, 8);
      long k2 = along4[6] ^ along4[8];
      long l2 = along4[7] ^ along4[9];
      long i3 = k2 << 1 ^ along4[6];
      long j3 = k2 ^ l2 << 1 ^ along4[7];
      long k3 = l2;
      long l3 = along4[0];
      long i4 = along4[1] ^ along4[0] ^ along4[4];
      long j4 = along4[1] ^ along4[5];
      long k4 = l3 ^ i3 ^ along4[2] << 4 ^ along4[2] << 1;
      long l4 = i4 ^ j3 ^ along4[3] << 4 ^ along4[3] << 1;
      long i5 = j4 ^ k3;
      l4 ^= k4 >>> 55;
      k4 &= 36028797018963967L;
      i5 ^= l4 >>> 55;
      l4 &= 36028797018963967L;
      k4 = k4 >>> 1 ^ (l4 & 1L) << 54;
      l4 = l4 >>> 1 ^ (i5 & 1L) << 54;
      i5 >>>= 1;
      long j5;
      long i6 = j5 = k4 ^ k4 << 1;
      k4 = (
            i6
               ^ i6 << 2
               ^ (i6 ^ i6 << 2) << 4
               ^ (i6 ^ i6 << 2 ^ (i6 ^ i6 << 2) << 4) << 8
               ^ (i6 ^ i6 << 2 ^ (i6 ^ i6 << 2) << 4 ^ (i6 ^ i6 << 2 ^ (i6 ^ i6 << 2) << 4) << 8) << 16
               ^ (
                     i6
                        ^ i6 << 2
                        ^ (i6 ^ i6 << 2) << 4
                        ^ (i6 ^ i6 << 2 ^ (i6 ^ i6 << 2) << 4) << 8
                        ^ (i6 ^ i6 << 2 ^ (i6 ^ i6 << 2) << 4 ^ (i6 ^ i6 << 2 ^ (i6 ^ i6 << 2) << 4) << 8) << 16
                  )
                  << 32
         )
         & 36028797018963967L;
      long k5;
      long j6 = k5 = l4 ^ k4 >>> 54;
      l4 = (
            j6
               ^ j6 << 1
               ^ (j6 ^ j6 << 1) << 2
               ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2) << 4
               ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2 ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2) << 4) << 8
               ^ (
                     j6
                        ^ j6 << 1
                        ^ (j6 ^ j6 << 1) << 2
                        ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2) << 4
                        ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2 ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2) << 4) << 8
                  )
                  << 16
               ^ (
                     j6
                        ^ j6 << 1
                        ^ (j6 ^ j6 << 1) << 2
                        ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2) << 4
                        ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2 ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2) << 4) << 8
                        ^ (
                              j6
                                 ^ j6 << 1
                                 ^ (j6 ^ j6 << 1) << 2
                                 ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2) << 4
                                 ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2 ^ (j6 ^ j6 << 1 ^ (j6 ^ j6 << 1) << 2) << 4) << 8
                           )
                           << 16
                  )
                  << 32
         )
         & 36028797018963967L;
      long l5;
      long k6 = l5 = i5 ^ l4 >>> 54;
      i5 = k6
         ^ k6 << 1
         ^ (k6 ^ k6 << 1) << 2
         ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2) << 4
         ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2 ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2) << 4) << 8
         ^ (
               k6
                  ^ k6 << 1
                  ^ (k6 ^ k6 << 1) << 2
                  ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2) << 4
                  ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2 ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2) << 4) << 8
            )
            << 16
         ^ (
               k6
                  ^ k6 << 1
                  ^ (k6 ^ k6 << 1) << 2
                  ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2) << 4
                  ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2 ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2) << 4) << 8
                  ^ (
                        k6
                           ^ k6 << 1
                           ^ (k6 ^ k6 << 1) << 2
                           ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2) << 4
                           ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2 ^ (k6 ^ k6 << 1 ^ (k6 ^ k6 << 1) << 2) << 4) << 8
                     )
                     << 16
            )
            << 32;
      along2[0] = l3;
      along2[1] = i4 ^ k4 ^ along4[2];
      along2[2] = j4 ^ l4 ^ k4 ^ along4[3];
      along2[3] = i5 ^ l4;
      along2[4] = i5 ^ along4[2];
      along2[5] = along4[3];
      spr_u253E__u233C_/* $VF was: spr┾⌼ */(along2);
   }

   public static void spr_u258F__u233B_/* $VF was: spr▏⌻ */(long[] along, long[] along1) {
      long[] along2 = sprinh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      byte b1 = 1;
      sprinh.spr_u251E__u233A_/* $VF was: spr┞⌺ */(along, along1);

      for (byte b0 = 1; b1 < 163; b1 = b0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         b0 += 2;
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         spr_u06E9__u2327_/* $VF was: spr۩⌧ */(along, along1);
      }
   }

   public static int spr_u2512__u233C_/* $VF was: spr┒⌼ */(long[] along) {
      return (int)(along[0] ^ along[2] >>> 29) & 1;
   }

   public static void spr_u25A4__u2327_/* $VF was: spr▤⌧ */(long[] along, long[] along1) {
      sprxlh.spr_u233C__u233A_/* $VF was: spr⌼⌺ */(along, 0, 3, along1, 0);
   }

   private static void spr_u06E9__u2327_(long[] along, long[] along1) {
      for (int i = 0; i < 3; i++) {
         along1[i] ^= along[i];
      }
   }
}
