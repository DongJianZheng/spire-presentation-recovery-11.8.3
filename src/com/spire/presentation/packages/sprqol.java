package com.spire.presentation.packages;

import java.io.InputStream;

public class sprqol implements sprfj {
   public final java.lang.Object spr_u203C_;
   public final sprftl spr_u201D_;
   public final sprddm spr_u2031_;

   public sprqol(sprftl sprftl, sprddm sprddm, Object object) {
      this.spr_u201D_ = sprftl;
      this.spr_u2031_ = sprddm;
      this.spr_u203C_ = object;
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2031_;
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return this.spr_u203C_ instanceof sprirk ? new sprfzk(inputstream, (sprirk)this.spr_u203C_) : new sprfzk(inputstream, (sprvv)this.spr_u203C_);
   }
}
