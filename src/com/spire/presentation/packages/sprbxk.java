package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprbxk extends sprprk {
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public boolean equals(Object object) {
      sprbxk sprbxk;
      return !(object instanceof sprbxk)
         ? false
         : (sprbxk = (sprbxk)object).spr_u2532__u00AC_/* $VF was: spr┲¬ */().equals(this.spr_u201D_)
            && sprbxk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */().equals(this.spr_u203C_)
            && sprbxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */().equals(this.spr_u2031_)
            && super.equals(object);
   }

   public BigInteger spr_u2532__u00AC_/* $VF was: spr┲¬ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u2031_;
   }

   public sprbxk(sprzyk sprzyk, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      super(false, sprzyk);
      this.spr_u201D_ = biginteger;
      this.spr_u203C_ = biginteger1;
      this.spr_u2031_ = biginteger2;
   }

   public BigInteger spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode() ^ this.spr_u203C_.hashCode() ^ this.spr_u2031_.hashCode() ^ super.hashCode();
   }
}
