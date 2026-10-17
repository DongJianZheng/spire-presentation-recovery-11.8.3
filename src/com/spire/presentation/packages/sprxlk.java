package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprxlk implements sprgw {
   private BigInteger spr_u203C_;
   private SecureRandom spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(0L);

   @Override
   public BigInteger spr_u2556_/* $VF was: spr╖ */() {
      int i = this.spr_u203C_.bitLength();

      BigInteger biginteger;
      do {
         while ((biginteger = sprhdf.spr_u203B__u222D_/* $VF was: spr※∭ */(i, this.spr_u201D_)).equals(spr_u2031_)) {
         }
      } while (biginteger.compareTo(this.spr_u203C_) >= 0);

      return biginteger;
   }

   @Override
   public void spr_u2556__uFEFF__u2014_/* $VF was: spr╖﻿— */(BigInteger biginteger, SecureRandom securerandom) {
      this.spr_u203C_ = biginteger;
      this.spr_u201D_ = securerandom;
   }

   @Override
   public void spr_u2532__uFEFF__u2014_/* $VF was: spr┲﻿— */(BigInteger biginteger, BigInteger biginteger1, byte[] abyte) {
      throw new IllegalStateException(sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("pZZX^^VEQ\nQEK\nL_OZPXKO["));
   }

   @Override
   public boolean spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */() {
      return false;
   }
}
