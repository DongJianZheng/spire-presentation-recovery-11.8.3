package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprmsh {
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public sprmsh(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = biginteger1;
      this.spr_u203C_ = biginteger2;
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprmsh) {
         sprmsh sprmsh = (sprmsh)object;
         return this.spr_u203C_.equals(sprmsh.spr_u203C_) && this.spr_u201D_.equals(sprmsh.spr_u201D_) && this.spr_u2031_.equals(sprmsh.spr_u2031_);
      } else {
         return false;
      }
   }

   public BigInteger spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_.hashCode() ^ this.spr_u201D_.hashCode() ^ this.spr_u2031_.hashCode();
   }
}
