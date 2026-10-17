package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprjxh {
   private static final long spr_u203C_ = 144115188075855871L;
   private static final long[] spr_u201D_;
   private static final long spr_u2031_ = 134217727L;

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
      along[0] = i ^ j << 57;
      along[1] = j >>> 7 ^ k << 50;
      along[2] = k >>> 14 ^ l << 43;
      along[3] = l >>> 21 ^ i1 << 36;
      along[4] = i1 >>> 28 ^ j1 << 29;
      along[5] = j1 >>> 35 ^ k1 << 22;
      along[6] = k1 >>> 42 ^ l1 << 15;
      along[7] = l1 >>> 49 ^ i2 << 8;
      along[8] = i2 >>> 56 ^ j2 << 1;
      along[9] = j2 >>> 63;
   }

   public static void spr_u2516__u233C_/* $VF was: spr┖⌼ */(long[] along, long[] along1) {
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(9);
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along1, along2, along1);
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
      long k1 = along[l & 7];
      byte b0 = 48;

      do {
         l = (int)(i >>> b0);
         long i1 = along[l & 7] ^ along[l >>> 3 & 7] << 3 ^ along[l >>> 6 & 7] << 6;
         k1 ^= i1 << b0;
         int l1 = -b0;
         b0 -= 9;
         j1 ^= i1 >>> l1;
      } while (b0 > 0);

      j1 ^= (i & 72198606942111744L & j << 7 >> 63) >>> 8;
      along1[k] = k1 & 144115188075855871L;
      along1[k + 1] = k1 >>> 57 ^ j1 << 7;
   }

   public static void spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(long[] along, int i, long[] along1) {
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(9);
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);

      while (--i > 0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
      }
   }

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(9);
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
   }

   static {
      long[] along = new long[5];
      boolean flag = true;
      along[0] = 878416384462358536L;
      along[1] = 3513665537849438403L;
      along[2] = -9076969306111048948L;
      along[3] = 585610922974906400L;
      along[4] = 34087042L;
      spr_u201D_ = along;
   }

   public static void spr_u258F__u233B_/* $VF was: spr▏⌻ */(long[] along, long[] along1) {
      long[] along2 = sprvih.spr_u251F__u233A_/* $VF was: spr┟⌺ */(9);
      byte b1 = 1;
      sprdih.spr_u251E__u233A_/* $VF was: spr┞⌺ */(along, along1);

      for (byte b0 = 1; b1 < 283; b1 = b0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         b0 += 2;
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         spr_u06E9__u2327_/* $VF was: spr۩⌧ */(along, along1);
      }
   }

   public static void spr_u224C__u233C_/* $VF was: spr≌⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along7 = new long[5];
      boolean flag = true;
      long[] along3 = along7;
      along7 = new long[5];
      flag = true;
      long[] along4 = along7;
      spr_u2534__u233B_/* $VF was: spr┴⌻ */(along, along3);
      spr_u2534__u233B_/* $VF was: spr┴⌻ */(along1, along4);
      long[] along5 = along2;
      long[] along8 = new long[26];
      boolean flag1 = true;
      long[] along6 = along8;
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, along3[0], along4[0], along6, 0);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, along3[1], along4[1], along6, 2);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, along3[2], along4[2], along6, 4);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, along3[3], along4[3], along6, 6);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, along3[4], along4[4], along6, 8);
      long i = along3[0] ^ along3[1];
      long j = along4[0] ^ along4[1];
      long k = along3[0] ^ along3[2];
      long l = along4[0] ^ along4[2];
      long i1 = along3[2] ^ along3[4];
      long j1 = along4[2] ^ along4[4];
      long k1 = along3[3] ^ along3[4];
      long l1 = along4[3] ^ along4[4];
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, k ^ along3[3], l ^ along4[3], along6, 18);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, i1 ^ along3[1], j1 ^ along4[1], along6, 20);
      long i2 = i ^ k1;
      long j2 = j ^ l1;
      long k2 = i2 ^ along3[2];
      long l2 = j2 ^ along4[2];
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, i2, j2, along6, 22);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, k2, l2, along6, 24);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, i, j, along6, 10);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, k, l, along6, 12);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, i1, j1, along6, 14);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along5, k1, l1, along6, 16);
      along2[0] = along6[0];
      along2[9] = along6[9];
      long i3;
      long j3;
      long k3 = (j3 = (i3 = along6[0] ^ along6[1]) ^ along6[2]) ^ along6[10];
      along2[1] = k3;
      long l3 = along6[3] ^ along6[4];
      long i4 = along6[11] ^ along6[12];
      long j4 = l3 ^ i4;
      long k4 = j3 ^ j4;
      along2[2] = k4;
      long l4 = i3 ^ l3;
      long i5 = along6[5] ^ along6[6];
      long j5 = l4 ^ i5 ^ along6[8];
      long k5 = along6[13] ^ along6[14];
      long l5 = j5 ^ k5;
      long i6 = along6[18] ^ along6[22] ^ along6[24];
      long j6 = l5 ^ i6;
      along2[3] = j6;
      long k6;
      long l6 = (k6 = along6[7] ^ along6[8] ^ along6[9]) ^ along6[17];
      along2[8] = l6;
      long i7 = k6 ^ i5;
      long j7 = along6[15] ^ along6[16];
      long k7 = i7 ^ j7;
      along2[7] = k7;
      long l7 = k7 ^ k3;
      long i8 = along6[19] ^ along6[20];
      long j8 = along6[25] ^ along6[24];
      long k8 = along6[18] ^ along6[23];
      long l8;
      long i9 = (l8 = i8 ^ j8) ^ k8 ^ l7;
      along2[4] = i9;
      long j9 = k4 ^ l6;
      long k9 = l8 ^ j9;
      long l9 = along6[21] ^ along6[22];
      long i10 = k9 ^ l9;
      along2[5] = i10;
      long j10 = j5 ^ along6[0] ^ along6[9] ^ k5 ^ along6[21] ^ along6[23] ^ along6[25];
      along2[6] = j10;
      spr_u253E__u233C_/* $VF was: spr┾⌼ */(along2);
   }

   public static int spr_u2512__u233C_/* $VF was: spr┒⌼ */(long[] along) {
      return (int)(along[0] ^ along[4] >>> 15) & 1;
   }

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
      along2[4] = along[4] ^ along1[4];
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
      along2[8] = along[8] ^ along1[8];
   }

   public static void spr_u2531__u233C_/* $VF was: spr┱⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along3 = sprdih.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along2, along3, along2);
   }

   public static void spr_u25A8__u233B_/* $VF was: spr▨⌻ */(long[] along, long[] along1) {
      along1[0] = along[0] ^ 1L;
      along1[1] = along[1];
      along1[2] = along[2];
      along1[3] = along[3];
      along1[4] = along[4];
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
      long i2 = along[8];
      l ^= i2 << 37 ^ i2 << 42 ^ i2 << 44 ^ i2 << 49;
      i1 ^= i2 >>> 27 ^ i2 >>> 22 ^ i2 >>> 20 ^ i2 >>> 15;
      k ^= l1 << 37 ^ l1 << 42 ^ l1 << 44 ^ l1 << 49;
      l ^= l1 >>> 27 ^ l1 >>> 22 ^ l1 >>> 20 ^ l1 >>> 15;
      j ^= k1 << 37 ^ k1 << 42 ^ k1 << 44 ^ k1 << 49;
      k ^= k1 >>> 27 ^ k1 >>> 22 ^ k1 >>> 20 ^ k1 >>> 15;
      i ^= j1 << 37 ^ j1 << 42 ^ j1 << 44 ^ j1 << 49;
      j ^= j1 >>> 27 ^ j1 >>> 22 ^ j1 >>> 20 ^ j1 >>> 15;
      long j2 = i1 >>> 27;
      along1[0] = i ^ j2 ^ j2 << 5 ^ j2 << 7 ^ j2 << 12;
      along1[1] = j;
      along1[2] = k;
      along1[3] = l;
      along1[4] = i1 & 134217727L;
   }

   public static void spr_u2525__u233C_/* $VF was: spr┥⌼ */(long[] along, long[] along1) {
      long[] along2;
      long[] along3 = along2 = sprdih.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[0]);
      long j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[1]);
      long k = i & 4294967295L | j << 32;
      along2[0] = i >>> 32 | j & -4294967296L;
      i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[2]);
      j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[3]);
      long l = i & 4294967295L | j << 32;
      along3[1] = i >>> 32 | j & -4294967296L;
      long i1 = (i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[4])) & 4294967295L;
      along2[2] = i >>> 32;
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, spr_u201D_, along1);
      along1[0] ^= k;
      along1[1] ^= l;
      along1[2] ^= i1;
   }

   public static void spr_u2534__u233B_/* $VF was: spr┴⌻ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      long i1 = along[4];
      along1[0] = i & 144115188075855871L;
      along1[1] = (i >>> 57 ^ j << 7) & 144115188075855871L;
      along1[2] = (j >>> 50 ^ k << 14) & 144115188075855871L;
      along1[3] = (k >>> 43 ^ l << 21) & 144115188075855871L;
      along1[4] = l >>> 36 ^ i1 << 28;
   }

   public static void spr_u2022__u233C_/* $VF was: spr•⌼ */(long[] along, long[] along1) {
      if (sprdih.spr_u2580__u233A_/* $VF was: spr▀⌺ */(along)) {
         throw new IllegalStateException();
      }

      long[] along2 = sprdih.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along3 = sprdih.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 2, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 4, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 8, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along3, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along, along3);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 17, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along2, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 35, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 70, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along2, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 141, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along3, along1);
   }

   public static void spr_u25A4__u2327_/* $VF was: spr▤⌧ */(long[] along, long[] along1) {
      sprxlh.spr_u233C__u233A_/* $VF was: spr⌼⌺ */(along, 0, 4, along1, 0);
      along1[8] = sprxlh.spr_u25A1__u233A_/* $VF was: spr□⌺ */((int)along[4]);
   }

   public static long[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return sprvih.spr_u253C__u233A_/* $VF was: spr┼⌺ */(283, biginteger);
   }

   public static void spr_u2533__u233C_/* $VF was: spr┳⌼ */(long[] along, int i) {
      long j;
      long k = (j = along[i + 4]) >>> 27;
      along[i] ^= k ^ k << 5 ^ k << 7 ^ k << 12;
      along[i + 4] = j & 134217727L;
   }

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long[] along3;
      long[] along4 = along3 = sprdih.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along4, along2);
   }

   private static void spr_u06E9__u2327_(long[] along, long[] along1) {
      for (int i = 0; i < 5; i++) {
         along1[i] ^= along[i];
      }
   }
}
