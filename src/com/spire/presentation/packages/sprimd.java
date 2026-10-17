package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprimd extends sprpld {
   private BigInteger spr_u2031_;

   public sprimd(BigInteger biginteger, sprpgd sprpgd) {
      super(true, sprpgd);
      this.spr_u2031_ = biginteger;
   }

   public BigInteger spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprimd)) {
         return false;
      } else {
         return !((sprimd)object).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().equals(this.spr_u2031_) ? false : super.equals(object);
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */().hashCode();
   }
}
