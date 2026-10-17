package com.spire.presentation.packages;

public final class sprvis extends sprvhs {
   private sprfcs spr_u2031_;

   @Override
   public sprfcs spr_u252B__u2557_/* $VF was: spr┫╗ */(sprgos sprgos, sprfcs sprfcs) {
      sprgos.spr_u2157__u2508_/* $VF was: spr⅗┈ */(sprfcs.spr_u2042__u2544_/* $VF was: spr⁂╄ */(), this.spr_u2031_.spr_u2042__u2544_/* $VF was: spr⁂╄ */());
      return this.spr_u2031_;
   }

   public sprvis(double d0, double d1) {
      this(new sprfcs(d0, d1));
   }

   public void spr_u21C6__u2557_/* $VF was: spr⇆╗ */(sprfcs sprfcs) {
      this.spr_u2031_ = sprfcs;
   }

   public sprvis(sprfcs sprfcs) {
      this.spr_u2031_ = sprfcs;
   }

   @Override
   public sprvhs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprvis(this.spr_u2031_);
   }

   public sprfcs spr_u25A8__u21A0_/* $VF was: spr▨↠ */() {
      return this.spr_u2031_;
   }
}
