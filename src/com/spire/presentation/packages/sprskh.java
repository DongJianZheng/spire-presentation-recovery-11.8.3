package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprskh implements sprik {
   public final sprsk spr_u201D_;
   public final sprjd spr_u2031_;

   @Override
   public int spr_u2528_/* $VF was: spr┨ */() {
      return this.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
   }

   @Override
   public int spr_u2526_/* $VF was: spr┦ */() {
      return this.spr_u2031_.spr_u2526_/* $VF was: spr┦ */() * this.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
   }

   public sprskh(sprjd sprjd, sprsk sprsk) {
      this.spr_u2031_ = sprjd;
      this.spr_u201D_ = sprsk;
   }

   @Override
   public sprjd spr_u2515_/* $VF was: spr┕ */() {
      return this.spr_u2031_;
   }

   @Override
   public BigInteger spr_u2518_/* $VF was: spr┘ */() {
      return this.spr_u2031_.spr_u2518_/* $VF was: spr┘ */();
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprskh)) {
         return false;
      }

      sprskh sprskh = (sprskh)object;
      return this.spr_u2031_.equals(sprskh.spr_u2031_) && this.spr_u201D_.equals(sprskh.spr_u201D_);
   }

   @Override
   public sprsk spr_u2512_/* $VF was: spr┒ */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() ^ spruaf.spr_u00AE__u2021_/* $VF was: spr®‡ */(this.spr_u201D_.hashCode(), 16);
   }
}
