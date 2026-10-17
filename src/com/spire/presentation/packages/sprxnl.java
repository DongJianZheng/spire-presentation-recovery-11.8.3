package com.spire.presentation.packages;

import java.io.InputStream;

public class sprxnl implements sprfj {
   public final sprhyl spr_u203C_;
   public final java.lang.Object spr_u201D_;
   public final sprddm spr_u2031_;

   public sprxnl(sprhyl sprhyl, sprddm sprddm, Object object) {
      this.spr_u203C_ = sprhyl;
      this.spr_u2031_ = sprddm;
      this.spr_u201D_ = object;
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return this.spr_u201D_ instanceof sprirk ? new sprfzk(inputstream, (sprirk)this.spr_u201D_) : new sprfzk(inputstream, (sprvv)this.spr_u201D_);
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2031_;
   }
}
