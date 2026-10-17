package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprtvk {
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(2L);
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(1L);

   public static BigInteger[] spr_u250E__uFE3C_/* $VF was: spr┎︼ */(int i, int j, SecureRandom securerandom) {
      int k = i - 1;
      int l = i >>> 2;
      int i1 = k;

      while (true) {
         BigInteger biginteger;
         BigInteger biginteger1;
         while ((biginteger = (biginteger1 = sprhdf.spr_u2158__u222C_/* $VF was: spr⅘∬ */(i1, 2, securerandom)).shiftLeft(1).add(spr_u2031_)).isProbablePrime(j)) {
            if (j > 2 && !biginteger1.isProbablePrime(j - 2)) {
               i1 = k;
            } else {
               if (sprdvh.spr_u2592__u203B_/* $VF was: spr▒※ */(biginteger) >= l) {
                  BigInteger[] abiginteger = new BigInteger[2];
                  boolean flag = true;
                  abiginteger[0] = biginteger;
                  abiginteger[1] = biginteger1;
                  return abiginteger;
               }

               i1 = k;
            }
         }

         i1 = k;
      }
   }

   public static BigInteger spr_u2023__uFE3C_/* $VF was: spr‣︼ */(BigInteger biginteger, BigInteger biginteger1, SecureRandom securerandom) {
      BigInteger biginteger2 = biginteger.subtract(spr_u201D_);

      BigInteger biginteger3;
      while ((biginteger3 = sprhdf.spr_u2109__u201D_/* $VF was: spr℉” */(spr_u201D_, biginteger2, securerandom).modPow(spr_u201D_, biginteger)).equals(spr_u2031_)) {
      }

      return biginteger3;
   }
}
