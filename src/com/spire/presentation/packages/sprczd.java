package com.spire.presentation.packages;

import java.io.InputStream;

public class sprczd implements sprfa {
   public final sprije spr_u203C_;
   public final java.lang.Object spr_u201D_;
   public final sprkpd spr_u2031_;

   public sprczd(sprkpd sprkpd, sprije sprije, Object object) {
      this.spr_u2031_ = sprkpd;
      this.spr_u203C_ = sprije;
      this.spr_u201D_ = object;
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return this.spr_u201D_ instanceof sprxdd ? new sprmhd(inputstream, (sprxdd)this.spr_u201D_) : new sprmhd(inputstream, (sprqk)this.spr_u201D_);
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u203C_;
   }
}
