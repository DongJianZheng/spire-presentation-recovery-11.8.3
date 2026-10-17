package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprbld extends sprzdd {
   private BigInteger spr_u2018_;
   private BigInteger spr_u2020_;
   private BigInteger spr_u2026_;
   private sprijd spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode() ^ this.spr_u2026_.hashCode() ^ this.spr_u2020_.hashCode() ^ this.spr_u2018_.hashCode() ^ this.spr_u2031_.hashCode() ^ super.hashCode();
   }

   public BigInteger spr_u25A2__uFE3B_/* $VF was: spr▢︻ */() {
      return this.spr_u201D_;
   }

   public void spr_u2159__uFE3C_/* $VF was: spr⅙︼ */(sprijd sprijd) {
      this.spr_u203C_ = sprijd;
   }

   public sprijd spr_u257B__uFE3C_/* $VF was: spr╻︼ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u253E__uFE3C_/* $VF was: spr┾︼ */() {
      return this.spr_u2031_;
   }

   public BigInteger spr_u252B__uFE3C_/* $VF was: spr┫︼ */() {
      return this.spr_u2026_;
   }

   public BigInteger spr_u2528__uFE3C_/* $VF was: spr┨︼ */() {
      return this.spr_u2020_;
   }

   @Override
   public boolean equals(Object object) {
      sprbld sprbld;
      return !(object instanceof sprbld)
         ? false
         : (sprbld = (sprbld)object).spr_u25A2__uFE3B_/* $VF was: spr▢︻ */().equals(this.spr_u201D_)
            && sprbld.spr_u252B__uFE3C_/* $VF was: spr┫︼ */().equals(this.spr_u2026_)
            && sprbld.spr_u2528__uFE3C_/* $VF was: spr┨︼ */().equals(this.spr_u2020_)
            && sprbld.spr_u2584__uFE3B_/* $VF was: spr▄︻ */().equals(this.spr_u2018_)
            && sprbld.spr_u253E__uFE3C_/* $VF was: spr┾︼ */().equals(this.spr_u2031_)
            && super.equals(object);
   }

   public BigInteger spr_u2584__uFE3B_/* $VF was: spr▄︻ */() {
      return this.spr_u2018_;
   }

   public sprbld(sprygd sprygd, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, BigInteger biginteger4) {
      super(true, sprygd);
      this.spr_u201D_ = biginteger;
      this.spr_u2026_ = biginteger1;
      this.spr_u2020_ = biginteger2;
      this.spr_u2018_ = biginteger3;
      this.spr_u2031_ = biginteger4;
   }
}
