package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprfhf {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 << 2 ^ 3;
      int k1 = 4 << 4 ^ 4 << 1;
      int l1 = 3 << 3 ^ 3 ^ 5;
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

   public static int spr_u258D__u2020_/* $VF was: spr▍† */(SecureRandom securerandom, int i) {
      if ((i & -i) == i) {
         return (int)((long)i * (securerandom.nextInt() >>> 1) >> 31);
      }

      int j;
      int k;
      do {
         k = (j = securerandom.nextInt() >>> 1) % i;
      } while (j - k + (i - 1) < 0);

      return k;
   }
}
