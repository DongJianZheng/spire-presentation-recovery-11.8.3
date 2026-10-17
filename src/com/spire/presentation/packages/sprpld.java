package com.spire.presentation.packages;

public class sprpld extends sprhgb {
   private sprpgd spr_u2031_;

   public sprpgd spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   public sprpld(boolean i, sprpgd sprpgd) {
      super((boolean)i);
      this.spr_u2031_ = sprpgd;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprpld)) {
         return false;
      }

      sprpld sprpld = (sprpld)object;
      return this.spr_u2031_ == null ? sprpld.spr_u25D1_/* $VF was: spr◑ */() == null : this.spr_u2031_.equals(sprpld.spr_u25D1_/* $VF was: spr◑ */());
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_ != null ? this.spr_u2031_.hashCode() : 0;
   }
}
