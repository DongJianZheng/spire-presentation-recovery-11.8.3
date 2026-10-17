package com.spire.presentation.packages;

public class sprdsk {
   public static final int spr_u2031_ = 2;

   public static boolean spr_u2516__u2447_/* $VF was: spr┖⑇ */(long[] along, long[] along1) {
      long i = 0L;
      return ((i = 0L | along[0] ^ along1[0]) | along[1] ^ along1[1]) == 0L;
   }

   public static void spr_u2046__u2326_/* $VF was: spr⁆⌦ */(long[] along, long[] along1) {
      along1[0] = along[0];
      along1[1] = along[1];
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 2 ^ 3;
      int k1 = (3 ^ 5) << 4 ^ 5;
      int l1 = 4 << 4 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static void spr_u215E__u2446_/* $VF was: spr⅞⑆ */(long[] along) {
      along[0] = 0L;
      along[1] = 0L;
   }

   public static void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      along2[0] = along[0] ^ along1[0];
      along2[1] = along[1] ^ along1[1];
   }

   public static void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long i = along[0];
      long j = along[1];
      long k = along1[0];
      long l = along1[1];
      long i1 = 0L;
      long j1 = 0L;
      long k1 = 0L;

      int l1;
      for (int i3 = l1 = 0; i3 < 64; i3 = l1) {
         long i2 = -(i & 1L);
         i >>>= 1;
         i1 ^= k & i2;
         j1 ^= l & i2;
         long j2 = -(j & 1L);
         j >>>= 1;
         j1 ^= k & j2;
         k1 ^= l & j2;
         long k2 = l >> 63;
         l = l << 1 | k >>> 63;
         long l2 = k << 1;
         l1++;
         k = l2 ^ k2 & 135L;
      }

      i1 ^= k1 ^ k1 << 1 ^ k1 << 2 ^ k1 << 7;
      j1 ^= k1 >>> 63 ^ k1 >>> 62 ^ k1 >>> 57;
      along2[0] = i1;
      along2[1] = j1;
   }

   public static void spr_u2582__u2447_/* $VF was: spr▂⑇ */(long[] along, long[] along1) {
      long i = along[0];
      long j;
      long k = (j = along[1]) >>> 56;
      along1[0] = i << 8 ^ k ^ k << 1 ^ k << 2 ^ k << 7;
      along1[1] = j << 8 | i >>> 56;
   }

   public static void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along3 = new long[4];
      boolean flag = true;
      long[] along2 = along3;
      sprxlh.spr_uFE34__u233B_/* $VF was: spr︴⌻ */(along[0], along2, 0);
      sprxlh.spr_uFE34__u233B_/* $VF was: spr︴⌻ */(along[1], along2, 2);
      long i = along2[0];
      long j = along2[1];
      long k = along2[2];
      long l = along2[3];
      j ^= l ^ l << 1 ^ l << 2 ^ l << 7;
      k ^= l >>> 63 ^ l >>> 62 ^ l >>> 57;
      i ^= k ^ k << 1 ^ k << 2 ^ k << 7;
      j ^= k >>> 63 ^ k >>> 62 ^ k >>> 57;
      along1[0] = i;
      along1[1] = j;
   }

   public static void spr_u258B__u2447_/* $VF was: spr▋⑇ */(long[] along) {
      along[0] = 2L;
      along[1] = 0L;
   }

   public static void spr_u257F__u2447_/* $VF was: spr╿⑇ */(long[] along) {
      along[0] = 1L;
      along[1] = 0L;
   }

   public static void spr_u2042__u2449_/* $VF was: spr⁂⑉ */(long[] along, long[] along1) {
      long i = along[0];
      long j;
      long k = (j = along[1]) >> 63;
      along1[0] = i << 1 ^ k & 135L;
      along1[1] = j << 1 | i >>> 63;
   }
}
