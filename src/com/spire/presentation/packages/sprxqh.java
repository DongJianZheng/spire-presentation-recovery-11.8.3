package com.spire.presentation.packages;


import com.spire.presentation.packages.sprolh;
import com.spire.presentation.packages.sprvih;
import com.spire.presentation.packages.sprxlh;
import java.math.BigInteger;

public class sprxqh {
   private static final long[] spr_u201D_;
   private static final long spr_u2031_ = 576460752303423487L;

   public static void spr_u25A4__u2327_/* $VF was: spr▤⌧ */(long[] along, long[] along1) {
      sprxlh.spr_u233C__u233A_/* $VF was: spr⌼⌺ */(along, 0, 9, along1, 0);
   }

   public static void spr_u2518__u233B_/* $VF was: spr┘⌻ */(long[] along, int i) {
      long j;
      long k = (j = along[i + 8]) >>> 59;
      along[i] ^= k ^ k << 2 ^ k << 5 ^ k << 10;
      along[i + 8] = j & 576460752303423487L;
   }

   public static long[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return sprvih.spr_u253C__u233A_/* $VF was: spr┼⌺ */(571, biginteger);
   }

   public static long[] spr_u2536__u233C_/* $VF was: spr┶⌼ */(long[] along) {
      short short1 = 144;
      long[] along2 = new long[144 << 1];
      boolean flag = true;
      long[] along1 = along2;
      System.arraycopy(along, 0, along1, 9, 9);
      byte b0 = 0;

      int i;
      for (int j = i = 7; j > 0; j = i) {
         b0 += 18;
         sprvih.spr_u2042__u233B_/* $VF was: spr⁂⌻ */(9, along1, b0 >>> 1, 0L, along1, b0);
         spr_u2518__u233B_/* $VF was: spr┘⌻ */(along1, b0);
         i--;
         spr_u25D1__u233B_/* $VF was: spr◑⌻ */(along1, 9, along1, b0, along1, b0 + 9);
      }

      sprvih.spr_u252F__u233A_/* $VF was: spr┯⌺ */(short1, along1, 0, 4, 0L, along1, short1);
      return along1;
   }

