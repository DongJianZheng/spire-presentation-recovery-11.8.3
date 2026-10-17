package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprmgd extends sprnid {
   private BigInteger spr_u2031_;

   @Override
   public boolean equals(Object object) {
      return !(object instanceof sprmgd) ? false : ((sprmgd)object).spr_u3181_().equals(this.spr_u2031_) && super.equals(object);
   }

   public sprmgd(BigInteger biginteger, sprzmd sprzmd) {
      super(false, sprzmd);
      this.spr_u2031_ = biginteger;
   }

   public BigInteger spr_u3181_() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() ^ super.hashCode();
   }
}
