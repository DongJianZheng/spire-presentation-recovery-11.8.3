package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprmwh {
   private static final long spr_u201D_ = 1152921504606846975L;
   private static final long spr_u2031_ = 140737488355327L;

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

      j1 ^= (i & 585610922974906400L & j << 4 >> 63) >>> 5;
      along1[k] ^= k1 & 1152921504606846975L;
      along1[k + 1] = along1[k + 1] ^ k1 >>> 60 ^ j1 << 4;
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

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
   }

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long[] along3;
      long[] along4 = along3 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along4, along2);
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

   public static void spr_u2534__u233B_/* $VF was: spr┴⌻ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      along1[0] = i & 1152921504606846975L;
      along1[1] = (i >>> 60 ^ j << 4) & 1152921504606846975L;
      along1[2] = (j >>> 56 ^ k << 8) & 1152921504606846975L;
      along1[3] = k >>> 52 ^ l << 12;
   }

   public static void spr_u258F__u233B_/* $VF was: spr▏⌻ */(long[] along, long[] along1) {
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      byte b1 = 1;
      sprmeh.spr_u251E__u233A_/* $VF was: spr┞⌺ */(along, along1);

      for (byte b0 = 1; b1 < 239; b1 = b0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         b0 += 2;
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         spr_u06E9__u2327_/* $VF was: spr۩⌧ */(along, along1);
      }
   }

   private static void spr_u06E9__u2327_(long[] along, long[] along1) {
      for (int i = 0; i < 4; i++) {
         along1[i] ^= along[i];
      }
   }

   public static void spr_u2516__u233C_/* $VF was: spr┖⌼ */(long[] along, long[] along1) {
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along1, along2, along1);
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

   public static void spr_u25A4__u2327_/* $VF was: spr▤⌧ */(long[] along, long[] along1) {
      sprxlh.spr_u233C__u233A_/* $VF was: spr⌼⌺ */(along, 0, 4, along1, 0);
   }

   public static void spr_u2447__u233C_/* $VF was: spr⑇⌼ */(long[] along, int i) {
      long j;
      long k = (j = along[i + 3]) >>> 47;
      along[i] ^= k;
      along[i + 2] = along[i + 2] ^ k << 30;
      along[i + 3] = j & 140737488355327L;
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
      l ^= l1 << 17;
      i1 ^= l1 >>> 47;
      j1 ^= l1 << 47;
      k1 ^= l1 >>> 17;
      k ^= k1 << 17;
      l ^= k1 >>> 47;
      i1 ^= k1 << 47;
      j1 ^= k1 >>> 17;
      j ^= j1 << 17;
      k ^= j1 >>> 47;
      l ^= j1 << 47;
      i1 ^= j1 >>> 17;
      i ^= i1 << 17;
      j ^= i1 >>> 47;
      k ^= i1 << 47;
      long j2;
      long i2 = (j2 = l ^ i1 >>> 17) >>> 47;
      along1[0] = i ^ i2;
      along1[1] = j;
      along1[2] = k ^ i2 << 30;
      along1[3] = j2 & 140737488355327L;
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
      along[0] = i ^ j << 60;
      along[1] = j >>> 4 ^ k << 56;
      along[2] = k >>> 8 ^ l << 52;
      along[3] = l >>> 12 ^ i1 << 48;
      along[4] = i1 >>> 16 ^ j1 << 44;
      along[5] = j1 >>> 20 ^ k1 << 40;
      along[6] = k1 >>> 24 ^ l1 << 36;
      along[7] = l1 >>> 28;
   }

   public static long[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return sprvih.spr_u253C__u233A_/* $VF was: spr┼⌺ */(239, biginteger);
   }

   public static int spr_u2512__u233C_/* $VF was: spr┒⌼ */(long[] along) {
      return (int)(along[0] ^ along[1] >>> 17 ^ along[2] >>> 34) & 1;
   }

   public static void spr_u2531__u233C_/* $VF was: spr┱⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along3 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along2, along3, along2);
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
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along2, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 59, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along3, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along, along3);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 119, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along2, along1);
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

   public static void spr_u2525__u233C_/* $VF was: spr┥⌼ */(long[] along, long[] along1) {
      long i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[0]);
      long j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[1]);
      long k = i & 4294967295L | j << 32;
      long l = i >>> 32 | j & -4294967296L;
      i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[2]);
      j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[3]);
      long i1 = i & 4294967295L | j << 32;
      long j1;
      long l1 = (j1 = i >>> 32 | j & -4294967296L) >>> 49;
      long k1 = l >>> 49 | j1 << 15;
      j1 ^= l << 15;
      long[] along2 = sprmeh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      int[] aint1 = new int[2];
      boolean flag = true;
      aint1[0] = 39;
      aint1[1] = 120;
      int[] aint = aint1;

      int i2;
      for (int l2 = i2 = 0; l2 < aint.length; l2 = i2) {
         int j2 = aint[i2] >>> 6;
         int k2 = aint[i2] & 63;
         along2[j2] ^= l << k2;
         along2[j2 + 1] = along2[j2 + 1] ^ (j1 << k2 | l >>> -k2);
         along2[j2 + 2] = along2[j2 + 2] ^ (k1 << k2 | j1 >>> -k2);
         along2[j2 + 3] = along2[j2 + 3] ^ (l1 << k2 | k1 >>> -k2);
         int j3 = j2 + 4;
         long i3 = along2[j2 + 4] ^ l1 >>> -k2;
         i2++;
         along2[j3] = i3;
      }

      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
      along1[0] ^= k;
      along1[1] ^= i1;
   }
}
