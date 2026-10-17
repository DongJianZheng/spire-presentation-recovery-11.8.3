package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class spryek implements sprjp {
   public sprzvk spr_u201D_;
   public SecureRandom spr_u2031_;

   @Override
   public BigInteger[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      byte[] abyte1 = sproze.spr_u222D__u201D_/* $VF was: spr∭” */(abyte);
      BigInteger biginteger = new BigInteger(1, abyte1);
      spriyk spriyk = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */();

      BigInteger biginteger1;
      while (
         (biginteger1 = sprhdf.spr_u203B__u222D_/* $VF was: spr※∭ */(spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().bitLength(), this.spr_u2031_))
               .compareTo(spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */())
            >= 0
      ) {
      }

      BigInteger biginteger2 = spriyk.spr_u2026__u00A9_/* $VF was: spr…© */()
         .modPow(biginteger1, spriyk.spr_u2523__u2046_/* $VF was: spr┣⁆ */())
         .mod(spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
      BigInteger biginteger3 = biginteger1.multiply(biginteger)
         .add(((sprzrk)this.spr_u201D_).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().multiply(biginteger2))
         .mod(spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
      BigInteger[] abiginteger1 = new BigInteger[2];
      boolean flag = true;
      BigInteger[] abiginteger = abiginteger1;
      abiginteger[0] = biginteger2;
      abiginteger[1] = biginteger3;
      return abiginteger;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (i) {
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgkx;
            sprbgk sprbgkx__local43_20 = sprbgkx = (sprbgk)sprbj;
            this.spr_u2031_ = sprbgkx__local43_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u201D_ = (sprzrk)sprbgkx__local43_20.spr_u25D1_/* $VF was: spr◑ */();
         } else {
            this.spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            this.spr_u201D_ = (sprzrk)sprbj;
         }
      } else {
         this.spr_u201D_ = (sprmtk)sprbj;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprsmk.spr_u21A1__u2446_/* $VF was: spr↡⑆ */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";~/eO\u0005M\u0001"), this.spr_u201D_, (boolean)i));
   }

   @Override
   public BigInteger spr_u252D__u2013_/* $VF was: spr┭– */() {
      return this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
   }

   @Override
   public boolean spr_u252E_/* $VF was: spr┮ */(byte[] abyte, BigInteger biginteger, BigInteger biginteger1) {
      byte[] abyte1 = sproze.spr_u222D__u201D_/* $VF was: spr∭” */(abyte);
      BigInteger biginteger2 = new BigInteger(1, abyte1);
      spriyk spriyk = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */();
      BigInteger biginteger3;
      if ((biginteger3 = BigInteger.valueOf(0L)).compareTo(biginteger) >= 0 || spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().compareTo(biginteger) <= 0) {
         return false;
      } else if (biginteger3.compareTo(biginteger1) < 0 && spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().compareTo(biginteger1) > 0) {
         BigInteger biginteger4 = biginteger2.modPow(
            spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().subtract(new BigInteger(sprwmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F"))), spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()
         );
         BigInteger biginteger5 = biginteger1.multiply(biginteger4).mod(spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
         BigInteger biginteger6 = spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().subtract(biginteger).multiply(biginteger4).mod(spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
         biginteger5 = spriyk.spr_u2026__u00A9_/* $VF was: spr…© */().modPow(biginteger5, spriyk.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
         biginteger6 = ((sprmtk)this.spr_u201D_).spr_u3181_().modPow(biginteger6, spriyk.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
         return biginteger5.multiply(biginteger6).mod(spriyk.spr_u2523__u2046_/* $VF was: spr┣⁆ */()).mod(spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()).equals(biginteger);
      } else {
         return false;
      }
   }
}
