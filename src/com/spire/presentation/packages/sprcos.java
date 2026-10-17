package com.spire.presentation.packages;

public abstract class sprcos extends sprwbs {
   private sprgms spr_u2031_ = new sprgms();

   public sprcos(sprgms sprgms) {
      this.spr_u2030__u2544_/* $VF was: spr‰╄ */(sprgms);
   }

   public void spr_u2030__u2544_/* $VF was: spr‰╄ */(sprgms sprgms) {
      if (this.spr_u2031_ != sprgms) {
         if (sprgms == null) {
            throw new NullPointerException("value");
         }

         this.spr_u2031_ = sprgms.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
         this.spr_u232C__u2543_/* $VF was: spr⌬╃ */();
      }
   }

   public sprgms spr_u2514__u2544_/* $VF was: spr└╄ */() {
      return this.spr_u2031_;
   }
}
