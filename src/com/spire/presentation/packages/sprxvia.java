package com.spire.presentation.packages;

public class sprxvia implements sprena {
   private String spr_u201D_;
   private String spr_u2031_;

   @Override
   public boolean spr_u2551__u2019_/* $VF was: spr║’ */() {
      return this.spr_u2031_.length() > 0;
   }

   public sprxvia(String s) {
      this(s, sprraia.spr_u201D_);
   }

   @Override
   public String spr_u233E__u2019_/* $VF was: spr⌾’ */() {
      return this.spr_u201D_;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public sprxvia(String s, String s1) {
      if (s == null) {
         throw new sprkyja("name");
      }

      if (s1 == null) {
         throw new sprkyja("type");
      }

      this.spr_u2031_ = s;
      this.spr_u201D_ = s1;
   }
}
