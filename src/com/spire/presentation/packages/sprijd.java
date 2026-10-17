package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprijd extends sprzdd {
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public sprijd(sprygd sprygd, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      super(false, sprygd);
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = biginteger1;
      this.spr_u203C_ = biginteger2;
   }

   public BigInteger spr_u2532__u00AC_/* $VF was: spr┲¬ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      sprijd sprijd;
      return !(object instanceof sprijd)
         ? false
         : (sprijd = (sprijd)object).spr_u2532__u00AC_/* $VF was: spr┲¬ */().equals(this.spr_u201D_)
            && sprijd.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().equals(this.spr_u2031_)
            && sprijd.spr_u2507__u2046_/* $VF was: spr┇⁆ */().equals(this.spr_u203C_)
            && super.equals(object);
   }

   public BigInteger spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u203C_;
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode() ^ this.spr_u2031_.hashCode() ^ this.spr_u203C_.hashCode() ^ super.hashCode();
   }
}
