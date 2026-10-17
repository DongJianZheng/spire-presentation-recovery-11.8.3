package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprzid {
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(2L);
   public static final sprzid spr_u201D_ = new sprzid();
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(1L);

   public BigInteger spr_u215A__uFE3C_/* $VF was: spr⅚︼ */(sprzmd sprzmd, SecureRandom securerandom) {
      int i;
      if ((i = sprzmd.spr_u2535__uFE3C_/* $VF was: spr┵︼ */()) != 0) {
         int l = i >>> 2;

         BigInteger biginteger4;
         while (sprotb.spr_u2592__u203B_/* $VF was: spr▒※ */(biginteger4 = new BigInteger(i, securerandom).setBit(i - 1)) < l) {
         }

         return biginteger4;
      } else {
         BigInteger biginteger = spr_u203C_;
         int j;
         if ((j = sprzmd.spr_u21AE__u2042_/* $VF was: spr↮⁂ */()) != 0) {
            biginteger = spr_u2031_.shiftLeft(j - 1);
         }

         BigInteger biginteger1;
         if ((biginteger1 = sprzmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()) == null) {
            biginteger1 = sprzmd.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
         }

         BigInteger biginteger2;
         int k = (biginteger2 = biginteger1.subtract(spr_u203C_)).bitLength() >>> 2;

         BigInteger biginteger3;
         while (sprotb.spr_u2592__u203B_/* $VF was: spr▒※ */(biginteger3 = sprvpa.spr_u2109__u201D_/* $VF was: spr℉” */(biginteger, biginteger2, securerandom)) < k) {
         }

         return biginteger3;
      }
   }

   public BigInteger spr_u21AE__uFE3C_/* $VF was: spr↮︼ */(sprzmd sprzmd, BigInteger biginteger) {
      return sprzmd.spr_u2584__u2020_/* $VF was: spr▄† */().modPow(biginteger, sprzmd.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
   }
}
