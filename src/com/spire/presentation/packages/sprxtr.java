package com.spire.presentation.packages;

public final class sprxtr extends sprtvr {
   private sprfat spr_u2031_;

   public sprxtr(sprfat sprfat) {
      this.spr_u2159__u00AE_/* $VF was: spr⅙® */(sprfat);
   }

   public sprfat spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u2031_;
   }

   public void spr_u2159__u00AE_/* $VF was: spr⅙® */(sprfat sprfat) {
      if (sprfat != this.spr_u2031_) {
         if (null == sprfat) {
            throw new NullPointerException("value");
         }

         this.spr_u2031_ = sprfat.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      }
   }

   @Override
   public sprtvr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprxtr(this.spr_u2031_);
   }
}
