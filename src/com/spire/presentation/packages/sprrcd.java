package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprrcd implements sprh {
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(1L);
   private sprmtc spr_u203C_;
   private sprcjd spr_u201D_ = new sprcjd();
   private SecureRandom spr_u2031_;

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
      if (sprt instanceof spraed) {
         spraed spraed = (spraed)sprt;
         this.spr_u203C_ = (sprmtc)spraed.spr_u25D1_/* $VF was: spr◑ */();
         this.spr_u2031_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         this.spr_u203C_ = (sprmtc)sprt;
         this.spr_u2031_ = new SecureRandom();
      }
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */();
   }

   @Override
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(sprksa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7y$\n\u0000D\u0002C\u000bOED\n^EC\u000bC\u0011C\u0004F\fY\u0000N"));
      }

      BigInteger biginteger = this.spr_u201D_.spr_u2592__uFE3B_/* $VF was: spr▒︻ */(abyte, i, j);
      BigInteger biginteger1;
      if (this.spr_u203C_ instanceof sprisc) {
         sprisc sprisc;
         BigInteger biginteger2;
         if ((biginteger2 = (sprisc = (sprisc)this.spr_u203C_).spr_u2157__uFE34_/* $VF was: spr⅗︴ */()) != null) {
            BigInteger biginteger3 = sprisc.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
            BigInteger biginteger7 = sprvpa.spr_u2109__u201D_/* $VF was: spr℉” */(spr_u2026_, biginteger3.subtract(spr_u2026_), this.spr_u2031_);
            BigInteger biginteger4 = biginteger7.modPow(biginteger2, biginteger3).multiply(biginteger).mod(biginteger3);
            BigInteger biginteger5 = this.spr_u201D_.spr_u2247__uFE3C_/* $VF was: spr≇︼ */(biginteger4);
            BigInteger biginteger6 = biginteger7.modInverse(biginteger3);
            biginteger1 = biginteger5.multiply(biginteger6).mod(biginteger3);
         } else {
            biginteger1 = this.spr_u201D_.spr_u2247__uFE3C_/* $VF was: spr≇︼ */(biginteger);
         }
      } else {
         biginteger1 = this.spr_u201D_.spr_u2247__uFE3C_/* $VF was: spr≇︼ */(biginteger);
      }

      return this.spr_u201D_.spr_u322E__u20DE__uFE3C_/* $VF was: spr㈮⃞︼ */(biginteger1);
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u201D_.spr_u2502_/* $VF was: spr│ */();
   }
}
