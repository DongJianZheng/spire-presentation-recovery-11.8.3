package com.spire.presentation.packages;

public class sprprk extends spryye {
   private sprzyk spr_u2031_;

   @Override
   public int hashCode() {
      int i = this.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */() ? 0 : 1;
      if (this.spr_u2031_ != null) {
         i ^= this.spr_u2031_.hashCode();
      }

      return i;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprprk)) {
         return false;
      }

      sprprk sprprk = (sprprk)object;
      return this.spr_u2031_ == null ? sprprk.spr_u25D1_/* $VF was: spr◑ */() == null : this.spr_u2031_.equals(sprprk.spr_u25D1_/* $VF was: spr◑ */());
   }

   public sprzyk spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   public sprprk(boolean i, sprzyk sprzyk) {
      super((boolean)i);
      this.spr_u2031_ = sprzyk;
   }
}
