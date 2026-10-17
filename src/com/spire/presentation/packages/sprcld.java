package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprcld implements sprt {
   private BigInteger spr_u2026_;
   private sprqld spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public boolean equals(Object object) {
      sprcld sprcld;
      return !(object instanceof sprcld)
         ? false
         : (sprcld = (sprcld)object).spr_u2523__u2046_/* $VF was: spr┣⁆ */().equals(this.spr_u201D_)
            && sprcld.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().equals(this.spr_u2031_)
            && sprcld.spr_u2584__u2020_/* $VF was: spr▄† */().equals(this.spr_u2026_);
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2523__u2046_/* $VF was: spr┣⁆ */().hashCode() ^ this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().hashCode() ^ this.spr_u2584__u2020_/* $VF was: spr▄† */().hashCode();
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u2026_;
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2031_;
   }

   public sprcld(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this.spr_u2026_ = biginteger2;
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = biginteger1;
   }

   public sprqld spr_u232D__uFE3C_/* $VF was: spr⌭︼ */() {
      return this.spr_u203C_;
   }

   public sprcld(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, sprqld sprqld) {
      this.spr_u2026_ = biginteger2;
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = biginteger1;
      this.spr_u203C_ = sprqld;
   }
}
