package com.spire.presentation.packages;

public final class sprnur extends sprabs {
   private sprftr spr_u2031_;

   @Override
   public sprabs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprnur(this.spr_u2031_);
   }

   public sprnur(sprftr sprftr) {
      this.spr_u2524__u2545_/* $VF was: spr┤╅ */(sprftr);
   }

   public void spr_u2524__u2545_/* $VF was: spr┤╅ */(sprftr sprftr) {
      if (sprftr != this.spr_u2031_) {
         if (null == sprftr) {
            throw new NullPointerException("value");
         }

         this.spr_u2031_ = sprftr.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      }
   }

   public sprftr spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }
}
