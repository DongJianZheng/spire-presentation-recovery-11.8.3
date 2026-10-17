package com.spire.presentation.packages;

public class sprowia implements sprmja {
   public Object spr_u00A9_;
   public byte[] spr_u2019_;
   public int spr_u00B6_;
   private sprcnha spr_u201C_;
   private boolean spr_u2018_;
   public sprljda spr_u2020_;
   public sprcqq spr_u2026_;
   private Object spr_u203C_ = new Object();
   public int spr_u201D_;
   public int spr_u2031_;

   @Override
   public boolean spr_u253D__u2018_/* $VF was: spr┽‘ */() {
      synchronized (this.spr_u203C_) {
         return this.spr_u2018_;
      }
   }

   public void spr_u2509__u2328__uFEFF__u2014_/* $VF was: spr┉⌨﻿— */(sprcqq sprcqq) {
      this.spr_u2026_ = sprcqq;
      this.spr_u21A0__u222B_/* $VF was: spr↠∫ */();
   }

   @Override
   public sprojha spr_u254B__u2019_/* $VF was: spr╋’ */() {
      synchronized (this.spr_u203C_) {
         if (this.spr_u201C_ == null) {
            this.spr_u201C_ = new sprcnha(this.spr_u2018_);
         }
      }

      return this.spr_u201C_;
   }

   public void spr_u21A0__u222B_/* $VF was: spr↠∫ */() {
      synchronized (this.spr_u203C_) {
         if (!this.spr_u2018_) {
            this.spr_u2018_ = true;
            if (this.spr_u201C_ != null) {
               this.spr_u201C_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
            }

            if (this.spr_u2020_ != null) {
               this.spr_u2020_.spr_u2476__u215C_/* $VF was: spr⑶⅜ */(this, null, null);
            }
         }
      }
   }

   @Override
   public boolean spr_u2327__u2019_/* $VF was: spr⌧’ */() {
      return this.spr_u2031_ == this.spr_u00B6_;
   }

   @Override
   public Object spr_u233C__u2019_/* $VF was: spr⌼’ */() {
      return this.spr_u00A9_;
   }
}
