package com.spire.presentation.packages;

public class sprqbg {
   public static long spr_u250A__u2247_/* $VF was: spr┊≇ */(long i) {
      long j;
      long k = j = i ^ i << 1;
      return ((k ^ k << 2) & -8608480567731124088L) * 1229782938247303441L >>> 63;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 4;
      int k1 = 1 << 3;
      int l1 = (3 ^ 5) << 3;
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

   public static int spr_u250B__u224C_/* $VF was: spr┋≌ */(int i) {
      int j;
      int k = j = i | i >>> 1;
      return (
            k
               | k >>> 2
               | (k | k >>> 2) >>> 4
               | (k | k >>> 2 | (k | k >>> 2) >>> 4) >>> 8
               | (k | k >>> 2 | (k | k >>> 2) >>> 4 | (k | k >>> 2 | (k | k >>> 2) >>> 4) >>> 8) >>> 16
         )
         ^ (
               k
                  | k >>> 2
                  | (k | k >>> 2) >>> 4
                  | (k | k >>> 2 | (k | k >>> 2) >>> 4) >>> 8
                  | (k | k >>> 2 | (k | k >>> 2) >>> 4 | (k | k >>> 2 | (k | k >>> 2) >>> 4) >>> 8) >>> 16
            )
            >>> 1;
   }

   public static long spr_u251F__u224C_/* $VF was: spr┟≌ */(long i) {
      long j;
      return ((j = i | i << 32) >>> 32) + 4294967295L >>> 32;
   }

   public static long spr_u250F__u2247_/* $VF was: spr┏≇ */(int i) {
      return i != 0 ? (1L << i) - 1L : -1L;
   }

   public static long spr_u2326__u2247_/* $VF was: spr⌦≇ */(long i) {
      long j;
      return ((j = i | i << 32) >>> 32) - 1L >>> 63;
   }

   public static long spr_u2586__u224C_/* $VF was: spr▆≌ */(long i, long j) {
      return (i >>> 63 ^ j >>> 63) & (i >>> 63) - (j >>> 63) >>> 63 ^ (i >>> 63 ^ j >>> 63 ^ 1L) & (i & Long.MAX_VALUE) - (j & Long.MAX_VALUE) >>> 63;
   }
}
