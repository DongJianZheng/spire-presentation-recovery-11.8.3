package com.spire.presentation.packages;

public final class sprpsr extends spretr {
   private double spr_u2031_;

   public sprpsr(double d0) {
      this.spr_u258E__u250F_/* $VF was: spr▎┏ */(d0);
   }

   @Override
   public spretr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprpsr(this.spr_u2031_);
   }

   public void spr_u258E__u250F_/* $VF was: spr▎┏ */(double d0) {
      if (!(d0 < 25000.0) && !(d0 > 400000.0)) {
         this.spr_u2031_ = d0;
      } else {
         throw new IllegalArgumentException(sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Aqcq|ueuc0\u007fq|u+0gq}et"));
      }
   }

   public double spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }
}
