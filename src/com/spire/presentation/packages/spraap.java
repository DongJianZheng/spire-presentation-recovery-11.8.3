package com.spire.presentation.packages;

@sprtea
public class spraap implements sprrz {
   private double spr_u203C_;
   private double spr_u201D_;
   private boolean spr_u2031_ = true;

   public double spr_u2586__u2515_/* $VF was: spr▆┕ */() {
      return this.spr_u201D_;
   }

   public spraap(sprfw sprfw, double d0) {
      this.spr_u201D_ = d0 - sprfw.spr_u21AE__u00A9_/* $VF was: spr↮© */() - sprfw.spr_u2534__u00A9_/* $VF was: spr┴© */();
      if (sprfw.spr_u2507__u00A9_/* $VF was: spr┇© */() >= 0.0) {
         this.spr_u203C_ = this.spr_u201D_ - sprfw.spr_u2507__u00A9_/* $VF was: spr┇© */();
      } else {
         this.spr_u203C_ = this.spr_u201D_ + sprfw.spr_u21AE__u00A9_/* $VF was: spr↮© */();
      }
   }

   @Override
   public double spr_u2514__u00A9_/* $VF was: spr└© */() {
      if (this.spr_u2031_) {
         this.spr_u2031_ = false;
         return this.spr_u00AE__u2519_/* $VF was: spr®┙ */();
      } else {
         return this.spr_u2586__u2515_/* $VF was: spr▆┕ */();
      }
   }

   public double spr_u00AE__u2519_/* $VF was: spr®┙ */() {
      return this.spr_u203C_;
   }
}
