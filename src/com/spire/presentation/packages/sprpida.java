package com.spire.presentation.packages;

public class sprpida implements sprmja {
   private boolean spr_u201C_;
   private sprljda spr_u2018_;
   private Object spr_u2020_;
   private sprcqq spr_u2026_;
   private sprcnha spr_u203C_;
   private sprfjda spr_u201D_;
   private Object spr_u2031_ = new Object();

   public void spr_u250F__u215C_/* $VF was: spr┏⅜ */(sprcqq sprcqq) {
      synchronized (this.spr_u2031_) {
         if (!this.spr_u201C_) {
            this.spr_u201C_ = true;
            if (this.spr_u203C_ != null) {
               this.spr_u203C_.spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */();
            }

            if (this.spr_u2018_ != null) {
               this.spr_u2018_.spr_u2476__u215C_/* $VF was: spr⑶⅜ */(this, null, null);
            }

            this.spr_u2026_ = sprcqq;
         }
      }
   }

   public void spr_u2022__u215C_/* $VF was: spr•⅜ */() {
      this.spr_u250F__u215C_/* $VF was: spr┏⅜ */(null);
   }

   public boolean spr_u2508__u215B_/* $VF was: spr┈⅛ */() {
      return !this.spr_u253D__u2018_/* $VF was: spr┽‘ */() ? false : null != this.spr_u2026_;
   }

   @Override
   public sprojha spr_u254B__u2019_/* $VF was: spr╋’ */() {
      synchronized (this.spr_u2031_) {
         if (this.spr_u203C_ == null) {
            this.spr_u203C_ = new sprcnha(this.spr_u201C_);
         }
      }

      return this.spr_u203C_;
   }

   @Override
   public boolean spr_u2327__u2019_/* $VF was: spr⌧’ */() {
      return false;
   }

   public sprpida(sprljda sprljda, Object object, sprfjda sprfjda) {
      this.spr_u2018_ = sprljda;
      this.spr_u2020_ = object;
      this.spr_u201D_ = sprfjda;
   }

   @Override
   public boolean spr_u253D__u2018_/* $VF was: spr┽‘ */() {
      synchronized (this.spr_u2031_) {
         return this.spr_u201C_;
      }
   }

   public sprcqq spr_u251A__u215C_/* $VF was: spr┚⅜ */() {
      return this.spr_u2026_;
   }

   public sprfjda spr_u2546__u2022_/* $VF was: spr╆• */() {
      return this.spr_u201D_;
   }

   @Override
   public Object spr_u233C__u2019_/* $VF was: spr⌼’ */() {
      return this.spr_u2020_;
   }
}
