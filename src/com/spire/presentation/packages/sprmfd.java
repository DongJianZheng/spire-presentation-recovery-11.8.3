package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprmfd {
   private static BigInteger spr_u2026_ = BigInteger.valueOf(0L);
   private SecureRandom spr_u203C_;
   private static BigInteger spr_u201D_ = BigInteger.valueOf(1L);
   private sprmtc spr_u2031_;

   public BigInteger spr_u2588__uFE3B_/* $VF was: spr█︻ */() {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(sprixz.spr_u2156__u201C_/* $VF was: spr⅖“ */("EuLuPqV\u007fP0L\u007fV0K~KdKqNyQuF"));
      }

      BigInteger biginteger;
      int i = (biginteger = this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()).bitLength() - 1;

      BigInteger biginteger1;
      BigInteger biginteger2;
      BigInteger biginteger3;
      do {
         biginteger3 = biginteger1 = new BigInteger(i, this.spr_u203C_);
         biginteger2 = biginteger3.gcd(biginteger);
      } while (biginteger3.equals(spr_u2026_) || biginteger1.equals(spr_u201D_) || !biginteger2.equals(spr_u201D_));

      return biginteger1;
   }

   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      sprmfd sprmfd;
      if (sprt instanceof spraed) {
         spraed spraed = (spraed)sprt;
         this.spr_u2031_ = (sprmtc)spraed.spr_u25D1_/* $VF was: spr◑ */();
         sprmfd = this;
         this.spr_u203C_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         this.spr_u2031_ = (sprmtc)sprt;
         sprmfd = this;
         this.spr_u203C_ = new SecureRandom();
      }

      if (sprmfd.spr_u2031_ instanceof sprisc) {
         throw new IllegalArgumentException(
            sprucaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0000Z\u0000F\u0004@\nFEF\u0000E\u0010]\u0017Q\u0016\u00147g$\u0014\u0015A\u0007X\fWE_\u0000M")
         );
      }
   }
}
