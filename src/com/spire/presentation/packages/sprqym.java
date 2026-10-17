package com.spire.presentation.packages;

import java.io.IOException;

public class sprqym implements sprqp {
   public final int spr_u201D_;
   public final sprszm spr_u2031_;

   private int spr_u203C_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public sprco spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      if (this.spr_u201D_ == this.spr_u203C_) {
         return null;
      } else {
         sprco sprco;
         if ((sprco = this.spr_u2031_.spr_u2031_[this.spr_u203C_++]) instanceof sprszm) {
            return ((sprszm)sprco).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         } else {
            return sprco instanceof spridn ? ((spridn)sprco).spr_u2515__u222B_/* $VF was: spr┕∫ */() : sprco;
         }
      }
   }

   public sprqym(sprszm sprszm, int i) {
      this.spr_u2031_ = sprszm;
      this.spr_u201D_ = i;
      this.spr_u203C_ = 0;
   }
}
