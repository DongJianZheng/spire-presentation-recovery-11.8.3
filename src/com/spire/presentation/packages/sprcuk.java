package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprcuk implements sprbj {
   private int spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public sprcuk(BigInteger biginteger, BigInteger biginteger1) {
      this(biginteger, biginteger1, 0);
   }

   @Override
   public int hashCode() {
      return (this.spr_u2523__u2046_/* $VF was: spr┣⁆ */().hashCode() ^ this.spr_u2584__u2020_/* $VF was: spr▄† */().hashCode()) + this.spr_u203C_;
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      sprcuk sprcuk;
      return !(object instanceof sprcuk)
         ? false
         : (sprcuk = (sprcuk)object).spr_u2523__u2046_/* $VF was: spr┣⁆ */().equals(this.spr_u2031_)
            && sprcuk.spr_u2584__u2020_/* $VF was: spr▄† */().equals(this.spr_u201D_)
            && sprcuk.spr_u2535__uFE3C_/* $VF was: spr┵︼ */() == this.spr_u203C_;
   }

   public int spr_u2535__uFE3C_/* $VF was: spr┵︼ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u201D_;
   }

   public sprcuk(BigInteger biginteger, BigInteger biginteger1, int i) {
      this.spr_u201D_ = biginteger1;
      this.spr_u2031_ = biginteger;
      this.spr_u203C_ = i;
   }
}
