package com.spire.presentation.packages;

import java.io.IOException;

public class spriym implements sprzy {
   public final int spr_u201D_;
   public final spridn spr_u2031_;

   private int spr_u203C_;

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() {
      return this.spr_u2031_;
   }

   public spriym(spridn spridn, int i) {
      this.spr_u2031_ = spridn;
      this.spr_u201D_ = i;
      this.spr_u203C_ = 0;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprco spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      if (this.spr_u201D_ == this.spr_u203C_) {
         return null;
      } else {
         sprco sprco;
         if ((sprco = this.spr_u2031_.spr_u203C_[this.spr_u203C_++]) instanceof sprszm) {
            return ((sprszm)sprco).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         } else {
            return sprco instanceof spridn ? ((spridn)sprco).spr_u2515__u222B_/* $VF was: spr┕∫ */() : sprco;
         }
      }
   }
}
