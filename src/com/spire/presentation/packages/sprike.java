package com.spire.presentation.packages;

public class sprike extends sprkra {
   private boolean spr_u201D_;
   private sprrbe spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_ ? sprume.spr_u201D_ : this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public sprike() {
      this.spr_u201D_ = true;
   }

   public sprrbe spr_u203B__u21C6_/* $VF was: spr※⇆ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2583__u21C7_/* $VF was: spr▃⇇ */() {
      return this.spr_u201D_;
   }

   public static sprike spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprike) {
         return (sprike)object;
      } else if (object instanceof sprcre || spr_u257C__u2019_/* $VF was: spr╼’ */(object, 5)) {
         return new sprike();
      } else {
         return object != null ? new sprike(sprrbe.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprike(sprrbe sprrbe) {
      this.spr_u2031_ = sprrbe;
      this.spr_u201D_ = false;
   }
}
