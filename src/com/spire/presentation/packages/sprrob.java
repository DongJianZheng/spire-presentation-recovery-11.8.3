package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprrob {
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprrob) {
         sprrob sprrob = (sprrob)object;
         return this.spr_u2031_.equals(sprrob.spr_u2031_) && this.spr_u201D_.equals(sprrob.spr_u201D_) && this.spr_u203C_.equals(sprrob.spr_u203C_);
      } else {
         return false;
      }
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() ^ this.spr_u201D_.hashCode() ^ this.spr_u203C_.hashCode();
   }

   public BigInteger spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2031_;
   }

   public sprrob(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this.spr_u201D_ = biginteger;
      this.spr_u203C_ = biginteger1;
      this.spr_u2031_ = biginteger2;
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 5 << 1;
      int l1 = 2 << 3 ^ 2;
      int i2 = 5 << 3 ^ 2 ^ 5;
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
