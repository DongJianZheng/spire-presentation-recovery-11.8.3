package com.spire.presentation.packages;

public class sprquea extends sprztea {
   private final sprfja spr_u2018_;
   private final byte[] spr_u2020_;
   private final int spr_u2026_;
   private int spr_u2031_ = 8;

   public sprquea(sprfja sprfja, int i) {
      this.spr_u2018_ = sprfja;
      this.spr_u2020_ = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(i);
      this.spr_u2026_ = this.spr_u2020_.length;
   }

   public void spr_u25A2__u00AE__uFEFF__u2014_/* $VF was: spr▢®﻿— */() {
      this.spr_u25CF__u2122__uFEFF__u2014_/* $VF was: spr●™﻿— */();
      this.spr_u2018_.spr_u215E__u2018_/* $VF was: spr⅞‘ */();
   }

   public void spr_u2509__u2122__uFEFF__u2014_/* $VF was: spr┉™﻿— */(sprfsea sprfsea) {
      int i = sprfsea.spr_u250F__u2122__uFEFF__u2014_/* $VF was: spr┏™﻿— */();
      int j = sprfsea.spr_u2243__u00A7__uFEFF__u2014_/* $VF was: spr≃§﻿— */();

      for (int k = i; k > this.spr_u2031_; k = i) {
         this.spr_u2020_[this.spr_u201D_] = (byte)(this.spr_u2020_[this.spr_u201D_] & 0xFF | j >> i - this.spr_u2031_);
         i -= this.spr_u2031_;
         this.spr_u201D_++;
         this.spr_u2031_ = 8;
      }

      this.spr_u2020_[this.spr_u201D_] = (byte)(this.spr_u2020_[this.spr_u201D_] & 0xFF | (byte)((j & sprrnfa.spr_u201D_[i]) << this.spr_u2031_ - i) & 0xFF);
      this.spr_u2031_ -= i;
      if (this.spr_u2031_ == 0) {
         this.spr_u201D_++;
         this.spr_u2031_ = 8;
      }

      if (this.spr_u201D_ + 3 > this.spr_u2026_) {
         this.spr_u25CF__u2122__uFEFF__u2014_/* $VF was: spr●™﻿— */();
      }
   }

   public void spr_u25A1__u2122__uFEFF__u2014_/* $VF was: spr□™﻿— */() {
      if (this.spr_u2031_ != 8) {
         this.spr_u201D_++;
         this.spr_u2031_ = 8;
      }
   }

   private void spr_u25CF__u2122__uFEFF__u2014_() {
      if (this.spr_u201D_ > 0) {
         this.spr_u2018_.spr_u251B__u2019_(this.spr_u2020_, this.spr_u201D_);
         sprquea var10000;
         if (this.spr_u2031_ == 8) {
            sprsmfa.spr_u252E__u2242_(this.spr_u2020_, 0, this.spr_u2020_.length);
            var10000 = this;
         } else {
            this.spr_u2020_[0] = this.spr_u2020_[this.spr_u201D_];
            sprsmfa.spr_u252E__u2242_(this.spr_u2020_, 1, this.spr_u2020_.length - 1);
            var10000 = this;
         }

         var10000.spr_u201D_ = 0;
      }

   }

   public void spr_u251F__u2122__uFEFF__u2014_() {
      super.spr_u251F__u2122__uFEFF__u2014_();
      return;
   }

   public int spr_u232C__u00A7__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = super.spr_u232C__u00A7__uFEFF__u2014_((int)(arg0));
      return (int)(recoveredValue0);
   }

   public void spr_u2109__u2122__uFEFF__u2014_(int arg0) {
      super.spr_u2109__u2122__uFEFF__u2014_((int)(arg0));
      return;
   }

}
