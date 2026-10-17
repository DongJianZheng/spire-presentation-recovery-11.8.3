package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprzyk implements sprbj {
   private sprgf spr_u2026_;
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public boolean equals(Object object) {
      sprzyk sprzyk;
      return !(object instanceof sprzyk)
         ? false
         : (sprzyk = (sprzyk)object).spr_u2523__u2046_/* $VF was: spr┣⁆ */().equals(this.spr_u201D_)
            && sprzyk.spr_u2120__u203C_/* $VF was: spr℠‼ */().equals(this.spr_u2031_)
            && sprzyk.spr_u25A1__u203C_/* $VF was: spr□‼ */().equals(this.spr_u203C_);
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_;
   }

   public sprzyk(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, sprgf sprgf) {
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = biginteger1;
      this.spr_u203C_ = biginteger2;
      this.spr_u2026_ = (sprgf)((sprhx)sprgf).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      this.spr_u2026_.spr_u2504_/* $VF was: spr┄ */();
   }

   public BigInteger spr_u25A1__u203C_/* $VF was: spr□‼ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u2120__u203C_/* $VF was: spr℠‼ */() {
      return this.spr_u2031_;
   }

   public sprgf spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return (sprgf)((sprhx)this.spr_u2026_).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
   }

   @Override
   public int hashCode() {
      return this.spr_u2523__u2046_/* $VF was: spr┣⁆ */().hashCode() ^ this.spr_u2120__u203C_/* $VF was: spr℠‼ */().hashCode() ^ this.spr_u25A1__u203C_/* $VF was: spr□‼ */().hashCode();
   }
}
