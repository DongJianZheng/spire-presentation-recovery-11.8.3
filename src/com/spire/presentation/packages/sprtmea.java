package com.spire.presentation.packages;

public abstract class sprtmea extends sprwkea {
   @Override
   public int hashCode() {
      byte b0 = 1;
      return 31 * b0 + (this.spr_u2020_ == null ? 0 : this.spr_u2020_.hashCode());
   }

   @Override
   public final boolean spr_u3180__u2013__uFEFF__u2014_/* $VF was: sprㆀ–﻿— */() {
      return false;
   }

   public sprtmea(String s, sprndea sprndea) {
      super(s, sprndea);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (this.getClass() != object.getClass()) {
         return false;
      }

      sprtmea sprtmea = (sprtmea)object;
      if (this.spr_u2020_ == null) {
         if (sprtmea.spr_u2020_ != null) {
            return false;
         }
      } else if (!this.spr_u2020_.equals(sprtmea.spr_u2020_)) {
         return false;
      }

      return true;
   }
}
