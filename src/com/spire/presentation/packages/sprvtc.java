package com.spire.presentation.packages;


import com.spire.presentation.packages.spraed;
import com.spire.presentation.packages.sprcld;
import com.spire.presentation.packages.sprlnd;
import com.spire.presentation.packages.sprmed;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruj;
import com.spire.presentation.packages.spruld;
import com.spire.presentation.packages.sprvf;
import com.spire.presentation.packages.spryzc;
import java.math.BigInteger;
import java.security.SecureRandom;

public class sprvtc implements spruj {
   private final sprvf spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprmed spr_u2031_;

   public SecureRandom spr_u2539__uFE34_/* $VF was: spr┹︴ */(boolean i, SecureRandom securerandom) {
      if (!i) {
         return null;
      } else {
         return securerandom != null ? securerandom : new SecureRandom();
      }
   }

   @Override
   public BigInteger[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      sprcld sprcld;
      BigInteger biginteger = this.spr_u2541__uFE3B_/* $VF was: spr╁︻ */((sprcld = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()).spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), abyte);
      sprvtc sprvtc;
      if (this.spr_u203C_.spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */()) {
         this.spr_u203C_.spr_u2532__uFEFF__u2014_/* $VF was: spr┲﻿— */(sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), ((sprlnd)this.spr_u2031_).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), abyte);
         sprvtc = this;
      } else {
         sprvtc = this;
         this.spr_u203C_.spr_u2556__uFEFF__u2014_/* $VF was: spr╖﻿— */(sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), this.spr_u201D_);
      }

      BigInteger biginteger1 = sprvtc.spr_u203C_.spr_u2556_/* $VF was: spr╖ */();
      BigInteger biginteger2 = sprcld.spr_u2584__u2020_/* $VF was: spr▄† */()
         .modPow(biginteger1, sprcld.spr_u2523__u2046_/* $VF was: spr┣⁆ */())
         .mod(sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
      BigInteger biginteger3 = biginteger1.modInverse(sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */())
         .multiply(biginteger.add(((sprlnd)this.spr_u2031_).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().multiply(biginteger2)))
         .mod(sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
      BigInteger[] abiginteger1 = new BigInteger[2];
      boolean flag = true;
      BigInteger[] abiginteger = abiginteger1;
      abiginteger[0] = biginteger2;
      abiginteger[1] = biginteger3;
      return abiginteger;
   }

   public sprvtc(sprvf sprvf) {
      this.spr_u203C_ = sprvf;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      SecureRandom securerandom = null;
      sprvtc sprvtc;
      if (i) {
         if (sprt instanceof spraed) {
            spraed spraed = (spraed)sprt;
            this.spr_u2031_ = (sprlnd)spraed.spr_u25D1_/* $VF was: spr◑ */();
            securerandom = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            sprvtc = this;
         } else {
            this.spr_u2031_ = (sprlnd)sprt;
            sprvtc = this;
         }
      } else {
         this.spr_u2031_ = (spruld)sprt;
         sprvtc = this;
      }

      boolean flag;
      SecureRandom securerandom1;
      if (i && !this.spr_u203C_.spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */()) {
         flag = true;
         securerandom1 = securerandom;
      } else {
         flag = false;
         securerandom1 = securerandom;
      }

      sprvtc.spr_u201D_ = this.spr_u2539__uFE34_/* $VF was: spr┹︴ */(flag, securerandom1);
   }

   public sprvtc() {
      this.spr_u203C_ = new spryzc();
   }

   @Override
   public boolean spr_u252E_/* $VF was: spr┮ */(byte[] abyte, BigInteger biginteger, BigInteger biginteger1) {
      sprcld sprcld;
      BigInteger biginteger2 = this.spr_u2541__uFE3B_/* $VF was: spr╁︻ */((sprcld = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()).spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), abyte);
      BigInteger biginteger3;
      if ((biginteger3 = BigInteger.valueOf(0L)).compareTo(biginteger) >= 0 || sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().compareTo(biginteger) <= 0) {
         return false;
      } else if (biginteger3.compareTo(biginteger1) < 0 && sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().compareTo(biginteger1) > 0) {
         BigInteger biginteger4 = biginteger1.modInverse(sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
         BigInteger biginteger5 = biginteger2.multiply(biginteger4).mod(sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
         BigInteger biginteger6 = biginteger.multiply(biginteger4).mod(sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
         biginteger5 = sprcld.spr_u2584__u2020_/* $VF was: spr▄† */().modPow(biginteger5, sprcld.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
         biginteger6 = ((spruld)this.spr_u2031_).spr_u3181_().modPow(biginteger6, sprcld.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
         return biginteger5.multiply(biginteger6).mod(sprcld.spr_u2523__u2046_/* $VF was: spr┣⁆ */()).mod(sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()).equals(biginteger);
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
}
