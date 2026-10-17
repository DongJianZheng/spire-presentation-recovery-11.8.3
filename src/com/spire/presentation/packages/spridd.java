package com.spire.presentation.packages;

import java.math.BigInteger;

public class spridd implements sprh {
   private BigInteger spr_u2026_;
   private boolean spr_u203C_;
   private sprcjd spr_u201D_ = new sprcjd();
   private sprmtc spr_u2031_;

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u201D_.spr_u2502_/* $VF was: spr│ */();
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      sprajd sprajd;
      spridd spridd;
      if (sprt instanceof spraed) {
         sprajd = (sprajd)((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
         spridd = this;
      } else {
         sprajd = (sprajd)sprt;
         spridd = this;
      }

      spridd.spr_u201D_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprajd.spr_u2157_/* $VF was: spr⅗ */());
      this.spr_u203C_ = (boolean)i;
      this.spr_u2031_ = sprajd.spr_u2157_/* $VF was: spr⅗ */();
      this.spr_u2026_ = sprajd.spr_u3004__uFE34_/* $VF was: spr〄︴ */();
   }

   @Override
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) {
      BigInteger biginteger = this.spr_u201D_.spr_u2592__uFE3B_/* $VF was: spr▒︻ */(abyte, i, j);
      spridd spridd;
      if (this.spr_u203C_) {
         spridd = this;
         biginteger = this.spr_u250F__uFE3C_/* $VF was: spr┏︼ */(biginteger);
      } else {
         spridd = this;
         biginteger = this.spr_u25D0__uFE3B_/* $VF was: spr◐︻ */(biginteger);
      }

      return spridd.spr_u201D_.spr_u322E__u20DE__uFE3C_/* $VF was: spr㈮⃞︼ */(biginteger);
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */();
   }

   private java.math.BigInteger spr_u25D0__uFE3B_(java.math.BigInteger arg0) {
      com.spire.presentation.packages.sprmtc recoveredValue0 = this.spr_u2031_;
      java.math.BigInteger recoveredValue1 = ((com.spire.presentation.packages.sprmtc)(recoveredValue0)).spr_u2542__uFE3B_();
      java.math.BigInteger recoveredValue2 = recoveredValue1;
      java.math.BigInteger recoveredValue3 = arg0;
      java.math.BigInteger recoveredValue4 = this.spr_u2026_;
      java.math.BigInteger recoveredValue5 = ((java.math.BigInteger)(recoveredValue4)).modInverse((java.math.BigInteger)(recoveredValue2));
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      java.math.BigInteger recoveredValue7 = ((java.math.BigInteger)(recoveredValue3)).multiply((java.math.BigInteger)(recoveredValue6));
      java.math.BigInteger recoveredValue8 = recoveredValue7;
      java.math.BigInteger recoveredValue9 = ((java.math.BigInteger)(recoveredValue7)).mod((java.math.BigInteger)(recoveredValue2));
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      return recoveredValue9;
   }

   private java.math.BigInteger spr_u250F__uFE3C_(java.math.BigInteger arg0) {
      java.math.BigInteger recoveredValue0 = this.spr_u2026_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprmtc recoveredValue2 = this.spr_u2031_;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprmtc)(recoveredValue2)).spr_u2555__uFE3B_();
      com.spire.presentation.packages.sprmtc recoveredValue4 = this.spr_u2031_;
      java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprmtc)(recoveredValue4)).spr_u2542__uFE3B_();
      java.math.BigInteger recoveredValue6 = ((java.math.BigInteger)(recoveredValue1)).modPow((java.math.BigInteger)(recoveredValue3), (java.math.BigInteger)(recoveredValue5));
      java.math.BigInteger recoveredValue7 = ((java.math.BigInteger)(arg0)).multiply((java.math.BigInteger)(recoveredValue6));
      java.math.BigInteger recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprmtc recoveredValue9 = this.spr_u2031_;
      java.math.BigInteger recoveredValue10 = ((com.spire.presentation.packages.sprmtc)(recoveredValue9)).spr_u2542__uFE3B_();
      java.math.BigInteger recoveredValue11 = ((java.math.BigInteger)(recoveredValue7)).mod((java.math.BigInteger)(recoveredValue10));
      java.math.BigInteger recoveredValue12 = recoveredValue11;
      return recoveredValue11;
   }
}
