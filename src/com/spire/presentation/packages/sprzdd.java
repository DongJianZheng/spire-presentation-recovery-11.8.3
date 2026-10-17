package com.spire.presentation.packages;

public class sprzdd extends sprhgb {
   private sprygd spr_u2031_;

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
      if (!(object instanceof sprzdd)) {
         return false;
      }

      sprzdd sprzdd = (sprzdd)object;
      return this.spr_u2031_ == null ? sprzdd.spr_u25D1_/* $VF was: spr◑ */() == null : this.spr_u2031_.equals(sprzdd.spr_u25D1_/* $VF was: spr◑ */());
   }

   public sprzdd(boolean i, sprygd sprygd) {
      super((boolean)i);
      this.spr_u2031_ = sprygd;
   }

   public sprygd spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }
}
