package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprnkd {
   private SecureRandom spr_u2026_;
   private sprrkd spr_u203C_;
   private BigInteger spr_u201D_;
   private sprzmd spr_u2031_;

   public BigInteger spr_u2531__u21A1_/* $VF was: spr┱↡ */() {
      sprkfd sprkfd = new sprkfd();
      sprkfd.spr_u250D_/* $VF was: spr┍ */(new sprjid(this.spr_u2026_, this.spr_u2031_));
      sprwnd sprwnd = sprkfd.spr_u2503_/* $VF was: spr┃ */();
      this.spr_u201D_ = ((sprrkd)sprwnd.spr_u252B_/* $VF was: spr┫ */()).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      return ((sprmgd)sprwnd.spr_u2155_/* $VF was: spr⅕ */()).spr_u3181_();
   }

   public BigInteger spr_u2507__u21A0_/* $VF was: spr┇↠ */(sprmgd sprmgd, BigInteger biginteger) {
      if (!sprmgd.spr_u25D1_/* $VF was: spr◑ */().equals(this.spr_u2031_)) {
         throw new IllegalArgumentException(
            sprncs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0013\u00101\u001f>\u001cz12\u0015;\u00146\u0017w\t\"\u001b;\u00104Y<\u001c.Y?\u0018$Y \u000b8\u00170Y'\u0018%\u0018:\u001c#\u001c%\ny"
            )
         );
      }

      BigInteger biginteger1 = this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      return biginteger.modPow(this.spr_u203C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), biginteger1).multiply(sprmgd.spr_u3181_().modPow(this.spr_u201D_, biginteger1)).mod(biginteger1);
   }

   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      sprhgb sprhgbx;
      sprhgb sprhgb;
      if (sprt instanceof spraed) {
         spraed spraed = (spraed)sprt;
         this.spr_u2026_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         sprhgb = sprhgbx = (sprhgb)spraed.spr_u25D1_/* $VF was: spr◑ */();
      } else {
         this.spr_u2026_ = new SecureRandom();
         sprhgb = sprhgbx = (sprhgb)sprt;
      }

      if (!(sprhgb instanceof sprrkd)) {
         throw new IllegalArgumentException(
            sprawba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "%9$\u001f\u0006\u0018\u000f\u0014A\u0014\u0019\u0001\u0004\u0012\u0015\u0002A5)!\u0013\u0018\u0017\u0010\u0015\u0014*\u0014\u0018!\u0000\u0003\u0000\u001c\u0004\u0005\u0004\u0003\u0012"
            )
         );
      }

      this.spr_u203C_ = (sprrkd)sprhgbx;
      this.spr_u2031_ = this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */();
   }
}
