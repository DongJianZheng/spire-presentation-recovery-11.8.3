package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprtmb implements sprzb {
   public final sprub spr_u201D_;
   public final sprbb spr_u2031_;

   @Override
   public sprbb spr_u2515_/* $VF was: spr┕ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2526_/* $VF was: spr┦ */() {
      return this.spr_u2031_.spr_u2526_/* $VF was: spr┦ */() * this.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
   }

   @Override
   public int spr_u2528_/* $VF was: spr┨ */() {
      return this.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
   }

   @Override
   public BigInteger spr_u2518_/* $VF was: spr┘ */() {
      return this.spr_u2031_.spr_u2518_/* $VF was: spr┘ */();
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() ^ spriwa.spr_u00AE__u2021_/* $VF was: spr®‡ */(this.spr_u201D_.hashCode(), 16);
   }

   @Override
   public sprub spr_u2512_/* $VF was: spr┒ */() {
      return this.spr_u201D_;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprtmb)) {
         return false;
      }

      sprtmb sprtmb = (sprtmb)object;
      return this.spr_u2031_.equals(sprtmb.spr_u2031_) && this.spr_u201D_.equals(sprtmb.spr_u201D_);
   }

   public sprtmb(sprbb sprbb, sprub sprub) {
      this.spr_u2031_ = sprbb;
      this.spr_u201D_ = sprub;
   }
}
