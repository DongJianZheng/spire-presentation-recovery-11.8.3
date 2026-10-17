package com.spire.presentation.packages;

public class sprztk extends spryye {
   private sprwsk spr_u2031_;

   public sprztk(boolean i, sprwsk sprwsk) {
      super((boolean)i);
      this.spr_u2031_ = sprwsk;
   }

   @Override
   public int hashCode() {
      int i = this.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */() ? 0 : 1;
      if (this.spr_u2031_ != null) {
         i ^= this.spr_u2031_.hashCode();
      }

      return i;
   }

   public sprwsk spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprztk)) {
         return false;
      }

      sprztk sprztk = (sprztk)object;
      return this.spr_u2031_ == null ? sprztk.spr_u25D1_/* $VF was: spr◑ */() == null : this.spr_u2031_.equals(sprztk.spr_u25D1_/* $VF was: spr◑ */());
   }
}
