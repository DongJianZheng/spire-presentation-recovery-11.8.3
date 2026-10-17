package com.spire.presentation.packages;

public class sprbuda {
   private sprzea spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public sprbuda(sprzea sprzea, int i) {
      this.spr_u2026_ = sprzea;
      this.spr_u201D_ = i;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   public void spr_u2103__u215E_/* $VF was: spr℃⅞ */(byte[] abyte) {
      this.spr_u222F__u215E_/* $VF was: spr∯⅞ */(abyte, 0, abyte.length);
   }

   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2031_, 0, this.spr_u201D_);
      this.spr_u203C_ = 0;
   }

   public sprbuda(sprzea sprzea) {
      this(sprzea, sprzea.spr_u2507_/* $VF was: spr┇ */());
   }

   public void spr_u222F__u215E_/* $VF was: spr∯⅞ */(byte[] abyte, int i, int j) {
      int k = Math.min(this.spr_u201D_ - this.spr_u203C_, j);
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), this.spr_u203C_, k);
      this.spr_u203C_ += k;
      if (this.spr_u203C_ == this.spr_u201D_) {
         this.spr_u2026_.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u2031_, 0, this.spr_u201D_, this.spr_u2031_, 0);
         int l = (j - k) / this.spr_u201D_;
         int i1 = 0;

         for (int j1 = i1; j1 < l; j1 = i1) {
            this.spr_u2026_.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, k + i, this.spr_u201D_, this.spr_u2031_, 0);
            i1++;
            k += this.spr_u201D_;
         }

         this.spr_u203C_ = j - k;
         if (this.spr_u203C_ > 0) {
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), k + i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, this.spr_u203C_);
         }
      }
   }

   public byte[] spr_u2502__u00AE_/* $VF was: spr│® */() {
      return this.spr_u2026_.spr_u222D__u2019_/* $VF was: spr∭’ */(this.spr_u2031_, 0, this.spr_u203C_);
   }
}
