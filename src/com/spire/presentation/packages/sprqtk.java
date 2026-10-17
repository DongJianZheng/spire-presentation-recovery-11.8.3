package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprqtk extends sprprk {
   private BigInteger spr_u2018_;
   private sprbxk spr_u2020_;
   private BigInteger spr_u2026_;
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public BigInteger spr_u2584__uFE3B_/* $VF was: spr▄︻ */() {
      return this.spr_u203C_;
   }

   public void spr_u224C__u2447_/* $VF was: spr≌⑇ */(sprbxk sprbxk) {
      this.spr_u2020_ = sprbxk;
   }

   public BigInteger spr_u252B__uFE3C_/* $VF was: spr┫︼ */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean equals(Object object) {
      sprqtk sprqtk;
      return !(object instanceof sprqtk)
         ? false
         : (sprqtk = (sprqtk)object).spr_u25A2__uFE3B_/* $VF was: spr▢︻ */().equals(this.spr_u2018_)
            && sprqtk.spr_u252B__uFE3C_/* $VF was: spr┫︼ */().equals(this.spr_u2026_)
            && sprqtk.spr_u2528__uFE3C_/* $VF was: spr┨︼ */().equals(this.spr_u201D_)
            && sprqtk.spr_u2584__uFE3B_/* $VF was: spr▄︻ */().equals(this.spr_u203C_)
            && sprqtk.spr_u253E__uFE3C_/* $VF was: spr┾︼ */().equals(this.spr_u2031_)
            && super.equals(object);
   }

   @Override
   public int hashCode() {
      return this.spr_u2018_.hashCode() ^ this.spr_u2026_.hashCode() ^ this.spr_u201D_.hashCode() ^ this.spr_u203C_.hashCode() ^ this.spr_u2031_.hashCode() ^ super.hashCode();
   }

   public BigInteger spr_u25A2__uFE3B_/* $VF was: spr▢︻ */() {
      return this.spr_u2018_;
   }

   public sprqtk(sprzyk sprzyk, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, BigInteger biginteger4) {
      super(true, sprzyk);
      this.spr_u2018_ = biginteger;
      this.spr_u2026_ = biginteger1;
      this.spr_u201D_ = biginteger2;
      this.spr_u203C_ = biginteger3;
      this.spr_u2031_ = biginteger4;
   }

   public sprbxk spr_u257B__uFE3C_/* $VF was: spr╻︼ */() {
      return this.spr_u2020_;
   }

   public BigInteger spr_u253E__uFE3C_/* $VF was: spr┾︼ */() {
      return this.spr_u2031_;
   }

   public BigInteger spr_u2528__uFE3C_/* $VF was: spr┨︼ */() {
      return this.spr_u201D_;
   }
}
