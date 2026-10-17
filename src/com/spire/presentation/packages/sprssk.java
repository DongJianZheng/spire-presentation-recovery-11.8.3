package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprssk extends sprjtk {
   private BigInteger spr_u2031_;

   public BigInteger spr_u3181_() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      return !(object instanceof sprssk) ? false : ((sprssk)object).spr_u3181_().equals(this.spr_u2031_) && super.equals(object);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() ^ super.hashCode();
   }

   public sprssk(BigInteger biginteger, sprcuk sprcuk) {
      super(false, sprcuk);
      this.spr_u2031_ = biginteger;
   }
}
