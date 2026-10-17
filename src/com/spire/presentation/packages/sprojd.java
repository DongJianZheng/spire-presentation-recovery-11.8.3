package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprojd implements sprzf {
   private sprzmd spr_u201D_;
   private sprrkd spr_u2031_;

   @Override
   public BigInteger spr_u253C__uFEFF__u2014_/* $VF was: spr┼﻿— */(sprt sprt) {
      sprmgd sprmgd;
      if (!(sprmgd = (sprmgd)sprt).spr_u25D1_/* $VF was: spr◑ */().equals(this.spr_u201D_)) {
         throw new IllegalArgumentException(sprxpe.spr_u2156__u201C_/* $VF was: spr⅖“ */("Owmxb{&Vnrgsjp+n~|gwh>`{r>c\u007fx>|ldpl>{\u007fy\u007ff{\u007f{ym%"));
      } else {
         return sprmgd.spr_u3181_().modPow(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u201D_.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
      }
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      sprhgb sprhgb;
      if (!((sprt instanceof spraed ? (sprhgb = (sprhgb)((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */()) : (sprhgb = (sprhgb)sprt)) instanceof sprrkd)) {
         throw new IllegalArgumentException(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0012\u00184:33?}?%*89))}\u001e\u0015\n/3+;)?\u0016?$\n<(<78.8(."));
      }

      this.spr_u2031_ = (sprrkd)sprhgb;
      this.spr_u201D_ = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */();
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return (this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() + 7) / 8;
   }
}
