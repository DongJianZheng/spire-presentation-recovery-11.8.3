package com.spire.presentation.packages;

public final class sprtns extends sprlfs {
   private sprfat spr_u2031_ = new sprfat(0.0F, 0.0F, 0.0F, 0.0F);

   @Override
   public sprlfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprtns(this.spr_u2031_);
   }

   public void spr_u2159__u00AE_/* $VF was: spr⅙® */(sprfat sprfat) {
      if (this.spr_u2031_ != sprfat) {
         if (null == sprfat) {
            throw new NullPointerException("value");
         }

         this.spr_u2031_ = sprfat.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      }
   }

   public sprfat spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u2031_;
   }

   public sprtns(sprfat sprfat) {
      this.spr_u2159__u00AE_/* $VF was: spr⅙® */(sprfat);
   }
}
