package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprytb implements sprbb {
   public final BigInteger spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   @Override
   public BigInteger spr_u2518_/* $VF was: spr┘ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2526_/* $VF was: spr┦ */() {
      return 1;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprytb)) {
         return false;
      }

      sprytb sprytb = (sprytb)object;
      return this.spr_u2031_.equals(sprytb.spr_u2031_);
   }

   public sprytb(BigInteger biginteger) {
      this.spr_u2031_ = biginteger;
   }
}
