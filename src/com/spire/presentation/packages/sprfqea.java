package com.spire.presentation.packages;

public abstract class sprfqea extends sprhsea {
   public byte spr_u2026_;
   public byte spr_u203C_;
   public byte spr_u201D_;
   public byte spr_u2031_;

   

   public void spr_u2517__u2122__uFEFF__u2014_/* $VF was: spr┗™﻿— */(int i) {
      if (this.spr_u2031_ - i == 0) {
         this.spr_u201D_ = 0;
         this.spr_u2031_ = 0;
         this.spr_u203C_ = 0;
         this.spr_u2026_ = 0;
      }
   }


   public sprfqea(int arg0, int arg1, int arg2) {
      super((int)(arg0), (int)(arg1), (int)(1), (int)(arg2));
      ((com.spire.presentation.packages.sprhsea)(this)).spr_u2031_ = arg0;
      return;
   }
}
