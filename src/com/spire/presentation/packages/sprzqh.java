package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.spec.KeySpec;

public class sprzqh implements KeySpec {
   private BigInteger spr_u2026_;
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public BigInteger spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2031_;
   }

   public sprzqh(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3) {
      this.spr_u203C_ = biginteger;
      this.spr_u201D_ = biginteger1;
      this.spr_u2026_ = biginteger2;
      this.spr_u2031_ = biginteger3;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 4 ^ 3 << 2 ^ 1;
      int k1 = 5 << 3 ^ 4;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 4;

      while (i1 >= 0) {
         int j1 = i;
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

   public BigInteger spr_u3181_() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2026_;
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_;
   }
}
