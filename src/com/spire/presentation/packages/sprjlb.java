package com.spire.presentation.packages;

public class sprjlb implements sprub {
   public final int[] spr_u2031_;

   public sprjlb(int[] aint) {
      this.spr_u2031_ = sprzra.spr_u2247__u2021_/* $VF was: spr≇‡ */(aint);
   }

   @Override
   public int spr_u2528_/* $VF was: spr┨ */() {
      return this.spr_u2031_[this.spr_u2031_.length - 1];
   }

   @Override
   public int[] spr_u2590_/* $VF was: spr▐ */() {
      return sprzra.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2031_);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprjlb)) {
         return false;
      }

      sprjlb sprjlb = (sprjlb)object;
      return sprzra.spr_u2447__u201D_/* $VF was: spr⑇” */(this.spr_u2031_, sprjlb.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u2031_);
   }
}
