package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprwrk extends sprjtk {
   private BigInteger spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().hashCode();
   }

   public sprwrk(BigInteger biginteger, sprcuk sprcuk) {
      super(true, sprcuk);
      this.spr_u2031_ = biginteger;
   }

   public BigInteger spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprwrk)) {
         return false;
      } else {
         return !((sprwrk)object).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().equals(this.spr_u2031_) ? false : super.equals(object);
      }
   }
}
