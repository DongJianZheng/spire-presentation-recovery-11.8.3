package com.spire.presentation.packages;

public class sprxqm {
   public StringBuffer spr_u203C_;
   public String spr_u201D_;
   public boolean spr_u2031_ = true;

   public void spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      sprxqm sprxqm;
      if (this.spr_u2031_) {
         sprxqm = this;
         this.spr_u2031_ = false;
      } else {
         sprxqm = this;
         this.spr_u203C_.append(this.spr_u201D_);
      }

      sprxqm.spr_u203C_.append(s);
   }

   @Override
   public String toString() {
      return this.spr_u203C_.toString();
   }

   public sprxqm(String s) {
      this.spr_u203C_ = new StringBuffer();
      this.spr_u201D_ = s;
   }
}
