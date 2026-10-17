package com.spire.presentation.packages;

public class sprzys extends sprlfs {
   private sprfat spr_u2031_;

   public sprzys() {
      this(new sprfat(0.0F, 0.0F, 0.0F, 0.0F));
   }

   public void spr_u2159__u00AE_/* $VF was: spr⅙® */(sprfat sprfat) {
      if (sprfat != this.spr_u2031_) {
         if (sprfat == null) {
            throw new NullPointerException("value");
         }

         this.spr_u2031_ = sprfat;
      }
   }

   public sprzys(sprfat sprfat) {
      this.spr_u2159__u00AE_/* $VF was: spr⅙® */(sprfat);
   }

   public sprfat spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprlfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprzys(this.spr_u2031_);
   }
}
