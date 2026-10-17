package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprzkd extends sprpld {
   private BigInteger spr_u2031_;

   public sprzkd(BigInteger biginteger, sprpgd sprpgd) {
      super(false, sprpgd);
      this.spr_u2031_ = biginteger;
   }

   public BigInteger spr_u3181_() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      return !(object instanceof sprzkd) ? false : ((sprzkd)object).spr_u3181_().equals(this.spr_u2031_) && super.equals(object);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() ^ super.hashCode();
   }
}
