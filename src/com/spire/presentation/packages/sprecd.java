package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprecd implements spruj {
   public SecureRandom spr_u201D_;
   public sprsgd spr_u2031_;

   @Override
   public boolean spr_u252E_/* $VF was: spr┮ */(byte[] abyte, BigInteger biginteger, BigInteger biginteger1) {
      byte[] abyte2 = new byte[abyte.length];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int i;
      for (int j = i = 0; j != abyte1.length; j = i) {
         int k = i;
         b0 = abyte[abyte1.length - 1 - i];
         i++;
         abyte1[k] = b0;
      }

      BigInteger biginteger6 = new BigInteger(1, abyte1);
      sprcfd sprcfd = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */();
      BigInteger biginteger2;
      if ((biginteger2 = BigInteger.valueOf(0L)).compareTo(biginteger) >= 0 || sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().compareTo(biginteger) <= 0) {
         return false;
      } else if (biginteger2.compareTo(biginteger1) < 0 && sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().compareTo(biginteger1) > 0) {
         BigInteger biginteger3 = biginteger6.modPow(
            sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().subtract(new BigInteger(sprtmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("x"))), sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()
         );
         BigInteger biginteger4 = biginteger1.multiply(biginteger3).mod(sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
         BigInteger biginteger5 = sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().subtract(biginteger).multiply(biginteger3).mod(sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
         biginteger4 = sprcfd.spr_u2026__u00A9_/* $VF was: spr…© */().modPow(biginteger4, sprcfd.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
         biginteger5 = ((sprpcd)this.spr_u2031_).spr_u3181_().modPow(biginteger5, sprcfd.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
         return biginteger4.multiply(biginteger5).mod(sprcfd.spr_u2523__u2046_/* $VF was: spr┣⁆ */()).mod(sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()).equals(biginteger);
      } else {
         return false;
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (i) {
         if (sprt instanceof spraed) {
            spraed spraedx;
            spraed spraedx__local48_20 = spraedx = (spraed)sprt;
            this.spr_u201D_ = spraedx__local48_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2031_ = (sprshd)spraedx__local48_20.spr_u25D1_/* $VF was: spr◑ */();
         } else {
            this.spr_u201D_ = new SecureRandom();
            this.spr_u2031_ = (sprshd)sprt;
         }
      } else {
         this.spr_u2031_ = (sprpcd)sprt;
      }
   }

   @Override
   public BigInteger[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      byte[] abyte2 = new byte[abyte.length];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int i;
      for (int j = i = 0; j != abyte1.length; j = i) {
         int k = i;
         b0 = abyte[abyte1.length - 1 - i];
         i++;
         abyte1[k] = b0;
      }

      BigInteger biginteger3 = new BigInteger(1, abyte1);
      sprcfd sprcfd = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */();

      BigInteger biginteger;
      while ((biginteger = new BigInteger(sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().bitLength(), this.spr_u201D_)).compareTo(sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()) >= 0) {
      }

      BigInteger biginteger1 = sprcfd.spr_u2026__u00A9_/* $VF was: spr…© */()
         .modPow(biginteger, sprcfd.spr_u2523__u2046_/* $VF was: spr┣⁆ */())
         .mod(sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
      BigInteger biginteger2 = biginteger.multiply(biginteger3)
         .add(((sprshd)this.spr_u2031_).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().multiply(biginteger1))
         .mod(sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
      BigInteger[] abiginteger1 = new BigInteger[2];
      boolean flag = true;
      BigInteger[] abiginteger = abiginteger1;
      abiginteger[0] = biginteger1;
      abiginteger[1] = biginteger2;
      return abiginteger;
   }
}
