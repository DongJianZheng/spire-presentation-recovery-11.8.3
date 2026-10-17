package com.spire.presentation.packages;

public final class sprcds extends sprrvr {
   private sprmyr spr_u201D_;
   private sprbvr spr_u2031_;

   public void spr_u25D1__u2544_/* $VF was: spr◑╄ */(sprmyr sprmyr) {
      this.spr_u201D_ = sprmyr;
   }

   public void spr_u2535__u2545_/* $VF was: spr┵╅ */(sprbvr sprbvr) {
      this.spr_u2031_ = sprbvr;
   }

   public sprcds(sprmyr sprmyr, sprbvr sprbvr) {
      this.spr_u25D1__u2544_/* $VF was: spr◑╄ */(sprmyr);
      this.spr_u2535__u2545_/* $VF was: spr┵╅ */(sprbvr);
   }

   @Override
   public sprrvr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprcds(this.spr_u201D_, this.spr_u2031_);
   }

   public sprbvr spr_u253B__u2545_/* $VF was: spr┻╅ */() {
      return this.spr_u2031_;
   }

   public sprcds(sprbvr sprbvr) {
      this.spr_u2535__u2545_/* $VF was: spr┵╅ */(sprbvr);
   }

   public sprmyr spr_u2536__u2545_/* $VF was: spr┶╅ */() {
      return this.spr_u201D_;
   }
}
