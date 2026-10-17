package com.spire.presentation.packages;

public final class sprobs extends sprozr {
   private sproms spr_u2031_;

   public void spr_u2243__u2544_/* $VF was: spr≃╄ */(sproms sproms) {
      if (this.spr_u2031_ != sproms) {
         if (null == sproms) {
            throw new NullPointerException("value");
         }

         this.spr_u2031_ = sproms.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      }
   }

   public sproms spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public sprobs(sproms sproms) {
      this.spr_u2243__u2544_/* $VF was: spr≃╄ */(sproms);
   }

   @Override
   public sprozr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprobs(this.spr_u2031_);
   }
}
