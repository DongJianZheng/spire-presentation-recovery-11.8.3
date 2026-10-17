package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class spryqk {
   private sprkik spr_u2026_;
   private static BigInteger spr_u203C_ = BigInteger.valueOf(1L);
   private SecureRandom spr_u201D_;
   private static BigInteger spr_u2031_ = BigInteger.valueOf(0L);

   public BigInteger spr_u2588__uFE3B_/* $VF was: spr█︻ */() {
      if (this.spr_u2026_ == null) {
         throw new IllegalStateException(spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("!v(v4r2|43(|23/}/g/r*z5v\""));
      }

      BigInteger biginteger;
      int i = (biginteger = this.spr_u2026_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()).bitLength() - 1;

      BigInteger biginteger1;
      BigInteger biginteger2;
      BigInteger biginteger3;
      do {
         biginteger3 = biginteger1 = sprhdf.spr_u203B__u222D_/* $VF was: spr※∭ */(i, this.spr_u201D_);
         biginteger2 = biginteger3.gcd(biginteger);
      } while (biginteger3.equals(spr_u2031_) || biginteger1.equals(spr_u203C_) || !biginteger2.equals(spr_u203C_));

      return biginteger1;
   }

   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      spryqk spryqk;
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk = (sprbgk)sprbj;
         this.spr_u2026_ = (sprkik)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
         spryqk = this;
         this.spr_u201D_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         this.spr_u2026_ = (sprkik)sprbj;
         spryqk = this;
         this.spr_u201D_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      if (spryqk.spr_u2026_ instanceof sprkhk) {
         throw new IllegalArgumentException(sprpwp.spr_u2156__u201C_/* $VF was: spr⅖“ */("V*_*C.E CoC*@:X=T<\u0011\u001db\u000e\u0011?D-]&RoZ*H"));
      }
   }
}
