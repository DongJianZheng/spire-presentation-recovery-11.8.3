package com.spire.presentation.packages;

public class sprjtk extends spryye {
   private sprcuk spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2031_ != null ? this.spr_u2031_.hashCode() : 0;
   }

   public sprjtk(boolean i, sprcuk sprcuk) {
      super((boolean)i);
      this.spr_u2031_ = sprcuk;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprjtk)) {
         return false;
      }

      sprjtk sprjtk = (sprjtk)object;
      return this.spr_u2031_ == null ? sprjtk.spr_u25D1_/* $VF was: spr◑ */() == null : this.spr_u2031_.equals(sprjtk.spr_u25D1_/* $VF was: spr◑ */());
   }

   public sprcuk spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }
}
