package com.spire.presentation.packages;

public class spruwda implements sprmja {
   private int spr_u2020_;
   private Object spr_u2026_;
   private Throwable spr_u203C_;
   private boolean spr_u201D_;
   private sprojha spr_u2031_;

   @Override
   public boolean spr_u253D__u2018_/* $VF was: spr┽‘ */() {
      return this.spr_u201D_;
   }

   public void spr_u2020__u2122_/* $VF was: spr†™ */() {
      if (this.spr_u203C_ != null) {
         if (this.spr_u203C_ instanceof RuntimeException) {
            throw (RuntimeException)this.spr_u203C_;
         } else {
            throw new RuntimeException(this.spr_u203C_);
         }
      }
   }

   @Override
   public boolean spr_u2327__u2019_/* $VF was: spr⌧’ */() {
      return false;
   }

   public void spr_u2534__u2122_/* $VF was: spr┴™ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
      synchronized (this) {
         if (this.spr_u2031_ != null && i) {
            ((sprcnha)this.spr_u2031_).spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
         }
      }
   }

   public void spr_u257C__u2122_/* $VF was: spr╼™ */(Throwable throwable) {
      this.spr_u203C_ = throwable;
      this.spr_u2534__u2122_/* $VF was: spr┴™ */(true);
   }

   @Override
   public sprojha spr_u254B__u2019_/* $VF was: spr╋’ */() {
      synchronized (this) {
         if (this.spr_u2031_ == null) {
            this.spr_u2031_ = new sprcnha(this.spr_u201D_);
         }
      }

      return this.spr_u2031_;
   }

   @Override
   public Object spr_u233C__u2019_/* $VF was: spr⌼’ */() {
      return this.spr_u2026_;
   }

   public int spr_u25A1__u215F_/* $VF was: spr□⅟ */() {
      return this.spr_u2020_;
   }

   public spruwda(java.lang.Object arg0, com.spire.presentation.packages.spriwda arg1) {
      this((java.lang.Object)(arg0));
   }

   private spruwda(java.lang.Object arg0) {
      super();
      this.spr_u201D_ = false;
      this.spr_u2020_ = 0;
      this.spr_u2026_ = arg0;
   }
}
