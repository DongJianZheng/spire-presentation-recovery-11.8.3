package com.spire.presentation.packages;

public class sprnid extends sprhgb {
   private sprzmd spr_u2031_;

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
      if (!(object instanceof sprnid)) {
         return false;
      }

      sprnid sprnid = (sprnid)object;
      return this.spr_u2031_ == null ? sprnid.spr_u25D1_/* $VF was: spr◑ */() == null : this.spr_u2031_.equals(sprnid.spr_u25D1_/* $VF was: spr◑ */());
   }

   public sprnid(boolean i, sprzmd sprzmd) {
      super((boolean)i);
      this.spr_u2031_ = sprzmd;
   }

   public sprzmd spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }
}
