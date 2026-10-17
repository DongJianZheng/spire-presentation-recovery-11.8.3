package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprccb {
   private SecureRandom spr_u201D_;
   private int spr_u2031_;

   public SecureRandom spr_u257D__u2046_/* $VF was: spr╽⁆ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 4 ^ 2 ^ 5;
      int j1 = (3 ^ 5) << 4;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 5;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   public sprccb(SecureRandom securerandom, int i) {
      this.spr_u201D_ = securerandom;
      this.spr_u2031_ = i;
   }

   public int spr_u251B__u2046_/* $VF was: spr┛⁆ */() {
      return this.spr_u2031_;
   }
}
