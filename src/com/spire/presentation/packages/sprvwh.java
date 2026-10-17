package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprvwh {
   private static final long spr_u203C_ = 7L;
   private static final long spr_u201D_ = 17592186044415L;
   private static final long[] spr_u2031_;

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
      long k1 = along[l & 7] ^ along[l >>> 3 & 7] << 3 ^ along[l >>> 6 & 7] << 6 ^ along[l >>> 9 & 7] << 9 ^ along[l >>> 12 & 7] << 12;
      byte b0 = 30;

      do {
         l = (int)(i >>> b0);
         long i1 = along[l & 7] ^ along[l >>> 3 & 7] << 3 ^ along[l >>> 6 & 7] << 6 ^ along[l >>> 9 & 7] << 9 ^ along[l >>> 12 & 7] << 12;
         k1 ^= i1 << b0;
         int l1 = -b0;
         b0 -= 15;
         j1 ^= i1 >>> l1;
      } while (b0 > 0);

      along1[k] = k1 & 17592186044415L;
      along1[k + 1] = k1 >>> 44 ^ j1 << 20;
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
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, spr_u2031_, along1);
      along1[0] ^= k;
      along1[1] ^= l;
   }

   static {
      long[] along = new long[3];
      boolean flag = true;
      along[0] = 2791191049453778211L;
      along[1] = 2791191049453778402L;
      along[2] = 6L;
      spr_u2031_ = along;
   }

   public static void spr_u25A8__u233B_/* $VF was: spr▨⌻ */(long[] along, long[] along1) {
      along1[0] = along[0] ^ 1L;
      along1[1] = along[1];
      along1[2] = along[2];
   }

   public static void spr_u25A4__u2327_/* $VF was: spr▤⌧ */(long[] along, long[] along1) {
      sprxlh.spr_u233C__u233A_/* $VF was: spr⌼⌺ */(along, 0, 2, along1, 0);
      along1[4] = sprxlh.spr_u2534__u233A_/* $VF was: spr┴⌺ */((int)along[2]) & 4294967295L;
   }

   public static void spr_u2516__u233C_/* $VF was: spr┖⌼ */(long[] along, long[] along1) {
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(5);
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along1, along2, along1);
   }

   public static void spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(long[] along, int i, long[] along1) {
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(5);
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);

      while (--i > 0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
      }
   }

   public static void spr_u2531__u233C_/* $VF was: spr┱⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along4 = new long[8];
      boolean flag = true;
      long[] along3 = along4;
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along2, along3, along2);
   }

   public static void spr_u2327__u2247_/* $VF was: spr⌧≇ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      j ^= i1 << 61 ^ i1 << 63;
      k ^= i1 >>> 3 ^ i1 >>> 1 ^ i1 ^ i1 << 5;
      l ^= i1 >>> 59;
      i ^= l << 61 ^ l << 63;
      j ^= l >>> 3 ^ l >>> 1 ^ l ^ l << 5;
      long k1;
      long j1 = (k1 = k ^ l >>> 59) >>> 3;
      along1[0] = i ^ j1 ^ j1 << 2 ^ j1 << 3 ^ j1 << 8;
      along1[1] = j ^ j1 >>> 56;
      along1[2] = k1 & 7L;
   }

   public static void spr_u232B__u233B_/* $VF was: spr⌫⌻ */(long[] along, int i) {
      long j;
      long k = (j = along[i + 2]) >>> 3;
      along[i] ^= k ^ k << 2 ^ k << 3 ^ k << 8;
      along[i + 1] = along[i + 1] ^ k >>> 56;
      along[i + 2] = j & 7L;
   }

   public static int spr_u2512__u233C_/* $VF was: spr┒⌼ */(long[] along) {
      return (int)(along[0] ^ along[1] >>> 59 ^ along[2] >>> 1) & 1;
   }

   public static void spr_u224C__u233C_/* $VF was: spr≌⌼ */(long[] along, long[] along1, long[] along2) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      k = (j >>> 24 ^ k << 40) & 17592186044415L;
      j = (i >>> 44 ^ j << 20) & 17592186044415L;
      i &= 17592186044415L;
      long l = along1[0];
      long i1 = along1[1];
      long j1 = along1[2];
      j1 = (i1 >>> 24 ^ j1 << 40) & 17592186044415L;
      i1 = (l >>> 44 ^ i1 << 20) & 17592186044415L;
      l &= 17592186044415L;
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
      l4 ^= k4 >>> 44;
      k4 &= 17592186044415L;
      i5 ^= l4 >>> 44;
      l4 &= 17592186044415L;
      k4 = k4 >>> 1 ^ (l4 & 1L) << 43;
      l4 = l4 >>> 1 ^ (i5 & 1L) << 43;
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
         & 17592186044415L;
      long k5;
      long j6 = k5 = l4 ^ k4 >>> 43;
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
         & 17592186044415L;
      long l5;
      long k6 = l5 = i5 ^ l4 >>> 43;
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
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(5);
      byte b1 = 1;
      sprinh.spr_u251E__u233A_/* $VF was: spr┞⌺ */(along, along1);

      for (byte b0 = 1; b1 < 131; b1 = b0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         b0 += 2;
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         spr_u06E9__u2327_/* $VF was: spr۩⌧ */(along, along1);
      }
   }

   public static void spr_u2022__u233C_/* $VF was: spr•⌼ */(long[] along, long[] along1) {
      if (sprinh.spr_u2580__u233A_/* $VF was: spr▀⌺ */(along)) {
         throw new IllegalStateException();
      }

      long[] along2 = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along3 = sprinh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 2, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 4, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 8, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 16, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 32, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along3, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along, along3);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 65, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along2, along1);
   }

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long[] along4 = new long[8];
      boolean flag = true;
      long[] along3 = along4;
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along4, along2);
   }

   public static void spr_u253E__u233C_/* $VF was: spr┾⌼ */(long[] along) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      long j1 = along[5];
      along[0] = i ^ j << 44;
      along[1] = j >>> 20 ^ k << 24;
      along[2] = k >>> 40 ^ l << 4 ^ i1 << 48;
      along[3] = l >>> 60 ^ j1 << 28 ^ i1 >>> 16;
      along[4] = j1 >>> 36;
      along[5] = 0L;
   }

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
   }

   public static void spr_u2504__u233B_/* $VF was: spr┄⌻ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
      along2[4] = along[4] ^ along1[4];
   }

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(5);
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
   }

   public static long[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return sprvih.spr_u253C__u233A_/* $VF was: spr┼⌺ */(131, biginteger);
   }

   private static void spr_u06E9__u2327_(long[] along, long[] along1) {
      for (int i = 0; i < 3; i++) {
         along1[i] ^= along[i];
      }
   }
}
