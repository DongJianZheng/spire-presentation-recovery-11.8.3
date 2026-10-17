package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class spryzc implements sprvf {
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(0L);
   private SecureRandom spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public boolean spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */() {
      return false;
   }

   @Override
   public void spr_u2532__uFEFF__u2014_/* $VF was: spr┲﻿— */(BigInteger biginteger, BigInteger biginteger1, byte[] abyte) {
      throw new IllegalStateException(sprtoba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u007f1}5{=`:/:` /'z$\u007f;} j0"));
   }

   @Override
   public void spr_u2556__uFEFF__u2014_/* $VF was: spr╖﻿— */(BigInteger biginteger, SecureRandom securerandom) {
      this.spr_u2031_ = biginteger;
      this.spr_u201D_ = securerandom;
   }

   @Override
   public BigInteger spr_u2556_/* $VF was: spr╖ */() {
      int i = this.spr_u2031_.bitLength();

      BigInteger biginteger;
      do {
         while ((biginteger = new BigInteger(i, this.spr_u201D_)).equals(spr_u203C_)) {
         }
      } while (biginteger.compareTo(this.spr_u2031_) >= 0);

      return biginteger;
   }
}
