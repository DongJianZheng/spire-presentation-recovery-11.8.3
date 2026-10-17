package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class spruxk {
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(2L);

   public static BigInteger[] spr_u250E__uFE3C_/* $VF was: spr┎︼ */(int i, int j, SecureRandom securerandom) {
      int k = i - 1;

      BigInteger biginteger;
      BigInteger biginteger1;
      do {
         while (
            !(biginteger = (biginteger1 = sprhdf.spr_u2158__u222C_/* $VF was: spr⅘∬ */(k, 2, securerandom)).shiftLeft(1).add(sprkxk.spr_u2584__u2022_/* $VF was: spr▄• */()))
               .isProbablePrime(j)
         ) {
         }
      } while (j > 2 && !biginteger1.isProbablePrime(j));

      BigInteger[] abiginteger = new BigInteger[2];
      boolean flag = true;
      abiginteger[0] = biginteger;
      abiginteger[1] = biginteger1;
      return abiginteger;
   }

   public static BigInteger spr_u2121__uFE3C_/* $VF was: spr℡︼ */(BigInteger biginteger, SecureRandom securerandom) {
      BigInteger biginteger1 = biginteger.subtract(spr_u2031_);

      BigInteger biginteger2;
      while (
         (biginteger2 = sprhdf.spr_u2109__u201D_/* $VF was: spr℉” */(spr_u2031_, biginteger1, securerandom).modPow(spr_u2031_, biginteger)).equals(sprkxk.spr_u2584__u2022_/* $VF was: spr▄• */())
      ) {
      }

      return biginteger2;
   }
}
