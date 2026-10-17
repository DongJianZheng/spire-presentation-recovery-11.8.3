package com.spire.presentation.packages;


import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprkx;
import com.spire.presentation.packages.sprsdl;
import com.spire.presentation.packages.sprsu;
public class sprskl implements sprkx {
   private final long spr_u2031_;

   public sprskl() {
      this.spr_u2031_ = -1L;
   }

   @Override
   public sprsu spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm sprddm) {
      return new sprsdl(this, sprddm);
   }

   public sprskl(long i) {
      this.spr_u2031_ = i;
   }

   public static /* synthetic */ long spr_u2580__u246B_(sprskl arg0) {
        return arg0.spr_u2031_;
    }
}
