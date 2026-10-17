package com.spire.presentation.packages;

public final class sprrzr extends sprras {
   private sprsbs spr_u2031_;

   @Override
   public sprras spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprrzr(this.spr_u2031_);
   }

   public sprrzr(sprsbs sprsbs) {
      this.spr_u252F__u2543_/* $VF was: spr┯╃ */(sprsbs);
   }

   public void spr_u252F__u2543_/* $VF was: spr┯╃ */(sprsbs sprsbs) {
      if (sprsbs != this.spr_u2031_) {
         if (sprsbs == null) {
            throw new NullPointerException("value");
         }

         this.spr_u2031_ = sprsbs.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      }
   }

   public sprsbs spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }
}
