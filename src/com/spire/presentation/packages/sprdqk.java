package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprdqk implements sprwn {
   private sprkik spr_u2026_;
   private BigInteger spr_u203C_;
   private sprdzk spr_u201D_ = new sprdzk();
   private boolean spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      sprvjk sprvjk;
      sprdqk sprdqk;
      if (sprbj instanceof sprbgk) {
         sprvjk = (sprvjk)((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
         sprdqk = this;
      } else {
         sprvjk = (sprvjk)sprbj;
         sprdqk = this;
      }

      sprdqk.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprvjk.spr_u2157_/* $VF was: spr⅗ */());
      this.spr_u2031_ = (boolean)i;
      this.spr_u2026_ = sprvjk.spr_u2157_/* $VF was: spr⅗ */();
      this.spr_u203C_ = sprvjk.spr_u3004__uFE34_/* $VF was: spr〄︴ */();
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */();
   }

   @Override
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) {
      BigInteger biginteger = this.spr_u201D_.spr_u2592__uFE3B_/* $VF was: spr▒︻ */(abyte, i, j);
      sprdqk sprdqk;
      if (this.spr_u2031_) {
         sprdqk = this;
         biginteger = this.spr_u250F__uFE3C_/* $VF was: spr┏︼ */(biginteger);
      } else {
         sprdqk = this;
         biginteger = this.spr_u25D0__uFE3B_/* $VF was: spr◐︻ */(biginteger);
      }

      return sprdqk.spr_u201D_.spr_u322E__u20DE__uFE3C_/* $VF was: spr㈮⃞︼ */(biginteger);
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u201D_.spr_u2502_/* $VF was: spr│ */();
   }

   private java.math.BigInteger spr_u250F__uFE3C_(java.math.BigInteger arg0) {
      java.math.BigInteger recoveredValue0 = this.spr_u203C_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprkik recoveredValue2 = this.spr_u2026_;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprkik)(recoveredValue2)).spr_u2555__uFE3B_();
      com.spire.presentation.packages.sprkik recoveredValue4 = this.spr_u2026_;
      java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprkik)(recoveredValue4)).spr_u2542__uFE3B_();
      java.math.BigInteger recoveredValue6 = ((java.math.BigInteger)(recoveredValue1)).modPow((java.math.BigInteger)(recoveredValue3), (java.math.BigInteger)(recoveredValue5));
      java.math.BigInteger recoveredValue7 = ((java.math.BigInteger)(arg0)).multiply((java.math.BigInteger)(recoveredValue6));
      java.math.BigInteger recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprkik recoveredValue9 = this.spr_u2026_;
      java.math.BigInteger recoveredValue10 = ((com.spire.presentation.packages.sprkik)(recoveredValue9)).spr_u2542__uFE3B_();
      java.math.BigInteger recoveredValue11 = ((java.math.BigInteger)(recoveredValue7)).mod((java.math.BigInteger)(recoveredValue10));
      java.math.BigInteger recoveredValue12 = recoveredValue11;
      return recoveredValue11;
   }

   private java.math.BigInteger spr_u25D0__uFE3B_(java.math.BigInteger arg0) {
      com.spire.presentation.packages.sprkik recoveredValue0 = this.spr_u2026_;
      java.math.BigInteger recoveredValue1 = ((com.spire.presentation.packages.sprkik)(recoveredValue0)).spr_u2542__uFE3B_();
      java.math.BigInteger recoveredValue2 = recoveredValue1;
      java.math.BigInteger recoveredValue3 = arg0;
      java.math.BigInteger recoveredValue4 = this.spr_u203C_;
      java.math.BigInteger recoveredValue5 = com.spire.presentation.packages.sprhdf.spr_u2502__u222C_((java.math.BigInteger)(recoveredValue2), (java.math.BigInteger)(recoveredValue4));
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      java.math.BigInteger recoveredValue7 = ((java.math.BigInteger)(recoveredValue3)).multiply((java.math.BigInteger)(recoveredValue6));
      java.math.BigInteger recoveredValue8 = recoveredValue7;
      java.math.BigInteger recoveredValue9 = ((java.math.BigInteger)(recoveredValue7)).mod((java.math.BigInteger)(recoveredValue2));
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      return recoveredValue9;
   }
}
