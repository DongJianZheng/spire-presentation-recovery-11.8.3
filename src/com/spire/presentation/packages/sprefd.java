package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprefd {
   private final String spr_u201D_;
   private final BigInteger spr_u2031_;

   public sprefd(String s, BigInteger biginteger) {
      this.spr_u201D_ = s;
      this.spr_u2031_ = biginteger;
   }

   public BigInteger spr_u2339__u06E9_/* $VF was: spr⌹۩ */() {
      return this.spr_u2031_;
   }

   public String spr_u2042__u21A1_/* $VF was: spr⁂↡ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 2;
      int l1 = 4 << 4 ^ 5;
      int i2 = 4 << 3 ^ 3 ^ 5;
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
}
