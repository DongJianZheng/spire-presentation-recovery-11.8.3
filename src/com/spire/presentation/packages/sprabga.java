package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.io.IOException;

public final class sprabga extends sprdwfa {
   public Rectangle spr_u201D_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      super.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
      if (this.spr_u2031_.width < 0) {
         this.spr_u201D_ = new Rectangle(this.spr_u2031_);
         this.spr_u201D_.x = this.spr_u201D_.x + this.spr_u201D_.width;
         this.spr_u201D_.width = -this.spr_u201D_.width;
      }

      if (this.spr_u2031_.height < 0) {
         if (this.spr_u201D_ == null) {
            this.spr_u201D_ = new Rectangle(this.spr_u2031_);
         }

         this.spr_u201D_.y = this.spr_u201D_.y + this.spr_u201D_.height;
         this.spr_u201D_.height = -this.spr_u201D_.height;
      }

      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = this.spr_u2031_;
      }
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2013__u2020__uFEFF__u2014_/* $VF was: spr–†﻿— */(this.spr_u201D_, 1);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 30;
   }
}
