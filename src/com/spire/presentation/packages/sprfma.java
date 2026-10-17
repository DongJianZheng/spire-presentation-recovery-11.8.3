package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfma {
   public BigInteger spr_u203C_;
   public BigInteger spr_u201D_;
   public BigInteger spr_u2031_;

   public static sprfma spr_u250A__u2020_/* $VF was: spr┊† */(BigInteger biginteger, BigInteger biginteger1) {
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

      sprfma sprfma = new sprfma();
      sprfma.spr_u203C_ = biginteger3;
      sprfma.spr_u201D_ = biginteger5;
      sprfma.spr_u2031_ = biginteger;
      return sprfma;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 2 ^ 1;
      int k1 = (2 ^ 5) << 3 ^ 5;
      int l1 = 4 << 4 ^ 3 << 2 ^ 3;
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
}
