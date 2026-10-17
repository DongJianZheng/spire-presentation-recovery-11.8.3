package com.spire.presentation.packages;


import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfja;
import com.spire.presentation.packages.sprwdfa;
public class sprmafa extends sprwdfa {
   private int spr_u2020_;
   private int spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2444__u2019__uFEFF__u2014_/* $VF was: spr⑄’﻿— */(int i) {
      sprmafa sprmafa = this;
      this.spr_u203C_ = this.spr_u203C_ << this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */() | i;

      for (this.spr_u201D_ = this.spr_u201D_ + this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */(); sprmafa.spr_u201D_ >= 8; this.spr_u201D_ -= 8) {
         this.spr_u2031_[this.spr_u2020_++] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u203C_ >> this.spr_u201D_ - 8, 9);
         if (this.spr_u2020_ == this.spr_u2031_.length) {
            this.spr_u2505__u2018__uFEFF__u2014_/* $VF was: spr┅‘﻿— */(this.spr_u2020_);
            byte[] abyte = new byte[255];
            boolean flag = true;
            this.spr_u2031_ = abyte;
            this.spr_u2020_ = 0;
         }

         sprmafa = this;
      }
   }

   @Override
   public int spr_u25A5__u2018__uFEFF__u2014_/* $VF was: spr▥‘﻿— */(int i) {
      return i - 1;
   }

   @Override
   public void spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(int i) {
      super.spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(i);
      this.spr_u2444__u2019__uFEFF__u2014_/* $VF was: spr⑄’﻿— */(this.spr_u2157__u2018__uFEFF__u2014_/* $VF was: spr⅗‘﻿— */());
      if (this.spr_u2020_ > 0) {
         this.spr_u2505__u2018__uFEFF__u2014_/* $VF was: spr┅‘﻿— */(this.spr_u2020_);
      }

      this.spr_u2020_ = 0;
      if (this.spr_u201D_ > 0) {
         this.spr_u2031_[this.spr_u2020_++] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u203C_ << 8 - this.spr_u201D_, 9);
      }

      this.spr_u2516__u2019__uFEFF__u2014_/* $VF was: spr┖’﻿— */().spr_u251B__u2019_/* $VF was: spr┛’ */(this.spr_u2031_, this.spr_u2020_);
      this.spr_u2516__u2019__uFEFF__u2014_/* $VF was: spr┖’﻿— */().spr_u2518__u2018_/* $VF was: spr┘‘ */(i);
      this.spr_u201D_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u203C_ = 0;
   }

   public sprmafa(sprfja sprfja, int i) {
      super(sprfja, i, 2);
      byte[] abyte = new byte[255];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   private /* synthetic */ void spr_u2505__u2018__uFEFF__u2014_(int arg0) {
        this.spr_u2516__u2019__uFEFF__u2014_().spr_u251B__u2019_(this.spr_u2031_, arg0);
    }
}
