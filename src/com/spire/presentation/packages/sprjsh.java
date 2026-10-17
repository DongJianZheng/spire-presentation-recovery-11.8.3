package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprjsh {
   private static final long spr_u201D_ = 576460752303423487L;
   private static final long spr_u2031_ = 33554431L;

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(13);
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
   }

   public static void spr_u2516__u233C_/* $VF was: spr┖⌼ */(long[] along, long[] along1) {
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(13);
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along1, along2, along1);
   }

   public static void spr_u2525__u233C_/* $VF was: spr┥⌼ */(long[] along, long[] along1) {
      long i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[0]);
      long j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[1]);
      long k = i & 4294967295L | j << 32;
      long l = i >>> 32 | j & -4294967296L;
      i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[2]);
      j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[3]);
      long i1 = i & 4294967295L | j << 32;
      long j1 = i >>> 32 | j & -4294967296L;
      i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[4]);
      j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[5]);
      long k1 = i & 4294967295L | j << 32;
      long l1 = i >>> 32 | j & -4294967296L;
      long i2 = (i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[6])) & 4294967295L;
      long j2 = i >>> 32;
      along1[0] = k ^ l << 44;
      along1[1] = i1 ^ j1 << 44 ^ l >>> 20;
      along1[2] = k1 ^ l1 << 44 ^ j1 >>> 20;
      along1[3] = i2 ^ j2 << 44 ^ l1 >>> 20 ^ l << 13;
      along1[4] = j2 >>> 20 ^ j1 << 13 ^ l >>> 51;
      along1[5] = l1 << 13 ^ j1 >>> 51;
      along1[6] = j2 << 13 ^ l1 >>> 51;
   }

   public static int spr_u2512__u233C_/* $VF was: spr┒⌼ */(long[] along) {
      return (int)along[0] & 1;
   }

   public static void spr_u25A4__u2327_/* $VF was: spr▤⌧ */(long[] along, long[] along1) {
      sprxlh.spr_u233C__u233A_/* $VF was: spr⌼⌺ */(along, 0, 6, along1, 0);
      along1[12] = sprxlh.spr_u25A1__u233A_/* $VF was: spr□⌺ */((int)along[6]);
   }

   public static void spr_u2022__u233C_/* $VF was: spr•⌼ */(long[] along, long[] along1) {
      if (sprweh.spr_u2580__u233A_/* $VF was: spr▀⌺ */(along)) {
         throw new IllegalStateException();
      }

      long[] along2 = sprweh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along3 = sprweh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along4;
      long[] along5 = along4 = sprweh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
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
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along4);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along4, 24, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 24, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 48, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 96, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 192, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along5, along1);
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
      long i2 = along[12];
      j1 ^= i2 << 39;
      k1 ^= i2 >>> 25 ^ i2 << 62;
      l1 ^= i2 >>> 2;
      i2 = along[11];
      i1 ^= i2 << 39;
      j1 ^= i2 >>> 25 ^ i2 << 62;
      k1 ^= i2 >>> 2;
      i2 = along[10];
      l ^= i2 << 39;
      i1 ^= i2 >>> 25 ^ i2 << 62;
      j1 ^= i2 >>> 2;
      i2 = along[9];
      k ^= i2 << 39;
      l ^= i2 >>> 25 ^ i2 << 62;
      i1 ^= i2 >>> 2;
      i2 = along[8];
      j ^= i2 << 39;
      k ^= i2 >>> 25 ^ i2 << 62;
      l ^= i2 >>> 2;
      i2 = l1;
      i ^= i2 << 39;
      j ^= i2 >>> 25 ^ i2 << 62;
      k ^= i2 >>> 2;
      long j2 = k1 >>> 25;
      along1[0] = i ^ j2;
      along1[1] = j ^ j2 << 23;
      along1[2] = k;
      along1[3] = l;
      along1[4] = i1;
      along1[5] = j1;
      along1[6] = k1 & 33554431L;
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
      long i2 = along[8];
      long j2 = along[9];
      long k2 = along[10];
      long l2 = along[11];
      long i3 = along[12];
      long j3 = along[13];
      along[0] = i ^ j << 59;
      along[1] = j >>> 5 ^ k << 54;
      along[2] = k >>> 10 ^ l << 49;
      along[3] = l >>> 15 ^ i1 << 44;
      along[4] = i1 >>> 20 ^ j1 << 39;
      along[5] = j1 >>> 25 ^ k1 << 34;
      along[6] = k1 >>> 30 ^ l1 << 29;
      along[7] = l1 >>> 35 ^ i2 << 24;
      along[8] = i2 >>> 40 ^ j2 << 19;
      along[9] = j2 >>> 45 ^ k2 << 14;
      along[10] = k2 >>> 50 ^ l2 << 9;
      along[11] = l2 >>> 55 ^ i3 << 4 ^ j3 << 63;
      along[12] = j3 >>> 1;
   }

   public static void spr_u2504__u233B_/* $VF was: spr┄⌻ */(long[] along, long[] along1, long[] along2) {
      int i;
      for (int j = i = 0; j < 13; j = i) {
         int k = i;
         long l = along[i] ^ along1[i];
         i++;
         along2[k] = l;
      }
   }

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
      along2[4] = along[4] ^ along1[4];
      along2[5] = along[5] ^ along1[5];
      along2[6] = along[6] ^ along1[6];
   }

   public static long[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return sprvih.spr_u253C__u233A_/* $VF was: spr┼⌺ */(409, biginteger);
   }

   public static void spr_u258F__u233B_/* $VF was: spr▏⌻ */(long[] along, long[] along1) {
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(13);
      byte b1 = 1;
      sprweh.spr_u251E__u233A_/* $VF was: spr┞⌺ */(along, along1);

      for (byte b0 = 1; b1 < 409; b1 = b0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         b0 += 2;
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         spr_u06E9__u2327_/* $VF was: spr۩⌧ */(along, along1);
      }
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
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(13);
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);

      while (--i > 0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
      }
   }

   public static void spr_u2326__u233B_/* $VF was: spr⌦⌻ */(long[] along, int i) {
      long j;
      long k = (j = along[i + 6]) >>> 25;
      along[i] ^= k;
      along[i + 1] = along[i + 1] ^ k << 23;
      along[i + 6] = j & 33554431L;
   }

   public static void spr_u2531__u233C_/* $VF was: spr┱⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along3 = sprweh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along2, along3, along2);
   }

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long[] along3;
      long[] along4 = along3 = sprweh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along4, along2);
   }

   public static void spr_u2534__u233B_/* $VF was: spr┴⌻ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      long j1 = along[5];
      long k1 = along[6];
      along1[0] = i & 576460752303423487L;
      along1[1] = (i >>> 59 ^ j << 5) & 576460752303423487L;
      along1[2] = (j >>> 54 ^ k << 10) & 576460752303423487L;
      along1[3] = (k >>> 49 ^ l << 15) & 576460752303423487L;
      along1[4] = (l >>> 44 ^ i1 << 20) & 576460752303423487L;
      along1[5] = (i1 >>> 39 ^ j1 << 25) & 576460752303423487L;
      along1[6] = j1 >>> 34 ^ k1 << 30;
   }

   public static void spr_u25A8__u233B_/* $VF was: spr▨⌻ */(long[] along, long[] along1) {
      along1[0] = along[0] ^ 1L;
      along1[1] = along[1];
      along1[2] = along[2];
      along1[3] = along[3];
      along1[4] = along[4];
      along1[5] = along[5];
      along1[6] = along[6];
   }

   public static void spr_u224C__u233C_/* $VF was: spr≌⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along6 = new long[7];
      boolean flag = true;
      long[] along3 = along6;
      along6 = new long[7];
      flag = true;
      long[] along4 = along6;
      spr_u2534__u233B_/* $VF was: spr┴⌻ */(along, along3);
      spr_u2534__u233B_/* $VF was: spr┴⌻ */(along1, along4);
      along6 = new long[8];
      flag = true;
      long[] along5 = along6;

      int i;
      for (int k2 = i = 0; k2 < 7; k2 = i) {
         spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[i], along4[i], along2, i++ << 1);
      }

      long l = along2[0];
      long j = along2[1];
      long i1 = l ^ along2[2];
      along2[1] = i1 ^ j;
      j ^= along2[3];
      long j1 = i1 ^ along2[4];
      along2[2] = j1 ^ j;
      j ^= along2[5];
      long k1 = j1 ^ along2[6];
      along2[3] = k1 ^ j;
      j ^= along2[7];
      long l1 = k1 ^ along2[8];
      along2[4] = l1 ^ j;
      j ^= along2[9];
      long i2 = l1 ^ along2[10];
      along2[5] = i2 ^ j;
      j ^= along2[11];
      long j2 = i2 ^ along2[12];
      along2[6] = j2 ^ j;
      j ^= along2[13];
      long k = j2 ^ j;
      along2[7] = along2[0] ^ k;
      along2[8] = along2[1] ^ k;
      along2[9] = along2[2] ^ k;
      along2[10] = along2[3] ^ k;
      along2[11] = along2[4] ^ k;
      along2[12] = along2[5] ^ k;
      along2[13] = along2[6] ^ k;
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[0] ^ along3[1], along4[0] ^ along4[1], along2, 1);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[0] ^ along3[2], along4[0] ^ along4[2], along2, 2);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[0] ^ along3[3], along4[0] ^ along4[3], along2, 3);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[1] ^ along3[2], along4[1] ^ along4[2], along2, 3);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[0] ^ along3[4], along4[0] ^ along4[4], along2, 4);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[1] ^ along3[3], along4[1] ^ along4[3], along2, 4);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[0] ^ along3[5], along4[0] ^ along4[5], along2, 5);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[1] ^ along3[4], along4[1] ^ along4[4], along2, 5);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[2] ^ along3[3], along4[2] ^ along4[3], along2, 5);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[0] ^ along3[6], along4[0] ^ along4[6], along2, 6);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[1] ^ along3[5], along4[1] ^ along4[5], along2, 6);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[2] ^ along3[4], along4[2] ^ along4[4], along2, 6);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[1] ^ along3[6], along4[1] ^ along4[6], along2, 7);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[2] ^ along3[5], along4[2] ^ along4[5], along2, 7);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[3] ^ along3[4], along4[3] ^ along4[4], along2, 7);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[2] ^ along3[6], along4[2] ^ along4[6], along2, 8);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[3] ^ along3[5], along4[3] ^ along4[5], along2, 8);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[3] ^ along3[6], along4[3] ^ along4[6], along2, 9);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[4] ^ along3[5], along4[4] ^ along4[5], along2, 9);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[4] ^ along3[6], along4[4] ^ along4[6], along2, 10);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along5, along3[5] ^ along3[6], along4[5] ^ along4[6], along2, 11);
      spr_u253E__u233C_/* $VF was: spr┾⌼ */(along2);
   }
   private static void spr_u06E9__u2327_(long[] along, long[] along1) {
      for (int i = 0; i < 7; i++) {
         along1[i] ^= along[i];
      }
   }
}
