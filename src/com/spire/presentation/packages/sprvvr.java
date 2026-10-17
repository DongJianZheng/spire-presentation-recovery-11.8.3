package com.spire.presentation.packages;

public final class sprvvr extends sprrvr {
   private sprvqs spr_u2031_;

   public void spr_u322E__u20DE__u2544_/* $VF was: spr㈮⃞╄ */(sprvqs sprvqs) {
      if (null == sprvqs) {
         throw new NullPointerException("value");
      }

      if (sprvqs != this.spr_u2031_) {
         this.spr_u2031_ = sprvqs.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      }
   }

   public sprvqs spr_u2529__u2545_/* $VF was: spr┩╅ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprrvr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprvvr(this.spr_u2031_);
   }

   public sprvvr(sprvqs sprvqs) {
      this.spr_u322E__u20DE__u2544_/* $VF was: spr㈮⃞╄ */(sprvqs);
   }
}
