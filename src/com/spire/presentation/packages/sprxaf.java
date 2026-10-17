package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprxaf {
   public BigInteger spr_u203C_;
   public BigInteger spr_u201D_;
   public BigInteger spr_u2031_;

   public static sprxaf spr_u250A__u2020_/* $VF was: spr┊† */(BigInteger biginteger, BigInteger biginteger1) {
      BigInteger biginteger2 = BigInteger.ZERO;
      BigInteger biginteger3 = BigInteger.ONE;
      BigInteger biginteger4 = BigInteger.ONE;
      BigInteger biginteger5 = BigInteger.ZERO;

      for (BigInteger biginteger8 = biginteger1; !biginteger8.equals(BigInteger.ZERO); biginteger8 = biginteger1) {
         BigInteger[] abiginteger;
         BigInteger biginteger6 = (abiginteger = biginteger.divideAndRemainder(biginteger1))[0];
         biginteger = biginteger1;
         biginteger1 = abiginteger[1];
         BigInteger biginteger7 = biginteger2;
         biginteger2 = biginteger3.subtract(biginteger6.multiply(biginteger2));
         biginteger3 = biginteger7;
         biginteger7 = biginteger4;
         biginteger4 = biginteger5.subtract(biginteger6.multiply(biginteger4));
         biginteger5 = biginteger7;
      }

      sprxaf sprxaf = new sprxaf();
      sprxaf.spr_u201D_ = biginteger3;
      sprxaf.spr_u2031_ = biginteger5;
      sprxaf.spr_u203C_ = biginteger;
      return sprxaf;
   }
}
