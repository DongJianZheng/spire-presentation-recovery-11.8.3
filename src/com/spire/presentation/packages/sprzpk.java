package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbgk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprgw;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sprhsk;
import com.spire.presentation.packages.sprjp;
import com.spire.presentation.packages.sprmqk;
import com.spire.presentation.packages.sprsmk;
import com.spire.presentation.packages.sprusk;
import com.spire.presentation.packages.sprxlk;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.sprytk;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sprzpk implements sprjp {
   private SecureRandom spr_u203C_;
   private sprhsk spr_u201D_;
   private final sprgw spr_u2031_;

   public sprzpk(sprgw sprgw) {
      this.spr_u2031_ = sprgw;
   }

   public sprzpk() {
      this.spr_u2031_ = new sprxlk();
   }

   @Override
   public BigInteger[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      sprmqk sprmqk;
      BigInteger biginteger;
      BigInteger biginteger1 = this.spr_u2541__uFE3B_/* $VF was: spr╁︻ */(biginteger = (sprmqk = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */()).spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), abyte);
      BigInteger biginteger2 = ((sprusk)this.spr_u201D_).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      sprzpk sprzpk;
      if (this.spr_u2031_.spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */()) {
         sprzpk = this;
         this.spr_u2031_.spr_u2532__uFEFF__u2014_/* $VF was: spr┲﻿— */(biginteger, biginteger2, abyte);
      } else {
         sprzpk = this;
         this.spr_u2031_.spr_u2556__uFEFF__u2014_/* $VF was: spr╖﻿— */(biginteger, this.spr_u203C_);
      }

      BigInteger biginteger3 = sprzpk.spr_u2031_.spr_u2556_/* $VF was: spr╖ */();
      BigInteger biginteger4 = sprmqk.spr_u2584__u2020_/* $VF was: spr▄† */()
         .modPow(biginteger3.add(this.spr_u2595__u2444_/* $VF was: spr▕⑄ */(biginteger, this.spr_u203C_)), sprmqk.spr_u2523__u2046_/* $VF was: spr┣⁆ */())
         .mod(biginteger);
      BigInteger biginteger5 = sprhdf.spr_u2502__u222C_/* $VF was: spr│∬ */(biginteger, biginteger3)
         .multiply(biginteger1.add(biginteger2.multiply(biginteger4)))
         .mod(biginteger);
      BigInteger[] abiginteger = new BigInteger[2];
      boolean flag = true;
      abiginteger[0] = biginteger4;
      abiginteger[1] = biginteger5;
      return abiginteger;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      SecureRandom securerandom = null;
      if (i) {
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgk = (sprbgk)sprbj;
            this.spr_u201D_ = (sprusk)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
            securerandom = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         } else {
            this.spr_u201D_ = (sprusk)sprbj;
         }
      } else {
         this.spr_u201D_ = (sprytk)sprbj;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprsmk.spr_u2550__u2444_/* $VF was: spr═⑄ */("DSA", this.spr_u201D_, (boolean)i));
      boolean flag;
      SecureRandom securerandom1;
      if (i && !this.spr_u2031_.spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */()) {
         flag = true;
         securerandom1 = securerandom;
      } else {
         flag = false;
         securerandom1 = securerandom;
      }

      this.spr_u203C_ = this.spr_u2539__uFE34_/* $VF was: spr┹︴ */(flag, securerandom1);
   }

   @Override
   public BigInteger spr_u252D__u2013_/* $VF was: spr┭– */() {
      return this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
   }

   public SecureRandom spr_u2539__uFE34_/* $VF was: spr┹︴ */(boolean i, SecureRandom securerandom) {
      return i ? sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom) : null;
   }

   @Override
   public boolean spr_u252E_/* $VF was: spr┮ */(byte[] abyte, BigInteger biginteger, BigInteger biginteger1) {
      sprmqk sprmqk;
      BigInteger biginteger2;
      BigInteger biginteger3 = this.spr_u2541__uFE3B_/* $VF was: spr╁︻ */(biginteger2 = (sprmqk = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */()).spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), abyte);
      BigInteger biginteger4;
      if ((biginteger4 = BigInteger.valueOf(0L)).compareTo(biginteger) >= 0 || biginteger2.compareTo(biginteger) <= 0) {
         return false;
      } else if (biginteger4.compareTo(biginteger1) < 0 && biginteger2.compareTo(biginteger1) > 0) {
         BigInteger biginteger5 = sprhdf.spr_u2026__u222C_/* $VF was: spr…∬ */(biginteger2, biginteger1);
         BigInteger biginteger6 = biginteger3.multiply(biginteger5).mod(biginteger2);
         BigInteger biginteger7 = biginteger.multiply(biginteger5).mod(biginteger2);
         BigInteger biginteger8 = sprmqk.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
         biginteger6 = sprmqk.spr_u2584__u2020_/* $VF was: spr▄† */().modPow(biginteger6, biginteger8);
         biginteger7 = ((sprytk)this.spr_u201D_).spr_u3181_().modPow(biginteger7, biginteger8);
         return biginteger6.multiply(biginteger7).mod(biginteger8).mod(biginteger2).equals(biginteger);
      } else {
         return false;
      }
   }

   private /* synthetic */ BigInteger spr_u2541__uFE3B_(BigInteger arg0, byte[] arg1) {
        if (arg0.bitLength() >= arg1.length * 8) {
            return new BigInteger(1, arg1);
        }
        byte[] byArray = new byte[arg0.bitLength() / 8];
        System.arraycopy(arg1, 0, byArray, 0, byArray.length);
        return new BigInteger(1, byArray);
    }

   private java.math.BigInteger spr_u2595__u2444_(java.math.BigInteger arg0, java.security.SecureRandom arg1) {
      java.security.SecureRandom recoveredValue0 = com.spire.presentation.packages.sprybl.spr_u2554__u244A_((java.security.SecureRandom)(arg1));
      java.math.BigInteger recoveredValue1 = com.spire.presentation.packages.sprhdf.spr_u203B__u222D_((int)(7), (java.security.SecureRandom)(recoveredValue0));
      java.math.BigInteger recoveredValue2 = java.math.BigInteger.valueOf((long)(128L));
      java.math.BigInteger recoveredValue3 = ((java.math.BigInteger)(recoveredValue1)).add((java.math.BigInteger)(recoveredValue2));
      java.math.BigInteger recoveredValue4 = ((java.math.BigInteger)(recoveredValue3)).multiply((java.math.BigInteger)(arg0));
      return recoveredValue4;
   }
}
