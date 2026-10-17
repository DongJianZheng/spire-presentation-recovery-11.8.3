package com.spire.presentation.packages;

import java.math.BigInteger;

public class spryph {
   private static final long spr_u201D_ = 1L;
   private static final long spr_u2031_ = 562949953421311L;

   public static void spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(long[] along, int i, long[] along1) {
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);

      while (--i > 0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
      }
   }

   public static void spr_u25A4__u2327_/* $VF was: spr▤⌧ */(long[] along, long[] along1) {
      sprxlh.spr_u233C__u233A_/* $VF was: spr⌼⌺ */(along, 0, 3, along1, 0);
      along1[6] = along[3] & 1L;
   }

   public static void spr_u2531__u233C_/* $VF was: spr┱⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along3 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along2, along3, along2);
   }

   public static void spr_u2525__u233C_/* $VF was: spr┥⌼ */(long[] along, long[] along1) {
      long i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[0]);
      long j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[1]);
      long k = i & 4294967295L | j << 32;
      long l = i >>> 32 | j & -4294967296L;
      long i1 = (i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[2])) & 4294967295L ^ along[3] << 32;
      long j1 = i >>> 32;
      along1[0] = k ^ l << 8;
      along1[1] = i1 ^ j1 << 8 ^ l >>> 56 ^ l << 33;
      along1[2] = j1 >>> 56 ^ j1 << 33 ^ l >>> 31;
      along1[3] = j1 >>> 31;
   }

   public static void spr_u258F__u233B_/* $VF was: spr▏⌻ */(long[] along, long[] along1) {
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      byte b1 = 1;
      sprmeh.spr_u251E__u233A_/* $VF was: spr┞⌺ */(along, along1);

      for (byte b0 = 1; b1 < 193; b1 = b0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         b0 += 2;
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         spr_u06E9__u2327_/* $VF was: spr۩⌧ */(along, along1);
      }
   }

   public static long[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return sprvih.spr_u253C__u233A_/* $VF was: spr┼⌺ */(193, biginteger);
   }

   public static void spr_u253E__u233C_/* $VF was: spr┾⌼ */(long[] along) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      long j1 = along[5];
      long k1 = along[6];
      long l1 = along[7];
      along[0] = i ^ j << 49;
      along[1] = j >>> 15 ^ k << 34;
      along[2] = k >>> 30 ^ l << 19;
      along[3] = l >>> 45 ^ i1 << 4 ^ j1 << 53;
      along[4] = i1 >>> 60 ^ k1 << 38 ^ j1 >>> 11;
      along[5] = k1 >>> 26 ^ l1 << 23;
      along[6] = l1 >>> 41;
      along[7] = 0L;
   }

   public static void spr_u2327__u2247_/* $VF was: spr⌧≇ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      long j1 = along[5];
      long k1 = along[6];
      k ^= k1 << 63;
      l ^= k1 >>> 1 ^ k1 << 14;
      i1 ^= k1 >>> 50;
      j ^= j1 << 63;
      k ^= j1 >>> 1 ^ j1 << 14;
      l ^= j1 >>> 50;
      i ^= i1 << 63;
      j ^= i1 >>> 1 ^ i1 << 14;
      k ^= i1 >>> 50;
      long l1 = l >>> 1;
      along1[0] = i ^ l1 ^ l1 << 15;
      along1[1] = j ^ l1 >>> 49;
      along1[2] = k;
      along1[3] = l & 1L;
   }

   public static void spr_u2022__u233C_/* $VF was: spr•⌼ */(long[] along, long[] along1) {
      if (sprmeh.spr_u2580__u233A_/* $VF was: spr▀⌺ */(along)) {
         throw new IllegalStateException();
      }

      long[] along2 = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along3;
      long[] along4 = along3 = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 1, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 1, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 3, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 6, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 12, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 24, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 48, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 96, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along4, along1);
   }

   public static void spr_u2516__u233C_/* $VF was: spr┖⌼ */(long[] along, long[] along1) {
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along1, along2, along1);
   }

   public static void spr_u25A8__u233B_/* $VF was: spr▨⌻ */(long[] along, long[] along1) {
      along1[0] = along[0] ^ 1L;
      along1[1] = along[1];
      along1[2] = along[2];
      along1[3] = along[3];
   }

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
   }

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long[] along3;
      long[] along4 = along3 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along4, along2);
   }

   public static void spr_u2534__u233B_/* $VF was: spr┴⌻ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      along1[0] = i & 562949953421311L;
      along1[1] = (i >>> 49 ^ j << 15) & 562949953421311L;
      along1[2] = (j >>> 34 ^ k << 30) & 562949953421311L;
      along1[3] = k >>> 19 ^ l << 45;
   }

   public static void spr_u2504__u233B_/* $VF was: spr┄⌻ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
      along2[4] = along[4] ^ along1[4];
      along2[5] = along[5] ^ along1[5];
      along2[6] = along[6] ^ along1[6];
   }

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
   }

   public static int spr_u2512__u233C_/* $VF was: spr┒⌼ */(long[] along) {
      return (int)along[0] & 1;
   }

   public static void spr_u222D__u2326_/* $VF was: spr∭⌦ */(long[] along, long i, long j, long[] along1, int k) {
      along[1] = j;
      along[2] = along[1] << 1;
      along[3] = along[2] ^ j;
      along[4] = along[2] << 1;
      along[5] = along[4] ^ j;
      along[6] = along[3] << 1;
      along[7] = along[6] ^ j;
      int l = (int)i;
      long j1 = 0L;
      long k1 = along[l & 7] ^ along[l >>> 3 & 7] << 3;
      byte b0 = 36;

      do {
         l = (int)(i >>> b0);
         long i1 = along[l & 7] ^ along[l >>> 3 & 7] << 3 ^ along[l >>> 6 & 7] << 6 ^ along[l >>> 9 & 7] << 9 ^ along[l >>> 12 & 7] << 12;
         k1 ^= i1 << b0;
         int l1 = -b0;
         b0 -= 15;
         j1 ^= i1 >>> l1;
      } while (b0 > 0);

      along1[k] ^= k1 & 562949953421311L;
      along1[k + 1] = along1[k + 1] ^ k1 >>> 49 ^ j1 << 15;
   }

   public static void spr_u224C__u233C_/* $VF was: spr≌⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along8 = new long[4];
      boolean flag = true;
      long[] along3 = along8;
      along8 = new long[4];
      flag = true;
      long[] along4 = along8;
      spr_u2534__u233B_/* $VF was: spr┴⌻ */(along, along3);
      spr_u2534__u233B_/* $VF was: spr┴⌻ */(along1, along4);
      along8 = new long[8];
      flag = true;
      long[] along5 = along8;
      int j2 = 5;
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[0], along4[0], along2, 0);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[1], along4[1], along2, 1);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[2], along4[2], along2, 2);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[3], along4[3], along2, 3);

      for (int i = 5; j2 > 0; j2 = i) {
         int k3 = i;
         long i3 = along2[i] ^ along2[i - 1];
         i--;
         along2[k3] = i3;
      }

      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[0] ^ along3[1], along4[0] ^ along4[1], along2, 1);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[2] ^ along3[3], along4[2] ^ along4[3], along2, 3);

      int l1;
      for (int k2 = l1 = 7; k2 > 1; k2 = l1) {
         int l2 = l1;
         long j3 = along2[l1] ^ along2[l1 - 2];
         l1--;
         along2[l2] = j3;
      }

      long i2 = along3[0] ^ along3[2];
      long j = along3[1] ^ along3[3];
      long k = along4[0] ^ along4[2];
      long l = along4[1] ^ along4[3];
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, i2 ^ j, k ^ l, along2, 3);
      long[] along7 = new long[3];
      boolean flag1 = true;
      long[] along6 = along7;
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, i2, k, along6, 0);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, j, l, along6, 1);
      long i1 = along6[0];
      long j1 = along6[1];
      long k1 = along6[2];
      along2[2] ^= i1;
      along2[3] ^= i1 ^ j1;
      along2[4] ^= k1 ^ j1;
      along2[5] ^= k1;
      spr_u253E__u233C_/* $VF was: spr┾⌼ */(along2);
   }

   public static void spr_u2153__u233B_/* $VF was: spr⅓⌻ */(long[] along, int i) {
      long j;
      long k = (j = along[i + 3]) >>> 1;
      along[i] ^= k ^ k << 15;
      along[i + 1] = along[i + 1] ^ k >>> 49;
      along[i + 3] = j & 1L;
   }

   private static void spr_u06E9__u2327_(long[] along, long[] along1) {
      for (int i = 0; i < 4; i++) {
         along1[i] ^= along[i];
      }
   }
}
