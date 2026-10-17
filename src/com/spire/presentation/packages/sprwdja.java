package com.spire.presentation.packages;

@sprrsa
public class sprwdja implements sprtca {
   private int spr_u2020_;
   private String spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_ = -1;
   private String spr_u2031_;

   @Override
   public boolean hasNext() {
      this.spr_u203C_ = this.spr_u201D_ + 1;
      if (this.spr_u203C_ < this.spr_u2031_.length()) {
         this.spr_u2026_ = sprxdja.spr_u257A__u232B__uFEFF__u2014_/* $VF was: spr╺⌫﻿— */(this.spr_u2031_, this.spr_u203C_);
         this.spr_u201D_ = this.spr_u201D_ + this.spr_u2026_.length();
         return true;
      } else {
         this.spr_u2026_ = null;
         return false;
      }
   }

   public int spr_u251D__u232B__uFEFF__u2014_/* $VF was: spr┝⌫﻿— */() {
      if (this.spr_u2026_ == null) {
         throw new spreica();
      } else {
         return this.spr_u203C_ + this.spr_u2020_;
      }
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   public String spr_u25A8__u232B__uFEFF__u2014_/* $VF was: spr▨⌫﻿— */() {
      if (this.spr_u2026_ == null) {
         throw new spreica();
      } else {
         return this.spr_u2026_;
      }
   }

   public sprwdja(String s, int i) {
      this.spr_u2020_ = i;
      this.spr_u2031_ = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, i);
      this.spr_u2026_ = null;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_ = null;
      this.spr_u201D_ = -1;
   }

   @Override
   public Object next() {
      if (this.spr_u2026_ == null) {
         throw new spreica();
      } else {
         return this.spr_u2026_;
      }
   }
}
