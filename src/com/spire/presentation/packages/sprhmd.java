package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhhd;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprun;
import com.spire.presentation.packages.sprwl;
public class sprhmd implements sprun {
   private final long spr_u2031_;

   public sprhmd(long i) {
      this.spr_u2031_ = i;
   }

   @Override
   public sprwl spr_u2446_/* $VF was: spr⑆ */(sprije sprije) {
      return new sprhhd(this, sprije);
   }

   public sprhmd() {
      this.spr_u2031_ = -1L;
   }

   public static /* synthetic */ long spr_u322E__u20DE__u21A1_(sprhmd arg0) {
        return arg0.spr_u2031_;
    }
}
