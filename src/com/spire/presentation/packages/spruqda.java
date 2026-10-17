package com.spire.presentation.packages;

public class spruqda {
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private sprzea spr_u203C_;
   private sprpzda spr_u201D_;
   private int spr_u2031_;

   public spruqda(sprpzda sprpzda) {
      this.spr_u201D_ = sprpzda;
      this.spr_u201D_.spr_u2243__u2517_/* $VF was: spr≃┗ */(1);
      this.spr_u2026_ = this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */() >> 3;
      byte[] abyte1 = new byte[this.spr_u2026_];
      boolean flag1 = true;
      this.spr_u201D_.spr_u21A1__u215F_/* $VF was: spr↡⅟ */(abyte1);
      byte[] abyte = new byte[this.spr_u2026_];
      boolean flag = true;
      this.spr_u2020_ = abyte;
   }

   public void spr_u224B__u215F_/* $VF was: spr≋⅟ */(byte[] abyte) {
      this.spr_u201D_.spr_u2501__u2022_/* $VF was: spr━• */(abyte);
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = this.spr_u201D_.spr_u2156__u250B_/* $VF was: spr⅖┋ */();
      }

      sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2020_, 0, this.spr_u2026_);
      this.spr_u2031_ = 0;
   }

   public void spr_u222F__u215E_/* $VF was: spr∯⅞ */(byte[] abyte, int i, int j) {
      int k = Math.min(this.spr_u2026_ - this.spr_u2031_, j);
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), this.spr_u2031_, k);
      this.spr_u2031_ += k;
      if (this.spr_u2031_ == this.spr_u2026_) {
         this.spr_u203C_.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u2020_, 0, this.spr_u2026_, this.spr_u2020_, 0);
         int l = (j - k) / this.spr_u2026_;
         int i1 = 0;

         for (int j1 = i1; j1 < l; j1 = i1) {
            this.spr_u203C_.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, k, this.spr_u2026_, this.spr_u2020_, 0);
            i1++;
            k += this.spr_u2026_;
         }

         this.spr_u2031_ = j - k;
         if (this.spr_u2031_ > 0) {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), k, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, this.spr_u2031_);
         }
      }
   }

   public byte[] spr_u2502__u00AE_/* $VF was: spr│® */() {
      byte[] abyte;
      spruqda spruqda;
      if (this.spr_u2031_ <= 0 && (this.spr_u201D_.spr_u322C__u20DD__u222F_/* $VF was: spr㈬⃝∯ */() == 3 || this.spr_u201D_.spr_u322C__u20DD__u222F_/* $VF was: spr㈬⃝∯ */() == 1)) {
         abyte = (byte[])this.spr_u2020_.clone();
         spruqda = this;
      } else {
         spruqda = this;
         abyte = this.spr_u203C_.spr_u222D__u2019_/* $VF was: spr∭’ */(this.spr_u2020_, 0, this.spr_u2031_);
      }

      if (!spruqda.spr_u203C_.spr_u2500__u2018_/* $VF was: spr─‘ */()) {
         this.spr_u203C_.dispose();
         this.spr_u203C_ = null;
      }

      return abyte;
   }
}
