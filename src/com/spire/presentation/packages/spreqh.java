package com.spire.presentation.packages;

import java.math.BigInteger;

public class spreqh {
   private static final long spr_u201D_ = 2199023255551L;
   private static final long spr_u2031_ = 576460752303423487L;

   public static int spr_u2512__u233C_/* $VF was: spr┒⌼ */(long[] along) {
      return (int)(along[0] ^ along[2] >>> 31) & 1;
   }

   public static void spr_u2531__u233C_/* $VF was: spr┱⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along3 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along2, along3, along2);
   }

   public static void spr_u258F__u233B_/* $VF was: spr▏⌻ */(long[] along, long[] along1) {
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      byte b1 = 1;
      sprmeh.spr_u251E__u233A_/* $VF was: spr┞⌺ */(along, along1);

      for (byte b0 = 1; b1 < 233; b1 = b0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         b0 += 2;
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         spr_u06E9__u2327_/* $VF was: spr۩⌧ */(along, along1);
      }
   }

   public static void spr_u2525__u233C_/* $VF was: spr┥⌼ */(long[] along, long[] along1) {
      long i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[0]);
      long j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[1]);
      long k = i & 4294967295L | j << 32;
      long l = i >>> 32 | j & -4294967296L;
      i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[2]);
      j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[3]);
      long i1 = i & 4294967295L | j << 32;
      long j1;
      long k1 = (j1 = i >>> 32 | j & -4294967296L) >>> 27;
      j1 ^= l >>> 27 | j1 << 37;
      l ^= l << 37;
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      int[] aint1 = new int[3];
      boolean flag = true;
      aint1[0] = 32;
      aint1[1] = 117;
      aint1[2] = 191;
      int[] aint = aint1;

      int l1;
      for (int k2 = l1 = 0; k2 < aint.length; k2 = l1) {
         int i2 = aint[l1] >>> 6;
         int j2 = aint[l1] & 63;
         along2[i2] ^= l << j2;
         along2[i2 + 1] = along2[i2 + 1] ^ (j1 << j2 | l >>> -j2);
         along2[i2 + 2] = along2[i2 + 2] ^ (k1 << j2 | j1 >>> -j2);
         int i3 = i2 + 3;
         long l2 = along2[i2 + 3] ^ k1 >>> -j2;
         l1++;
         along2[i3] = l2;
      }

      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
      along1[0] ^= k;
      along1[1] ^= i1;
   }

   public static void spr_u2327__u2247_/* $VF was: spr⌧≇ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      long j1 = along[5];
      long k1 = along[6];
      long l1 = along[7];
      l ^= l1 << 23;
      i1 ^= l1 >>> 41 ^ l1 << 33;
      j1 ^= l1 >>> 31;
      k ^= k1 << 23;
      l ^= k1 >>> 41 ^ k1 << 33;
      i1 ^= k1 >>> 31;
      j ^= j1 << 23;
      k ^= j1 >>> 41 ^ j1 << 33;
      l ^= j1 >>> 31;
      i ^= i1 << 23;
      j ^= i1 >>> 41 ^ i1 << 33;
      k ^= i1 >>> 31;
      long i2 = l >>> 41;
      along1[0] = i ^ i2;
      along1[1] = j ^ i2 << 10;
      along1[2] = k;
      along1[3] = l & 2199023255551L;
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
      byte b0 = 54;

      do {
         l = (int)(i >>> b0);
         long i1 = along[l & 7] ^ along[l >>> 3 & 7] << 3;
         k1 ^= i1 << b0;
         int l1 = -b0;
         b0 -= 6;
         j1 ^= i1 >>> l1;
      } while (b0 > 0);

      along1[k] ^= k1 & 576460752303423487L;
      along1[k + 1] = along1[k + 1] ^ k1 >>> 59 ^ j1 << 5;
   }

   public static void spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(long[] along, int i, long[] along1) {
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);

      while (--i > 0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
      }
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

   public static void spr_u2022__u233C_/* $VF was: spr•⌼ */(long[] along, long[] along1) {
      if (sprmeh.spr_u2580__u233A_/* $VF was: spr▀⌺ */(along)) {
         throw new IllegalStateException();
      }

      long[] along2 = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along3 = sprmeh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along, along2);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along2, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 3, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along3, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along, along3);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 7, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 14, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along3, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along, along3);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 29, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 58, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 116, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along2, along1);
   }

   public static long[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return sprvih.spr_u253C__u233A_/* $VF was: spr┼⌺ */(233, biginteger);
   }

   public static void spr_u2504__u233B_/* $VF was: spr┄⌻ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
      along2[4] = along[4] ^ along1[4];
      along2[5] = along[5] ^ along1[5];
      along2[6] = along[6] ^ along1[6];
      along2[7] = along[7] ^ along1[7];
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
      along[0] = i ^ j << 59;
      along[1] = j >>> 5 ^ k << 54;
      along[2] = k >>> 10 ^ l << 49;
      along[3] = l >>> 15 ^ i1 << 44;
      along[4] = i1 >>> 20 ^ j1 << 39;
      along[5] = j1 >>> 25 ^ k1 << 34;
      along[6] = k1 >>> 30 ^ l1 << 29;
      along[7] = l1 >>> 35;
   }

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
   }

   public static void spr_u25A4__u2327_/* $VF was: spr▤⌧ */(long[] along, long[] along1) {
      sprxlh.spr_u233C__u233A_/* $VF was: spr⌼⌺ */(along, 0, 4, along1, 0);
   }

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long[] along3;
      long[] along4 = along3 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along4, along2);
   }

   public static void spr_u2516__u233C_/* $VF was: spr┖⌼ */(long[] along, long[] along1) {
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along1, along2, along1);
   }

   public static void spr_u2534__u233B_/* $VF was: spr┴⌻ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      along1[0] = i & 576460752303423487L;
      along1[1] = (i >>> 59 ^ j << 5) & 576460752303423487L;
      along1[2] = (j >>> 54 ^ k << 10) & 576460752303423487L;
      along1[3] = k >>> 49 ^ l << 15;
   }

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
   }

   public static void spr_u25A8__u233B_/* $VF was: spr▨⌻ */(long[] along, long[] along1) {
      along1[0] = along[0] ^ 1L;
      along1[1] = along[1];
      along1[2] = along[2];
      along1[3] = along[3];
   }

   public static void spr_u224C__u233B_/* $VF was: spr≌⌻ */(long[] along, int i) {
      long j;
      long k = (j = along[i + 3]) >>> 41;
      along[i] ^= k;
      along[i + 1] = along[i + 1] ^ k << 10;
      along[i + 3] = j & 2199023255551L;
   }

   private static void spr_u06E9__u2327_(long[] along, long[] along1) {
      for (int i = 0; i < 4; i++) {
         along1[i] ^= along[i];
      }
   }
}
