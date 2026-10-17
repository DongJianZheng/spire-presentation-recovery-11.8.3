package com.spire.presentation.packages;

public final class sprqvca {
   private static final int spr_u201D_ = 5552;
   private static final long spr_u2031_ = 65521L;

   public static long spr_u222C__u2505_/* $VF was: spr∬┅ */(long i, byte[] abyte, int j, int k) {
      if (abyte == null) {
         return 1L;
      }

      long l = i & 65535L;
      long i1 = i >>> 16;

      for (int k1 = k; k1 > 0; k1 = k) {
         int j1 = 3800;
         if (3800 > k) {
            j1 = k;
         }

         k -= j1;

         while (--j1 >= 0) {
            int l1 = abyte[j] & 255;
            j++;
            l += l1;
            i1 += l;
         }

         l %= 65521L;
         i1 %= 65521L;
      }

      return i1 << 16 | l;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (2 ^ 5) << 1;
      int k1 = 4 << 4 ^ 3 << 2 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 5;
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
}