   public static void spr_u2529__u233B_/* $VF was: spr┩⌻ */(long[] along, long[] along1, long[] along2) {
      long[] along3 = sprolh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u2532__u233C_/* $VF was: spr┲⌼ */(along, along1, along3);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along2, along3, along2);
   }

   static {
      long[] along = new long[9];
      boolean flag = true;
      along[0] = 3161836309350906777L;
      along[1] = -7642453882179322845L;
      along[2] = -3821226941089661423L;
      along[3] = 7312758566309945096L;
      along[4] = -556661012383879292L;
      along[5] = 8945041530681231562L;
      along[6] = -4750851271514160027L;
      along[7] = 6847946401097695794L;
      along[8] = 541669439031730457L;
      spr_u201D_ = along;
   }

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along2 = sprolh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
   }

   public static void spr_u224C__u233C_/* $VF was: spr≌⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along4 = new long[16];
      boolean flag = true;
      long[] along3 = along4;

      int i;
      for (int i3 = i = 0; i3 < 9; i3 = i) {
         spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[i], along1[i], along2, i++ << 1);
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
      long k2 = j2 ^ along2[14];
      along2[7] = k2 ^ j;
      j ^= along2[15];
      long l2 = k2 ^ along2[16];
      along2[8] = l2 ^ j;
      j ^= along2[17];
      long k = l2 ^ j;
      along2[9] = along2[0] ^ k;
      along2[10] = along2[1] ^ k;
      along2[11] = along2[2] ^ k;
      along2[12] = along2[3] ^ k;
      along2[13] = along2[4] ^ k;
      along2[14] = along2[5] ^ k;
      along2[15] = along2[6] ^ k;
      along2[16] = along2[7] ^ k;
      along2[17] = along2[8] ^ k;
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[0] ^ along[1], along1[0] ^ along1[1], along2, 1);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[0] ^ along[2], along1[0] ^ along1[2], along2, 2);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[0] ^ along[3], along1[0] ^ along1[3], along2, 3);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[1] ^ along[2], along1[1] ^ along1[2], along2, 3);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[0] ^ along[4], along1[0] ^ along1[4], along2, 4);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[1] ^ along[3], along1[1] ^ along1[3], along2, 4);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[0] ^ along[5], along1[0] ^ along1[5], along2, 5);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[1] ^ along[4], along1[1] ^ along1[4], along2, 5);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[2] ^ along[3], along1[2] ^ along1[3], along2, 5);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[0] ^ along[6], along1[0] ^ along1[6], along2, 6);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[1] ^ along[5], along1[1] ^ along1[5], along2, 6);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[2] ^ along[4], along1[2] ^ along1[4], along2, 6);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[0] ^ along[7], along1[0] ^ along1[7], along2, 7);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[1] ^ along[6], along1[1] ^ along1[6], along2, 7);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[2] ^ along[5], along1[2] ^ along1[5], along2, 7);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[3] ^ along[4], along1[3] ^ along1[4], along2, 7);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[0] ^ along[8], along1[0] ^ along1[8], along2, 8);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[1] ^ along[7], along1[1] ^ along1[7], along2, 8);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[2] ^ along[6], along1[2] ^ along1[6], along2, 8);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[3] ^ along[5], along1[3] ^ along1[5], along2, 8);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[1] ^ along[8], along1[1] ^ along1[8], along2, 9);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[2] ^ along[7], along1[2] ^ along1[7], along2, 9);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[3] ^ along[6], along1[3] ^ along1[6], along2, 9);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[4] ^ along[5], along1[4] ^ along1[5], along2, 9);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[2] ^ along[8], along1[2] ^ along1[8], along2, 10);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[3] ^ along[7], along1[3] ^ along1[7], along2, 10);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[4] ^ along[6], along1[4] ^ along1[6], along2, 10);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[3] ^ along[8], along1[3] ^ along1[8], along2, 11);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[4] ^ along[7], along1[4] ^ along1[7], along2, 11);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[5] ^ along[6], along1[5] ^ along1[6], along2, 11);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[4] ^ along[8], along1[4] ^ along1[8], along2, 12);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[5] ^ along[7], along1[5] ^ along1[7], along2, 12);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[5] ^ along[8], along1[5] ^ along1[8], along2, 13);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[6] ^ along[7], along1[6] ^ along1[7], along2, 13);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[6] ^ along[8], along1[6] ^ along1[8], along2, 14);
      spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[7] ^ along[8], along1[7] ^ along1[8], along2, 15);
   }

   public static void spr_u2531__u233C_/* $VF was: spr┱⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along3 = sprolh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along2, along3, along2);
   }

   public static void spr_u258F__u233B_/* $VF was: spr▏⌻ */(long[] along, long[] along1) {
      long[] along2 = sprolh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      byte b1 = 1;
      sprolh.spr_u251E__u233A_/* $VF was: spr┞⌺ */(along, along1);

      for (byte b0 = 1; b1 < 571; b1 = b0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         b0 += 2;
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         spr_u06E9__u2327_/* $VF was: spr۩⌧ */(along, along1);
      }
   }

   public static void spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(long[] along, int i, long[] along1) {
      long[] along2 = sprolh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);

      while (--i > 0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
      }
   }

   public static void spr_u2327__u2247_/* $VF was: spr⌧≇ */(long[] along, long[] along1) {
      long i = along[9];
      long j = along[17];
      i = i ^ j >>> 59 ^ j >>> 57 ^ j >>> 54 ^ j >>> 49;
      long k = along[8] ^ j << 5 ^ j << 7 ^ j << 10 ^ j << 15;

      int l;
      for (int l1 = l = 16; l1 >= 10; l1 = l) {
         j = along[l];
         along1[l - 8] = k ^ j >>> 59 ^ j >>> 57 ^ j >>> 54 ^ j >>> 49;
         long k1 = along[l - 9] ^ j << 5 ^ j << 7 ^ j << 10;
         l--;
         k = k1 ^ j << 15;
      }

      j = i;
      along1[1] = k ^ j >>> 59 ^ j >>> 57 ^ j >>> 54 ^ j >>> 49;
      k = along[0] ^ j << 5 ^ j << 7 ^ j << 10 ^ j << 15;
      long j1;
      long i1 = (j1 = along1[8]) >>> 59;
      along1[0] = k ^ i1 ^ i1 << 2 ^ i1 << 5 ^ i1 << 10;
      along1[8] = j1 & 576460752303423487L;
   }

   public static void spr_u2500__u233C_/* $VF was: spr─⌼ */(long[] along, long[] along1, long[] along2) {
      int i;
      for (int j = i = 0; j < 9; j = i) {
         int k = i;
         long l = along2[i] ^ along[i] ^ along1[i];
         i++;
         along2[k] = l;
      }
   }

   public static void spr_u25A8__u233B_/* $VF was: spr▨⌻ */(long[] along, long[] along1) {
      int j = 1;
      along1[0] = along[0] ^ 1L;

      for (int i = 1; j < 9; j = i) {
         int k = i;
         long l = along[i];
         i++;
         along1[k] = l;
      }
   }

   public static void spr_u2504__u233B_/* $VF was: spr┄⌻ */(long[] along, long[] along1, long[] along2) {
      int i;
      for (int j = i = 0; j < 18; j = i) {
         int k = i;
         long l = along[i] ^ along1[i];
         i++;
         along2[k] = l;
      }
   }

   public static void spr_u2516__u233C_/* $VF was: spr┖⌼ */(long[] along, long[] along1) {
      long[] along2 = sprolh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along1, along2, along1);
   }

   public static void spr_u2525__u233C_/* $VF was: spr┥⌼ */(long[] along, long[] along1) {
      long[] along2 = sprolh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along3 = sprolh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      int i = 0;

      int j;
      for (int j1 = j = 0; j1 < 4; j1 = j) {
         long k = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[i]);
         long l = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[++i]);
         i++;
         along2[j] = k & 4294967295L | l << 32;
         int k1 = j;
         long l1 = k >>> 32 | l & -4294967296L;
         j++;
         along3[k1] = l1;
      }

      long i1 = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[i]);
      along2[4] = i1 & 4294967295L;
      along3[4] = i1 >>> 32;
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, spr_u201D_, along1);
      spr_u258B__u2327_/* $VF was: spr▋⌧ */(along1, along2, along1);
   }

   public static void spr_u2551__u233B_/* $VF was: spr║⌻ */(long[] along, long[] along1, long[] along2) {
      long[] along3;
      long[] along4 = along3 = sprolh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u2532__u233C_/* $VF was: spr┲⌼ */(along, along1, along3);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along4, along2);
   }

   public static void spr_u2022__u233C_/* $VF was: spr•⌼ */(long[] along, long[] along1) {
      if (sprolh.spr_u2580__u233A_/* $VF was: spr▀⌺ */(along)) {
         throw new IllegalStateException();
      }

      long[] along2 = sprolh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along3 = sprolh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along4;
      long[] along5 = along4 = sprolh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along, along4);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along4, along2);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along2, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 2, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along4, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 5, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 5, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 15, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along4);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along5, 30, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 30, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 60, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 60, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 180, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 180, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along5, along1);
   }

   public static void spr_u2532__u233C_/* $VF was: spr┲⌼ */(long[] along, long[] along1, long[] along2) {
      byte b0 = 15;

      byte b1;
      for (byte b8 = b1 = 56; b8 >= 0; b8 = b1) {
         byte b2;
         for (byte b4 = b2 = 1; b4 < 9; b4 = b2) {
            int i;
            int j = (i = (int)(along[b2] >>> b1)) & b0;
            int k = i >>> 4 & b0;
            int i2 = 9 * j;
            int j2 = 9 * (k + 16);
            byte b9 = b2;
            b2 += 2;
            spr_u2523__u233B_/* $VF was: spr┣⌻ */(along1, i2, along1, j2, along2, b9 - 1);
         }

         b1 -= 8;
         sprvih.spr_u2247__u233A_/* $VF was: spr≇⌺ */(16, along2, 0, 8, 0L);
      }

      for (byte b5 = b1 = 56; b5 >= 0; b5 = b1) {
         byte b3;
         for (byte b6 = b3 = 0; b6 < 9; b6 = b3) {
            int l;
            int i1 = (l = (int)(along[b3] >>> b1)) & b0;
            int j1 = l >>> 4 & b0;
            int k1 = 9 * i1;
            int l1 = 9 * (j1 + 16);
            byte b7 = b3;
            b3 += 2;
            spr_u2523__u233B_/* $VF was: spr┣⌻ */(along1, k1, along1, l1, along2, b7);
         }

         if (b1 > 0) {
            sprvih.spr_u2247__u233A_/* $VF was: spr≇⌺ */(18, along2, 0, 8, 0L);
         }

         b1 -= 8;
      }
   }

   public static int spr_u2512__u233C_/* $VF was: spr┒⌼ */(long[] along) {
      return (int)(along[0] ^ along[8] >>> 49 ^ along[8] >>> 57) & 1;
   }

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      int i;
      for (int j = i = 0; j < 9; j = i) {
         int k = i;
         long l = along[i] ^ along1[i];
         i++;
         along2[k] = l;
      }
   }

   public static void spr_u222D__u2326_/* $VF was: spr∭⌦ */(long[] along, long i, long j, long[] along1, int k) {
      byte b2 = 2;
      along[1] = j;

      for (byte b0 = 2; b2 < 16; b2 = b0) {
         along[b0] = along[b0 >>> 1] << 1;
         int l2 = b0 + 1;
         long i3 = along[b0] ^ j;
         b0 += 2;
         along[l2] = i3;
      }

      int l1 = (int)i;
      long i1 = 0L;
      long j1 = along[l1 & 15] ^ along[l1 >>> 4 & 15] << 4;
      byte b1 = 56;

      do {
         l1 = (int)(i >>> b1);
         long l = along[l1 & 15] ^ along[l1 >>> 4 & 15] << 4;
         j1 ^= l << b1;
         int j2 = -b1;
         b1 -= 8;
         i1 ^= l >>> j2;
      } while (b1 > 0);

      int k1;
      for (int i2 = k1 = 0; i2 < 7; i2 = k1) {
         i = (i & -72340172838076674L) >>> 1;
         long k2 = j << k1 >> 63;
         k1++;
         i1 ^= i & k2;
      }

      along1[k] ^= j1;
      along1[k + 1] = along1[k + 1] ^ i1;
   }

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long[] along3;
      long[] along4 = along3 = sprolh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along4, along2);
   }

   private static /* synthetic */ void spr_u2523__u233B_(long[] arg0, int arg1, long[] arg2, int arg3, long[] arg4, int arg5) {
        int n;
        int n2 = n = 0;
        while (n2 < 9) {
            int n3 = arg5 + n;
            long l = arg4[n3] ^ (arg0[arg1 + n] ^ arg2[arg3 + n]);
            arg4[n3] = l;
            n2 = ++n;
        }
    }
   private static void spr_u06E9__u2327_(long[] along, long[] along1) {
      for (int i = 0; i < 9; i++) {
         along1[i] ^= along[i];
      }
   }

   private static void spr_u25D1__u233B_(long[] arg0, int arg1, long[] arg2, int arg3, long[] arg4, int arg5) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 9) {
            return;
         } else {
            int recoveredValue4 = (arg5 + recoveredValue1);
            int recoveredValue5 = (arg1 + recoveredValue1);
            long recoveredValue6 = arg0[recoveredValue5];
            int recoveredValue7 = (arg3 + recoveredValue1);
            long recoveredValue8 = arg2[recoveredValue7];
            long recoveredValue9 = (recoveredValue6 ^ recoveredValue8);
            int recoveredValue10 = recoveredValue1 + (1);
            arg4[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue1 = recoveredValue11;
            recoveredValue2 = recoveredValue12;
            continue looprecoveredValue3;
         }
      }
   }
}
