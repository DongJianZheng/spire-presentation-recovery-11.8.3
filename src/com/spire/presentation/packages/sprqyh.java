package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprqyh {
   private static final long spr_u201D_ = 144115188075855871L;
   private static final long spr_u2031_ = 562949953421311L;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3;
      int l1 = 3 << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 3 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static void spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(long[] along, int i, long[] along1) {
      long[] along2 = sprthh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);

      while (--i > 0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
      }
   }

   public static void spr_u2525__u233C_/* $VF was: spr┥⌼ */(long[] along, long[] along1) {
      long i = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[0]);
      long j = sprxlh.spr_u3180__u2339_/* $VF was: sprㆀ⌹ */(along[1]);
      long k = i & 4294967295L | j << 32;
      long l = i >>> 32 | j & -4294967296L;
      along1[0] = k ^ l << 57 ^ l << 5;
      along1[1] = l >>> 7 ^ l >>> 59;
   }

   public static int spr_u2512__u233C_/* $VF was: spr┒⌼ */(long[] along) {
      return (int)along[0] & 1;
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

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along2 = sprthh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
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

   public static void spr_u224C__u233C_/* $VF was: spr≌⌼ */(long[] along, long[] along1, long[] along2) {
      long i = along[0];
      long j = along[1];
      j = (i >>> 57 ^ j << 7) & 144115188075855871L;
      i &= 144115188075855871L;
      long k = along1[0];
      long l = along1[1];
      l = (k >>> 57 ^ l << 7) & 144115188075855871L;
      k &= 144115188075855871L;
      long[] along3 = along2;
      long[] along5 = new long[6];
      boolean flag = true;
      long[] along4 = along5;
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along3, i, k, along4, 0);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along3, j, l, along4, 2);
      spr_u2520__u233C_/* $VF was: spr┠⌼ */(along3, i ^ j, k ^ l, along4, 4);
      long i1 = along4[1] ^ along4[2];
      long j1 = along4[0];
      long k1 = along4[3];
      long l1 = along5[4] ^ j1 ^ i1;
      long i2 = along4[5] ^ k1 ^ i1;
      along2[0] = j1 ^ l1 << 57;
      along2[1] = l1 >>> 7 ^ i2 << 50;
      along2[2] = i2 >>> 14 ^ k1 << 43;
      along2[3] = k1 >>> 21;
   }

   public static void spr_u258F__u233B_/* $VF was: spr▏⌻ */(long[] along, long[] along1) {
      long[] along2 = sprthh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      byte b1 = 1;
      sprthh.spr_u251E__u233A_/* $VF was: spr┞⌺ */(along, along1);

      for (byte b0 = 1; b1 < 113; b1 = b0) {
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         b0 += 2;
         spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
         spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         spr_u06E9__u2327_/* $VF was: spr۩⌧ */(along, along1);
      }
   }

   public static long[] spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return sprvih.spr_u253C__u233A_/* $VF was: spr┼⌺ */(113, biginteger);
   }

   public static void spr_u2531__u233C_/* $VF was: spr┱⌼ */(long[] along, long[] along1, long[] along2) {
      long[] along4 = new long[8];
      boolean flag = true;
      long[] along3 = along4;
      spr_u224C__u233C_/* $VF was: spr≌⌼ */(along, along1, along3);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along2, along3, along2);
   }

   public static void spr_u25A4__u2327_/* $VF was: spr▤⌧ */(long[] along, long[] along1) {
      sprxlh.spr_u233C__u233A_/* $VF was: spr⌼⌺ */(along, 0, 2, along1, 0);
   }

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
   }

   public static void spr_u2327__u2247_/* $VF was: spr⌧≇ */(long[] along, long[] along1) {
      long i = along[0];
      long j = along[1];
      long k = along[2];
      long l = along[3];
      j ^= l << 15 ^ l << 24;
      k ^= l >>> 49 ^ l >>> 40;
      i ^= k << 15 ^ k << 24;
      long j1;
      long i1 = (j1 = j ^ k >>> 49 ^ k >>> 40) >>> 49;
      along1[0] = i ^ i1 ^ i1 << 9;
      along1[1] = j1 & 562949953421311L;
   }

   public static void spr_u2516__u233C_/* $VF was: spr┖⌼ */(long[] along, long[] along1) {
      long[] along2 = sprthh.spr_u250C__u233A_/* $VF was: spr┌⌺ */();
      spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      spr_u2504__u233B_/* $VF was: spr┄⌻ */(along1, along2, along1);
   }

   public static void spr_u2504__u233B_/* $VF was: spr┄⌻ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
      along2[2] = along[2] ^ along1[2];
      along2[3] = along[3] ^ along1[3];
   }

   public static void spr_u252E__u233C_/* $VF was: spr┮⌼ */(long[] along, int i) {
      long j;
      long k = (j = along[i + 1]) >>> 49;
      along[i] ^= k ^ k << 9;
      along[i + 1] = j & 562949953421311L;
   }

   public static void spr_u2022__u233C_/* $VF was: spr•⌼ */(long[] along, long[] along1) {
      if (sprthh.spr_u2580__u233A_/* $VF was: spr▀⌺ */(along)) {
         throw new IllegalStateException();
      }

      long[] along2 = sprthh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
      long[] along3 = sprthh.spr_u2328__u233A_/* $VF was: spr⌨⌺ */();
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
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along3, 28, along2);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
      spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 56, along3);
      spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along3, along2, along3);
      spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along3, along1);
   }

   public static void spr_u25A8__u233B_/* $VF was: spr▨⌻ */(long[] along, long[] along1) {
      along1[0] = along[0] ^ 1L;
      along1[1] = along[1];
   }

   private static void spr_u06E9__u2327_(long[] along, long[] along1) {
      along1[0] ^= along[0];
      return;
   }
}
