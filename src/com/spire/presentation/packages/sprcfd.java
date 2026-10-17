package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprcfd implements sprt {
   private sprjfd spr_u2026_;
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      sprcfd sprcfd;
      return !(object instanceof sprcfd)
         ? false
         : (sprcfd = (sprcfd)object).spr_u2523__u2046_/* $VF was: spr┣⁆ */().equals(this.spr_u201D_)
            && sprcfd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().equals(this.spr_u203C_)
            && sprcfd.spr_u2026__u00A9_/* $VF was: spr…© */().equals(this.spr_u2031_);
   }

   public sprcfd(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, sprjfd sprjfd) {
      this.spr_u2031_ = biginteger2;
      this.spr_u201D_ = biginteger;
      this.spr_u203C_ = biginteger1;
      this.spr_u2026_ = sprjfd;
   }

   public sprjfd spr_u232D__uFE3C_/* $VF was: spr⌭︼ */() {
      return this.spr_u2026_;
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode() ^ this.spr_u203C_.hashCode() ^ this.spr_u2031_.hashCode();
   }

   public sprcfd(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this.spr_u201D_ = biginteger;
      this.spr_u203C_ = biginteger1;
      this.spr_u2031_ = biginteger2;
   }
}
