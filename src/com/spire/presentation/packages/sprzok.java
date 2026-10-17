package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprzok {
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public BigInteger spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u2031_;
   }

   public sprzok(BigInteger biginteger, BigInteger biginteger1) {
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = biginteger1;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 1;
      int k1 = 2 << 3 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 1;

      while (i1 >= 0) {
         j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }
}
