package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprrkd extends sprnid {
   private BigInteger spr_u2031_;

   public sprrkd(BigInteger biginteger, sprzmd sprzmd) {
      super(true, sprzmd);
      this.spr_u2031_ = biginteger;
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() ^ super.hashCode();
   }

   @Override
   public boolean equals(Object object) {
      return !(object instanceof sprrkd) ? false : ((sprrkd)object).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().equals(this.spr_u2031_) && super.equals(object);
   }

   public BigInteger spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2031_;
   }
}
