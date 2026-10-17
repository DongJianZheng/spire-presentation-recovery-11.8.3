package com.spire.presentation.packages;

public class sprlie {
   public final spryde spr_u203C_;

   public boolean spr_u2026_;
   public String spr_u201D_;
   public StringBuffer spr_u2031_;

   public sprlie(spryde spryde, String s) {
      this.spr_u203C_ = spryde;
      this.spr_u2026_ = true;
      this.spr_u2031_ = new StringBuffer();
      this.spr_u201D_ = s;
   }

   public void spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      sprlie sprlie;
      if (this.spr_u2026_) {
         sprlie = this;
         this.spr_u2026_ = false;
      } else {
         sprlie = this;
         this.spr_u2031_.append(this.spr_u201D_);
      }

      sprlie.spr_u2031_.append(s);
   }

   @Override
   public String toString() {
      return this.spr_u2031_.toString();
   }
}
