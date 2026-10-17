package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprbdh implements sprjd {
   public final BigInteger spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprbdh)) {
         return false;
      }

      sprbdh sprbdh = (sprbdh)object;
      return this.spr_u2031_.equals(sprbdh.spr_u2031_);
   }

   @Override
   public BigInteger spr_u2518_/* $VF was: spr┘ */() {
      return this.spr_u2031_;
   }

   public sprbdh(BigInteger biginteger) {
      this.spr_u2031_ = biginteger;
   }

   @Override
   public int spr_u2526_/* $VF was: spr┦ */() {
      return 1;
   }
}
